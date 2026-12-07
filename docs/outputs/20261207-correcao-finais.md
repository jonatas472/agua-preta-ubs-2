# Correções finais — Água Preta UBS

## Diagnóstico inicial

- **Login Google:** já implementado com Google Credential Manager e Firebase Authentication. A sessão vem de `FirebaseAuth.currentUser` e de seu listener; erros e cancelamento têm tratamento próprio. O repositório não contém `src/app/google-services.json` nem o recurso `default_web_client_id`, portanto a autenticação real não pode ser iniciada neste estado.
- **Data:** a tela já usava o `DatePicker` do Material 3 e consultava `DisponibilidadeUbs`. A confirmação, porém, dependia apenas de haver uma data selecionada, não revalidava a seleção diante do serviço/disponibilidade atuais e o ícone podia abrir o diálogo durante carregamento ou salvamento.
- **Horário:** a tela já apresentava horários como `FilterChip`, gerados pelas regras do serviço e atualizados com os agendamentos Room. Horários indisponíveis ficam desabilitados e o `AgendamentoViewModel` valida novamente antes de salvar. Um `TimePicker` livre criaria opções fora da disponibilidade, por isso foi preservado o seletor existente.

## Arquivos analisados

- `src/app/src/main/java/br/edu/ifpe/ubsaude/Screens.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/MainActivity.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Autenticacao.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AutenticacaoViewModel.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoViewModel.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoValidation.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/DisponibilidadeUbs.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Agendamento.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AppDatabase.kt`
- `src/app/build.gradle.kts`, `src/gradle/libs.versions.toml` e `src/app/src/main/AndroidManifest.xml`
- `src/app/src/main/res/values/strings.xml`
- Testes unitários de validação/disponibilidade e testes instrumentados de autenticação, estado e persistência
- Relatórios existentes `docs/outputs/20261130-autenticacao.md` e `docs/outputs/20261206-disponibilidade.md`

## Arquivos modificados

- `src/app/src/main/java/br/edu/ifpe/ubsaude/Screens.kt`
- `docs/outputs/20261207-correcao-finais.md` (este relatório)

O prompt `docs/prompts/20261207-correcao-finais.md` já estava não rastreado antes da implementação e foi mantido intacto.

## Correções e funcionamento

### Login Google

Não foi necessária alteração de código: o botão utiliza Credential Manager, converte o ID token Google em credencial Firebase e autentica via `signInWithCredential`. A sessão autenticada é publicada pelo listener Firebase; cancelamento não é tratado como falha e os erros de rede/configuração são apresentados na tela. A implementação não simula autenticação nem registra tokens.

O login real permanece bloqueado pela configuração externa descrita abaixo.

### Calendário

Mantido o `DatePicker` visual Material 3, o formato `dd/MM/yyyy` e o fluxo de rascunho/ViewModel existente. O botão de confirmação agora só habilita e aceita uma data que continua válida para o serviço selecionado, regras de atendimento, data atual e agendamentos existentes. A seleção de uma nova data continua limpando o horário anterior. O ícone do campo também respeita os estados de carregamento do rascunho e salvamento.

### Horário

Mantido o seletor visual em chips, alimentado por `DisponibilidadeUbs` e pelos agendamentos já salvos. Ele apresenta apenas horários permitidos para data e serviço selecionados; os ocupados não podem ser escolhidos. O horário escolhido permanece no rascunho e é enviado ao fluxo de salvamento. O ViewModel verifica disponibilidade novamente antes de persistir no Room.

## Testes e compilação

- Antes das alterações: `assembleDebug` passou; `testDebugUnitTest` e `compileDebugAndroidTestKotlin` passaram.
- Depois das alterações: `testDebugUnitTest`, `compileDebugAndroidTestKotlin` e `assembleDebug` passaram.
- Os relatórios unitários registram **13 testes, 0 falhas, 0 erros e 0 ignorados** (validação, disponibilidade e teste de exemplo).
- `connectedDebugAndroidTest` foi tentado, mas não executou: o Gradle reportou `No connected devices!`.
- `git diff --check`: sem erros.
- APK Debug: `src/app/build/outputs/apk/debug/app-debug.apk`.

## Configuração externa pendente para autenticação

Não foram criados Client IDs, chaves, fingerprints ou `google-services.json`.

1. No Firebase Console, registrar o app Android com o pacote `br.edu.ifpe.ubsaude` e habilitar **Authentication > Sign-in method > Google**.
2. No projeto Android, executar `cd src` e `.\gradlew.bat signingReport`. Adicionar ao app Firebase as SHA-1 e SHA-256 correspondentes à assinatura Debug usada nos testes e, para Release, as fingerprints da keystore de Release já administrada pelo responsável. Este trabalho não gera keystore.
3. Baixar o `google-services.json` atualizado do Firebase e colocá-lo em `src/app/google-services.json`. Confirmar que a configuração fornece o recurso `default_web_client_id` (OAuth Client ID do tipo Web).
4. Compilar novamente e testar em dispositivo/emulador compatível com Google Play Services e acesso à internet.

Sem esses itens, a tela informa que o login não está configurado e o botão permanece desabilitado. Nenhuma tentativa de login real foi possível neste ambiente.

## Roteiro de teste no celular

1. Configurar Firebase e as fingerprints, instalar o APK Debug e abrir **Perfil > Entrar com Google**. Selecionar conta; repetir cancelando o seletor e com a rede indisponível. Confirmar a mensagem correspondente e que a sessão permanece após reiniciar o app.
2. Abrir **Agendar Consulta**, selecionar um serviço e tocar em **Data**. Selecionar uma data habilitada para o serviço e confirmar; dias passados, sem atendimento ou sem horários livres não devem ser aceitos.
3. Escolher um chip de horário habilitado. Confirmar que opções ocupadas/desabilitadas não são selecionáveis e que a data e o horário aparecem no resumo/agendamento.
4. Salvar um agendamento e verificar confirmação, lista/próximo agendamento e persistência após fechar e reabrir o aplicativo. Repetir para outra pessoa, se aplicável.
5. Conferir leitura em tela pequena e com as preferências de acessibilidade.

## Pendências para a versão 0.9-beta

- Configurar e validar Firebase/Google OAuth, `google-services.json`, SHA-1/SHA-256 e login real em dispositivo.
- Executar testes instrumentados e o roteiro manual em celular/emulador; este ambiente não tinha dispositivo conectado.
- Confirmar com a UBS se os horários atualmente definidos em `DisponibilidadeUbs` são oficiais. O código os identifica como demonstrativos; não representam confirmação oficial da unidade.
- O fluxo de persistência e a seleção visual de data/horário estão ligados às implementações existentes, mas a execução ponta a ponta em dispositivo ainda depende dos testes acima.

Nenhuma alteração de banco, versionamento, assinatura, navegação ou identidade visual foi feita. Nenhum commit, push, merge, rebase ou operação destrutiva foi realizado.
