# MISSÃO: Finalização do Água Preta UBS — Identidade, testes, assinatura e release v0.9-beta

Você será o responsável técnico por finalizar a atividade de identidade visual e distribuição do aplicativo Água Preta UBS, seguindo as exigências do professor.

O projeto já passou por etapas de desenvolvimento e recebeu um novo ícone criado pelo Image Asset Studio. Sua missão é analisar o estado atual, preservar o que já foi feito e executar as tarefas restantes.

**IMPORTANTE: não refaça o ícone nem substitua a identidade visual já aprovada. Primeiro faça uma auditoria do projeto.**

## 1. CONTEXTO DO PROJETO

- Aplicativo: Água Preta UBS.
- Grupo: Apollo.
- Package: `br.edu.ifpe.ubsaude`.
- Tecnologia: Kotlin, Android e Jetpack Compose.
- Identidade principal do aplicativo: ícone de calendário verde com símbolo de saúde e relógio.
- Identidade institucional: logotipo oficial do Governo Municipal de Água Preta.
- Ferramentas utilizadas: VS Code, Android Studio e GitHub.

A imagem do calendário foi organizada na pasta `loja/` e utilizada no Image Asset Studio para gerar os ícones do aplicativo.

A logo institucional do Governo de Água Preta deve ser preservada separadamente para utilização dentro das telas do aplicativo.

## 2. REGRAS OBRIGATÓRIAS

1. Não remova funcionalidades existentes.
2. Não refaça o ícone já gerado.
3. Não substitua o logo institucional.
4. Não altere o package name sem necessidade.
5. Não apague arquivos ou recursos existentes.
6. Não descarte alterações locais de outros integrantes.
7. Não faça commits, pushes, merges, rebases, resets ou publicação de releases automaticamente.
8. Não crie uma segunda keystore se o grupo já possuir uma.
9. Nunca coloque senhas ou arquivos de keystore no GitHub.
10. Não escreva senhas em texto puro no Gradle.
11. Não invente resultados de testes.
12. Não declare uma etapa concluída sem evidência.
13. Se uma operação exigir autorização, intervenção manual ou informação do grupo, explique antes de prosseguir.

Trabalhe em etapas e apresente relatórios objetivos.

# FASE 1 — AUDITORIA COMPLETA

Antes de modificar qualquer arquivo, analise:

- Estrutura completa do projeto.
- Módulo Android principal.
- `build.gradle` ou `build.gradle.kts`.
- `AndroidManifest.xml`.
- `strings.xml`.
- Arquivos de cores.
- Arquivos de temas.
- Recursos `mipmap`.
- Recursos `drawable`.
- Pasta `loja`.
- Pasta `docs`.
- `.gitignore`.
- Configurações de assinatura.
- Configuração de versionamento.
- Estado atual do Git.

Verifique se o Image Asset Studio já gerou os seguintes recursos:

- `mipmap-mdpi`
- `mipmap-hdpi`
- `mipmap-xhdpi`
- `mipmap-xxhdpi`
- `mipmap-xxxhdpi`

Confira se os arquivos `ic_launcher` e `ic_launcher_round` existem, quando aplicável.

Verifique se o manifesto utiliza:

`@mipmap/ic_launcher`

Não gere novamente os ícones se eles já estiverem corretos.

## Verificação da imagem da loja

Confira o arquivo:

`loja/icone-512.png`

Verifique:

- Se existe.
- Se é PNG.
- Se possui exatamente 512x512 pixels.
- Se não está deformado.
- Se o desenho está centralizado.
- Se corresponde à identidade visual aprovada.

Se o arquivo estiver ausente ou incorreto, informe o problema e explique como corrigir. Não substitua silenciosamente a imagem original.

Ao terminar, apresente um diagnóstico completo e aguarde autorização para realizar as alterações.

# FASE 2 — LIMPEZA DA IDENTIDADE VISUAL

Verifique e corrija, se necessário:

### Nome do aplicativo

- O nome visível deve estar centralizado em `strings.xml`.
- O manifesto deve utilizar a string correspondente.
- Preservar o nome Água Preta UBS.

### Cores

A cor principal de referência é:

`#668D3D`

Verifique se ela está centralizada no arquivo de cores adequado.

Confira a existência de cores roxas padrão que ainda estejam sendo utilizadas indevidamente.

Preserve a identidade verde do aplicativo e não faça substituições indiscriminadas.

### Tema

Verifique se o `AndroidManifest.xml` utiliza o tema correto do próprio aplicativo.

Confira a compatibilidade com Material 3 e Jetpack Compose, caso estejam presentes.

Não crie temas duplicados.

### Logo institucional

Verifique se o logo oficial do Governo de Água Preta está preservado separadamente do ícone do aplicativo.

Se a imagem estiver em `drawable-nodpi`, confira sua referência no código.

Não remova nem substitua essa imagem.

# FASE 3 — VERSIONAMENTO

Confira no Gradle:

- `applicationId`
- `versionCode`
- `versionName`

Valores de referência da entrega:

- `applicationId`: `br.edu.ifpe.ubsaude`
- `versionCode`: `9`, se não houver numeração superior já utilizada.
- `versionName`: `0.9-beta`

Não reduza um versionCode existente.

Não altere o identificador do aplicativo sem justificativa.

A versão final `1.0` está reservada para a entrega de 10/12.

# FASE 4 — SEGURANÇA DA KEYSTORE

Verifique se o grupo já possui uma keystore compartilhada.

O arquivo pode estar fora da pasta do projeto e não deve ser procurado apenas no repositório.

Se não houver informação suficiente, solicite confirmação ao responsável.

Se já existir uma keystore:

- Não crie outra.
- Não substitua a existente.
- Não altere suas senhas.
- Não mova o arquivo sem autorização.

Se ainda não existir:

Explique como criar pelo Android Studio em:

`Build → Generate Signed App Bundle / APK → APK → Next → Create new`

O arquivo deverá ser guardado fora do repositório.

Exemplo de localização:

`C:\ChavesAndroid\AguaPretaUBS\grupo.jks`

Confira se o `.gitignore` contém:

`*.jks`
`*.keystore`

Preserve as regras existentes.

Não inclua:
- Arquivos de keystore.
- Senhas.
- Credenciais privadas.
- Configurações que exponham segredos.

Não gere uma keystore automaticamente.

# FASE 5 — COMPILAÇÃO E FUNCIONAMENTO

Antes de preparar a release, execute:

`.\gradlew assembleDebug`

Se houver erros:

1. Identifique a causa.
2. Explique o problema.
3. Corrija somente o necessário.
4. Preserve as funcionalidades.
5. Execute novamente.

Depois, execute também a compilação release, quando a configuração permitir:

`.\gradlew assembleRelease`

Informe o resultado real.

A compilação não comprova o funcionamento no celular.

O responsável pelo grupo ainda deverá instalar o aplicativo e testar as telas principais.

Não declare que o teste físico foi realizado sem confirmação.

# FASE 6 — PREPARAÇÃO DO APK ASSINADO

Oriente o responsável a utilizar:

`Build → Generate Signed App Bundle / APK → APK`

Configurações:

- Module: `app`.
- Build Variant: `release`.
- Keystore: a chave compartilhada do grupo.
- Assinatura: utilizar as opções compatíveis recomendadas pelo Android Studio.

Após a geração, identificar o caminho real do arquivo.

O resultado esperado é:

`app-release.apk`

Verifique se o APK foi gerado na variante release e não na debug.

Não publique nem compartilhe o arquivo automaticamente.

Se a assinatura depender de preenchimento manual, explique cada etapa.

# FASE 7 — DOCUMENTAÇÃO DO TESTE DE CORREDOR

Crie ou atualize:

`docs/teste-instalacao.md`

O documento deverá conter um modelo para preenchimento:

- Data do teste.
- Dispositivo utilizado.
- Confirmação de que a pessoa pertence a outro grupo.
- Resultado da instalação.
- Resultado da abertura.
- Aparência do ícone.
- Nome do aplicativo.
- Facilidade de navegação.
- Dificuldades encontradas.
- Funcionalidades testadas.
- Problemas identificados.
- Sugestões de melhoria.
- Resultado geral.

Não invente informações.

O teste deverá ser feito por uma pessoa real de outro grupo, recebendo o aparelho sem explicações sobre o aplicativo.

Crie apenas o modelo de registro, deixando os resultados para o responsável preencher.

# FASE 8 — ORGANIZAÇÃO DO GIT

A branch exigida pelo professor é:

`feature/identidade-e-release`

Antes de qualquer alteração de branch, verifique:

`git status`

`git branch`

`git fetch origin`

`git branch -a`

Identifique:

- Branch atual.
- Alterações locais.
- Branch solicitada.
- Existência da branch remota.
- Branch-base correta.

Não presuma que a branch-base é `main`.

Não sobrescreva branches existentes.

Se a branch solicitada não existir, apresente o diagnóstico e peça confirmação sobre a base correta.

Não faça commit, push, merge, rebase ou reset.

Organize as alterações em grupos que permitam commits separados:

1. Identidade visual e manifesto.
2. Configuração e validação do ícone.
3. Versionamento.
4. Segurança e `.gitignore`.
5. Documentação do teste.

O APK não deve ser incluído como arquivo comum do repositório.

# FASE 9 — PULL REQUEST E RELEASE

O professor exige:

- Pull Request na branch `feature/identidade-e-release`.
- Commits separados por assunto.
- Release `v0.9-beta`.
- Arquivo `app-release.apk` anexado à release.

A tag `v1.0` está reservada para 10/12.

Prepare as orientações para o responsável:

1. Revisar as alterações.
2. Realizar os commits separados.
3. Publicar a branch.
4. Abrir o Pull Request.
5. Aguardar a revisão e integração.
6. Gerar ou confirmar o APK assinado da versão integrada.
7. Criar a release `v0.9-beta`.
8. Anexar o APK à release.

Não execute essas operações automaticamente.

# FASE 10 — RELATÓRIO FINAL

Ao terminar as tarefas autorizadas, apresente:

### A. Diagnóstico
O que já estava correto e o que precisava de correção.

### B. Arquivos modificados
Liste todos os arquivos e explique as alterações.

### C. Arquivos criados
Liste os novos arquivos.

### D. Testes
Informe comandos e resultados reais.

### E. Assinatura
Informe se a keystore foi encontrada, se a configuração foi validada e se o APK release foi gerado.

Nunca exponha senhas.

### F. Etapas manuais
Liste o que ainda depende do responsável pelo grupo.

### G. GitHub
Informe a branch, a branch-base, as alterações pendentes e os passos para abrir o PR.

### H. Checklist do professor
Classifique cada requisito como:

- Concluído e verificado.
- Parcialmente concluído.
- Pendente.
- Dependente de teste manual.

### I. Próximos passos
Apresente uma sequência objetiva para terminar a entrega.

# INSTRUÇÃO FINAL

Comece pela auditoria.

Não modifique arquivos antes de apresentar o diagnóstico e o planejamento.

Depois da autorização, execute as etapas em ordem, preservando o trabalho do grupo.

A prioridade é garantir que o Água Preta UBS compile, funcione no celular, tenha identidade visual correta, esteja configurado para release e possa ser entregue com APK assinado e documentação do teste de instalação.
Ao final, gere um .md em /outputs contendo tudo o que foi feito.