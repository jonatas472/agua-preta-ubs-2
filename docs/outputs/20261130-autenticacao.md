# Implementacao: autenticacao e persistencia

## Resumo

Implementacao feita na branch `feature/autenticacao-persistencia`, criada a partir de `feature/estados-da-tela` por autorizacao do usuario. Nenhum commit ou push foi realizado.

## Alteracoes

### Autenticacao Google

- Implementada a integracao Firebase Authentication + Google Credential Manager.
- A sessao usa `FirebaseAuth.currentUser` e o listener de estado do Firebase para recuperar mudancas e manter a sessao entre inicializacoes.
- O perfil disponibiliza UID, nome e e-mail quando fornecidos pelo Google.
- O perfil permite entrar e sair. Cancelamento nao e apresentado como erro; falhas gerais e de rede possuem estados distintos.
- Tokens nao sao persistidos manualmente pela aplicacao; o Firebase Auth administra a sessao.
- Sem configuracao Firebase/Web Client ID, o login permanece indisponivel e a tela informa a pendencia, sem credenciais ficticias.

### Rascunho do agendamento

- Os campos de paciente, Cartao SUS, data, horario, servico e indicacao de agendamento proprio sao persistidos na entidade `AgendamentoRascunho`.
- O formulario recupera o rascunho ao ser aberto e mantem os dados durante navegacao/recriacao.
- O usuario pode descartar o rascunho mediante confirmacao.
- A insercao do agendamento e a remocao do rascunho acontecem na mesma transacao Room; falha na gravacao preserva o rascunho.
- Rascunhos sao separados de agendamentos registrados e nao aparecem na lista de consultas.

### Responsavel e paciente

- `Agendamento` registra separadamente UID/nome/e-mail do responsavel autenticado e os dados informados do paciente.
- A opcao “O paciente sou eu” persiste a relacao, mas os campos do paciente continuam explicitos: dados do usuario autenticado nao sao copiados para terceiros.
- Responsavel fica vazio quando o agendamento e feito sem sessao autenticada.

### Banco de dados

- Room evoluiu da versao 3 para 4.
- A migration 3 -> 4 adiciona campos de responsavel e relacao do paciente, mais a tabela de rascunho.
- Registros anteriores sao preservados; como o modelo antigo nao identificava a relacao, o valor legado usa `pacienteEhResponsavel = true`, com UID/nome/e-mail do responsavel nulos.
- Nenhuma tabela ou dado existente e apagado.

## Dependencias

Adicionadas no catalogo Gradle:

- Firebase BoM `34.0.0` e `firebase-auth`: autenticar a credencial Google e manter a sessao. O BoM foi fixado para compatibilidade com Kotlin `2.2.10` do projeto.
- Credential Manager `1.3.0`, Google ID `1.1.1`: fluxo recomendado de selecao de conta e obtencao do ID token.
- `kotlinx-coroutines-play-services` `1.10.2`: aguardar a resposta das tarefas Firebase de forma suspensa.
- Google Services plugin `4.6.0`: aplicado somente se `google-services.json` existir, para que o projeto continue compilando antes da configuracao.
- Permissao `INTERNET` adicionada ao manifesto.

## Configuracao externa necessaria

O repositorio nao continha `google-services.json` nem Client ID. Para habilitar login:

1. Criar/selecionar o projeto Firebase e registrar o app Android com o package `br.edu.ifpe.ubsaude`.
2. Adicionar as fingerprints SHA-1 e SHA-256 da assinatura usada.
3. Habilitar Google em Firebase Authentication.
4. Baixar o `google-services.json` atualizado, com o cliente OAuth Web, e coloca-lo em `src/app/google-services.json`.
5. Confirmar no arquivo que o cliente Web gera o recurso `default_web_client_id` esperado pelo Credential Manager.

Nao foi incluido nenhum arquivo de configuracao ou segredo. O login real depende dessa configuracao e de um dispositivo com Google Play Services.

## Contratos de integracao

- Autenticacao: `AutenticacaoRepository` expoe usuario atual, disponibilidade de configuracao, login/logout e resultado de sucesso, cancelamento ou falha. `AutenticacaoViewModel` publica `EstadoAutenticacao` com usuario, processamento e erro.
- Agendamento: `AgendamentoViewModel` continua publicando estados de carregamento/lista e resultado/validacao/salvamento. Rascunho e exposto separadamente.
- Calendario: a interface pode fornecer data/horario disponiveis ao formulario; o registro persistido inclui data, horario e servico.
- Interface/componentes: o cadastro recebe os valores do paciente, a opcao proprio/terceiro e o usuario responsavel. Erros de validacao e persistencia permanecem no estado do ViewModel; autenticacao expoe configuracao, rede, cancelamento e falha generica.

## Arquivos alterados/criados

- `src/app/build.gradle.kts`
- `src/build.gradle.kts`
- `src/gradle/libs.versions.toml`
- `src/app/src/main/AndroidManifest.xml`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Agendamento.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoDao.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoRepository.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoViewModel.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AppDatabase.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/MainActivity.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Screens.kt`
- `src/app/src/main/res/values/strings.xml`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoRascunho.kt` (novo)
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Autenticacao.kt` (novo)
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AutenticacaoViewModel.kt` (novo)
- `src/app/src/androidTest/java/br/edu/ifpe/ubsaude/AgendamentoUiStateTest.kt`
- `src/app/src/androidTest/java/br/edu/ifpe/ubsaude/AgendamentoPersistenciaTest.kt` (novo)
- `src/app/src/androidTest/java/br/edu/ifpe/ubsaude/AutenticacaoViewModelTest.kt` (novo)
- `docs/outputs/20261130-autenticacao.md`

O arquivo de prompt `docs/prompts/20261130-autenticacao.md` ja estava nao rastreado antes do trabalho e foi preservado sem alteracoes.

## Validacao

- `:app:compileDebugKotlin`: passou.
- `:app:testDebugUnitTest`: passou.
- `:app:assembleDebug`: passou.
- `:app:compileDebugAndroidTestKotlin`: passou.
- `:app:connectedDebugAndroidTest`: nao executou; Gradle reportou `No connected devices!`.
- Os testes instrumentados incluem persistencia/isolamento do rascunho, confirmacao de agendamento para terceiro, preservacao de registro legado na migration e estados de cancelamento/falha/sessao do ViewModel de autenticacao. Precisam ser executados em emulador ou dispositivo conectado.
- `git diff --check`: sem erros.

O primeiro build revelou que o Firebase BoM mais recente selecionava metadados Kotlin incompativeis com a versao do projeto. O BoM foi fixado em `34.0.0`; a compilacao final passou.

## Estado do Git e pendencias

- Branch atual: `feature/autenticacao-persistencia`.
- Origem da branch: `feature/estados-da-tela`, conforme autorizacao do usuario para ignorar a origem originalmente exigida.
- Nenhum commit, push, merge, rebase ou operacao destrutiva foi realizado.
- O working tree contem os arquivos de implementacao listados e o prompt nao rastreado preexistente.
- Pendencias: configurar Firebase/Google Cloud e executar os testes instrumentados em dispositivo/emulador antes de aprovar a integracao.
