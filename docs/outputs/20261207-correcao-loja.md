# Relatório — materiais da loja e preparação do lançamento

## Resumo

O repositório foi revisado conforme o plano de identidade visual, documentação e materiais de lançamento. A arte final existente foi preservada e reutilizada. Foi identificada uma divergência real: embora houvesse artes personalizadas, o `AndroidManifest.xml` apontava para os recursos de launcher gerados pelo modelo padrão do Android Studio, cujo foreground ainda exibia o robô Android. O Manifest agora usa um novo recurso de ícone personalizado gerado a partir da arte final já existente, em cinco densidades. Não houve alteração de funcionalidade nem dos valores de versão.

## Resultado por requisito

| Requisito | Situação | Arquivo |
|---|---|---|
| Ícone personalizado | Corrigido com a arte final já existente, sem redesenho | `loja/icone-512.png`, `src/app/src/main/AndroidManifest.xml`, `src/app/src/main/res/mipmap-*/ic_launcher_approved.png` |
| Descrição do aplicativo | Criada com recursos verificados e limitações beta explícitas | `loja/descricao.md` |
| Política de privacidade | Criada com dados, Room, autenticação e backup descritos conforme o código; contato precisa ser confirmado | `loja/privacidade.md` |
| Capturas de tela | Pendentes; pasta contém instruções, não imagens fictícias | `loja/screenshots/README.md` |
| Teste de instalação em outro grupo | Modelo preparado; teste real pendente | `docs/teste-instalacao.md` |
| Configuração de versão | Verificada, sem alteração | `src/app/build.gradle.kts` |
| Extração de `Agendamento` | Verificada; definição única em arquivo próprio | `docs/entidade-agendamento.md`, `src/app/src/main/java/br/edu/ifpe/ubsaude/Agendamento.kt` |

## Ícone e identidade visual

- A arte existente `loja/logo-512-definitivo.png` tem dimensões de 512×512 pixels e foi escolhida como fonte, sem alteração visual.
- Foi copiada byte a byte para `loja/icone-512.png`.
- SHA-256 da arte 512×512: `EFB425F9BD22BA52C766FB04AE1915B7E18F9F5B0DD373C60CEEFDBA9B843014`.
- O ícone de launcher foi gerado em densidades mdpi, hdpi, xhdpi, xxhdpi e xxxhdpi, dimensionado a partir da mesma arte. O Manifest declara `@mipmap/ic_launcher_approved` tanto para `android:icon` quanto para `android:roundIcon`.
- A paleta e as telas do aplicativo não foram alteradas. Os antigos recursos padrão continuam no projeto, mas deixaram de ser os recursos selecionados pelo Manifest.

## Descrição, privacidade e escopo das funcionalidades

A descrição limita as afirmações ao que está no app: solicitação de agendamento salva localmente, grade demonstrativa de serviços/horários, lista de registros e acessibilidade de texto ampliado/alto contraste. Ela não promete reserva, confirmação remota, integração oficial com a UBS ou com sistemas do SUS.

A política foi baseada no código atual: formulário coleta nome, Cartão SUS, serviço, data e horário; Room persiste solicitações e rascunhos em `ubs_database`; os dados da solicitação não são enviados a um backend da UBS. O arquivo local ignorado `src/app/google-services.json` passou por verificação estrutural sem expor seus valores: tem cliente Android compatível e cliente OAuth Web, e os recursos Firebase foram incluídos no APK Debug. Isso não comprova que o provedor Google esteja habilitado no console ou que a autenticação tenha sido testada com sucesso. O Manifest permite backup do app e as regras existentes não excluem o banco, portanto a política sinaliza que o sistema Android pode incluir dados em backup/transferência. Não foi inventado prazo de retenção, criptografia ou mecanismo de exclusão de registros salvos.

O código examinado não contém uma tela/fluxo de vacina acessível pela navegação, apesar de existirem strings antigas de interface relacionadas a vacinas. A descrição da loja não apresenta essa função como implementada.

## Versão e validação

`src/app/build.gradle.kts` foi inspecionado: `applicationId` `br.edu.ifpe.ubsaude`, `versionCode` 9 e `versionName` `0.9-beta`. Os valores foram preservados. A configuração `release` mantém `isMinifyEnabled = false`; o bloco de release não declara um `signingConfig` explícito, então a assinatura de distribuição continua dependendo de configuração externa do responsável.

O ícone e o Manifest mudaram, portanto foi necessário gerar um APK atualizado:

- `.\gradlew.bat :app:assembleDebug` — **BUILD SUCCESSFUL**.
- APK: `src/app/build/outputs/apk/debug/app-debug.apk`.
- Tamanho: 22.003.394 bytes; SHA-256: `765C5E724AFCB4EF921D55D26697B6056AB73A5BA86934CBF1FC7714BB939A4C`.
- `aapt dump badging` confirmou package `br.edu.ifpe.ubsaude`, versão `0.9-beta`/`9`, nome `UBS+` e recursos `ic_launcher_approved` nas cinco densidades.
- `git diff --check` passou.

Esse build valida compilação e empacotamento dos recursos, não instalação ou usabilidade em um celular de outro grupo. O teste real ainda precisa ser executado e registrado no modelo. Capturas também dependem da execução manual do app.

## Arquivos criados/modificados

- Criados: `loja/icone-512.png`, `loja/descricao.md`, `loja/privacidade.md`, `loja/screenshots/README.md`, `docs/entidade-agendamento.md`, este relatório e os recursos de ícone de launcher nas cinco densidades.
- Modificados: `src/app/src/main/AndroidManifest.xml`, `docs/teste-instalacao.md`.
- Não modificados: funcionalidades Kotlin, navegação, banco, autenticação, `versionCode` e `versionName`.

## Pendências humanas

1. O Grupo Apollo deve confirmar e inserir um canal de contato verdadeiro na política de privacidade.
2. Capturar telas reais, revisar que não contenham dados pessoais e adicionar as imagens à pasta `loja/screenshots/`.
3. Testar instalação e abertura do APK em aparelho de uma pessoa de outro grupo e preencher todos os resultados reais em `docs/teste-instalacao.md`.
4. Validar com os responsáveis a política de backup/transferência do Android, o estado do provedor Google no Firebase e a autenticação real antes de publicação.
5. Configurar a assinatura de release autorizada e produzir o artefato de distribuição apropriado, se a avaliação/publicação exigir.

Não foi criado commit nem realizado push. Nenhuma funcionalidade do aplicativo foi alterada.
