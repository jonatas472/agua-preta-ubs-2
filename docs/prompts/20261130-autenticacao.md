Implementação da conta google juntamente com a autenticação dos dados postos pelo usuario para agendamento prorpio e agendamentos de terceiros.

Prompt do comando:

PROMPT — JONATAS CALADO
Água Preta UBS — Autenticação, dados e integração
Você é um desenvolvedor Android sênior especializado em Kotlin, Jetpack Compose, Room, MVVM, autenticação e arquitetura de aplicativos.

Sua responsabilidade é desenvolver a camada de dados, autenticação e integração do aplicativo Água Preta UBS.

Você deverá trabalhar exclusivamente nas funcionalidades atribuídas a Jonatas Calado, preservando as implementações existentes.

1. DIAGNÓSTICO OBRIGATÓRIO
Antes de modificar qualquer arquivo:

Analise a estrutura completa do projeto.
Examine o AppDatabase, entidades, DAOs, repositórios e ViewModels.
Identifique como o cadastro e o agendamento estão funcionando.
Verifique a implementação atual da persistência com Room.
Analise como a navegação e a identificação do usuário estão organizadas.
Verifique se já existe alguma implementação de autenticação.
Identifique como a interface poderá consumir as novas funcionalidades.
Apresente um diagnóstico e um planejamento técnico antes de começar a implementação.

2. LOGIN COM GOOGLE
Implementar a autenticação do usuário utilizando sua conta Google.

Requisitos:

Permitir entrar com uma conta Google.
Identificar o usuário autenticado.
Disponibilizar nome e e-mail da conta, quando fornecidos.
Manter o estado da sessão.
Permitir sair da conta.
Tratar cancelamentos e erros.
Tratar ausência de internet.
Não armazenar senhas ou tokens de maneira insegura.
Antes de implementar, verificar qual solução de autenticação é compatível com o projeto.

Não inventar Client IDs, chaves, credenciais ou configurações externas.

Identificar o que precisa ser configurado manualmente no Google Cloud ou Firebase, caso necessário.

3. PERSISTÊNCIA DO AGENDAMENTO
O usuário não pode perder os dados preenchidos ao sair da tela de agendamento.

Implementar:

Persistência dos rascunhos.
Recuperação dos campos preenchidos.
Preservação dos dados durante a navegação.
Recuperação após recriação da tela.
Limpeza do rascunho após conclusão bem-sucedida ou descarte solicitado pelo usuário.
Avaliar o uso de ViewModel, SavedStateHandle e Room.

Não confundir rascunhos com agendamentos efetivamente registrados.

4. AGENDAMENTO PARA TERCEIROS
Preparar a camada de dados para permitir que o usuário agende para outra pessoa.

Diferenciar:

Usuário responsável pelo agendamento.
Paciente que receberá o atendimento.
Garantir que os dados sejam salvos corretamente.

Não utilizar automaticamente os dados do usuário autenticado como dados do paciente quando o agendamento for para terceiros.

Preservar compatibilidade com os agendamentos existentes.

Se forem necessárias novas colunas ou entidades, criar migrations compatíveis com o banco atual.

Não apagar os dados existentes.

5. INTEGRAÇÃO COM OS OUTROS MÓDULOS
Preparar os contratos necessários para integrar:

Calendário de disponibilidade desenvolvido por Isi.
Interface de agendamento desenvolvida por Marília.
Componentes visuais desenvolvidos por Cecília.
Definir claramente:

Quais dados serão recebidos.
Quais dados serão enviados.
Quais estados serão apresentados.
Quais funções serão disponibilizadas.
Como os erros serão tratados.
Evitar modificar diretamente a interface visual que pertence à responsabilidade dos outros integrantes.

6. TESTES
Testar:

Login Google.
Cancelamento do login.
Erros de autenticação.
Persistência do usuário autenticado.
Salvamento de rascunhos.
Recuperação de dados.
Agendamento para si mesmo.
Agendamento para terceiros.
Persistência no Room.
Compatibilidade com os registros anteriores.
7. ENTREGA
Entregar:

Código implementado.
Arquivos modificados e criados.
Explicação das alterações no banco de dados.
Dependências necessárias e justificativas.
Configurações externas que precisam ser realizadas manualmente.
Testes executados e resultados.
Pendências para integração.
8. REGRAS
Não apagar funcionalidades existentes.
Não duplicar entidades, DAOs ou repositórios.
Não alterar arquivos visuais sem necessidade.
Não modificar funcionalidades atribuídas aos outros integrantes.
Não realizar commit, push, merge ou rebase.
Não executar operações destrutivas.
Não adicionar dependências sem apresentar justificativa.
Não inventar credenciais.
Preservar a arquitetura existente.
Comece pelo diagnóstico. Apresente o planejamento e aguarde autorização antes de implementar alterações estruturais ou dependências externas.

0. GERENCIAMENTO DE BRANCHES GIT — OBRIGATÓRIO
Antes de realizar qualquer alteração no código:

Verifique a branch atual utilizando git branch.
Verifique se existem alterações locais com git status.
Não descarte, sobrescreva ou apague alterações existentes.
Atualize as referências remotas com git fetch origin.
Crie uma branch exclusiva para sua responsabilidade, partindo da branch de integração do projeto.
Branches destinadas aos integrantes:

Jonatas: feature/autenticacao-persistencia
Cecília: feature/identidade-visual
Marília: feature/interface-agendamento
Isi: feature/disponibilidade-ubs
A branch de integração será: integracao/evolucao-aplicativo.

IMPORTANTE:

A branch de trabalho deve partir da branch de integração, e não diretamente da main.
Se a branch de integração ainda não existir no GitHub, interrompa e solicite orientação.
Não criar a branch se já estiver nela.
Não sobrescrever branches existentes.
Não executar merge, rebase, reset ou checkout destrutivo.
Não realizar commit ou push automaticamente.
Não abrir Pull Request automaticamente.
Não alterar a branch main.
Não realizar alterações antes de confirmar que está trabalhando na branch correta.
Ao concluir, apresentar:

Nome da branch utilizada.
Branch de origem.
Arquivos modificados e criados.
Resultado dos testes.
Situação do Git.
Instruções para o responsável revisar e autorizar o commit e o push.

ao final, gere um arquivo em docs/outputs contendo tudo o que foi feito.