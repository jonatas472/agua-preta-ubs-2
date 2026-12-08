# FINALIZAÇÃO DO ÁGUA PRETA UBS — IDENTIDADE VISUAL, DOCUMENTAÇÃO E LANÇAMENTO

Você está trabalhando no repositório oficial do projeto **Água Preta UBS**, desenvolvido pelo Grupo Apollo.

Todos os integrantes trabalham no mesmo projeto, compartilhando a mesma base de código e o mesmo repositório GitHub.

Sua missão é analisar o estado atual do projeto e concluir as pendências relacionadas à identidade visual, documentação e materiais de lançamento, seguindo as exigências do professor.

## REGRAS FUNDAMENTAIS

1. Trabalhe exclusivamente na versão atual do projeto.
2. Não procure nem considere cópias antigas ou projetos paralelos.
3. Não altere funcionalidades existentes.
4. Não faça refatorações desnecessárias.
5. Não exclua arquivos existentes.
6. Não substitua materiais visuais já aprovados.
7. Não altere configurações de versão que já foram corrigidas.
8. Não invente informações sobre funcionalidades, testes ou políticas de privacidade.
9. Não execute commits ou pushes automaticamente.
10. Preserve integralmente o funcionamento atual do aplicativo.

## 1. IDENTIDADE VISUAL E ÍCONE

O ícone personalizado do Água Preta UBS já foi desenvolvido e aplicado ao aplicativo utilizando o Image Asset Studio.

Verifique:

- Se os ícones personalizados estão corretamente aplicados.
- Se todas as densidades necessárias estão presentes.
- Se o AndroidManifest.xml utiliza o ícone correto.
- Se o aplicativo não utiliza mais o ícone padrão do Android Studio.
- Se existe uma imagem PNG de 512x512 pixels em `loja/icone-512.png`.

Caso o PNG esteja ausente, procure o material original já existente no projeto.

Não crie uma identidade visual diferente nem substitua o ícone aprovado.

Se não encontrar o arquivo original, informe a pendência.

## 2. DESCRIÇÃO DO APLICATIVO

Criar ou revisar:

`loja/descricao.md`

O documento deve conter:

- Nome: Água Preta UBS.
- Objetivo do aplicativo.
- Problema que o projeto busca resolver.
- Público-alvo.
- Principais funcionalidades implementadas.
- Benefícios para os usuários.
- Relação com o ODS 3 — Saúde e Bem-Estar.
- Identificação do Grupo Apollo.
- Versão atual do aplicativo.

Utilize linguagem profissional, objetiva e comercial, como a descrição de um produto tecnológico.

Não prometa funcionalidades que não estejam implementadas.

Não afirme que existe integração oficial com os sistemas da UBS ou confirmação automática de consultas sem comprovação no código.

## 3. POLÍTICA DE PRIVACIDADE

Criar ou revisar:

`loja/privacidade.md`

Inspecione o código para identificar os mecanismos reais de armazenamento, autenticação e tratamento de dados.

O documento deverá explicar:

- Quais informações pessoais são solicitadas.
- Para que os dados de agendamento são utilizados.
- Como funciona a autenticação do usuário.
- Se existe utilização do Firebase.
- Como os dados são armazenados.
- Quais informações permanecem localmente no dispositivo.
- Quais dados são compartilhados com serviços externos.
- Como o usuário pode solicitar esclarecimentos sobre seus dados.

IMPORTANTE:

Não invente práticas de segurança, criptografia, exclusão de dados ou políticas de retenção.

Caso alguma informação não possa ser confirmada pelo código, sinalize a necessidade de validação pelos responsáveis.

A política deverá corresponder ao funcionamento real do aplicativo e à sua versão beta.

## 4. CAPTURAS DE TELA

Criar ou revisar a pasta:

`loja/screenshots/`

Verifique se já existem capturas reais do aplicativo.

Caso existam:

- Selecione as melhores imagens.
- Organize os arquivos.
- Utilize nomes descritivos.
- Evite duplicações.

Sugestão de nomes:

- `01-tela-inicial.png`
- `02-agendamento.png`
- `03-servicos.png`
- `04-acessibilidade.png`

Utilize somente telas realmente implementadas.

Não crie imagens fictícias ou mockups apresentados como capturas reais.

Caso não existam capturas, crie um README.md com a relação das telas que precisam ser capturadas manualmente.

## 5. CONFIGURAÇÃO DE VERSÃO

O problema de divergência entre os projetos já foi resolvido. Todos trabalham na mesma base de código.

A configuração atual do projeto já foi ajustada pelos responsáveis.

Inspecione o arquivo Gradle do módulo Android e confirme:

- versionCode.
- versionName.
- Configuração atual de lançamento.

Não altere esses valores.

Não restaure configurações antigas nem diminua o versionCode.

Se encontrar alguma inconsistência, apenas informe no relatório final.

## 6. DOCUMENTAÇÃO DO TESTE DE INSTALAÇÃO

Verifique se existe:

`docs/teste-instalacao.md`

Caso não exista, crie o documento para registrar o teste de instalação do APK em um celular de outro grupo.

Inclua os seguintes campos:

- Nome do aplicativo.
- Versão testada.
- Modelo do dispositivo.
- Versão do Android.
- Origem do APK.
- Procedimento de instalação.
- Resultado da instalação.
- Resultado da abertura.
- Funcionalidades verificadas.
- Problemas encontrados.
- Conclusão.

IMPORTANTE:

O teste precisa acontecer em um dispositivo real de outro grupo.

Não invente resultados.

Deixe os campos que dependem do teste real identificados como pendentes de preenchimento.

## 7. REVISÃO DA DOCUMENTAÇÃO TÉCNICA

Verifique se existe documentação sobre a entidade `Agendamento`.

O professor solicitou que o grupo explicasse a extração da entidade para um arquivo próprio.

Prepare uma explicação técnica contendo:

- Por que a entidade foi separada de `Data.kt`.
- Como a separação melhora a organização do código.
- O que a duplicação da definição de Agendamento causava.
- Como a mudança facilita manutenção e reutilização.
- Qual arquivo passou a concentrar a definição da entidade.

Inspecione o código atual para utilizar os nomes reais dos arquivos e estruturas.

Não modifique a implementação já realizada.

Se necessário, documente a explicação em `docs/`.

## 8. REVISÃO FINAL

Depois de executar as tarefas:

1. Verifique todos os arquivos criados.
2. Verifique todos os arquivos modificados.
3. Confirme que os caminhos estão corretos.
4. Confira se os documentos correspondem às funcionalidades existentes.
5. Confirme que a identidade visual foi preservada.
6. Verifique se nenhuma funcionalidade foi alterada.
7. Identifique todas as pendências que dependem de intervenção humana.
8. Informe se alguma alteração exige gerar um novo APK.

Não faça commit nem push.

## 9. RELATÓRIO FINAL

Apresente uma tabela com o resultado:

| Requisito | Situação | Arquivo |
|---|---|---|
| Ícone personalizado | Concluído/Pendente | loja/icone-512.png |
| Descrição do aplicativo | Concluído/Pendente | loja/descricao.md |
| Política de privacidade | Concluído/Pendente | loja/privacidade.md |
| Capturas de tela | Concluído/Pendente | loja/screenshots/ |
| Teste de instalação | Preparado/Pendente | docs/teste-instalacao.md |
| Configuração de versão | Verificada | build.gradle.kts |
| Extração de Agendamento | Verificada | Arquivo correspondente |

Ao finalizar, apresente também:

- Arquivos criados.
- Arquivos modificados.
- Pendências restantes.
- Testes que precisam ser realizados manualmente.
- Necessidade ou não de gerar um novo APK.

**OBJETIVO FINAL:** deixar o repositório oficial do Água Preta UBS organizado, documentado e preparado para a avaliação e apresentação do produto, sem comprometer nenhuma funcionalidade existente.

Ao final, gere um documento em docs/outputs contendo tudo o que foi feito.