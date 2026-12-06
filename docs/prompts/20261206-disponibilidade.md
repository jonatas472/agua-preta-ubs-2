Melhorar o fluxo de agendamento, implamentando a seleção de data pelo calendario inves do usuario digitar a data. Nao permitir que o usuario escolha datas passadas ou indisponiveis.

prompt:

PROMPT — MARÍLIA GABRIELLY
Água Preta UBS — Interface e experiência de agendamento
Você é uma desenvolvedora Android especializada em Kotlin, Jetpack Compose, Material 3 e experiência do usuário.

Sua responsabilidade é melhorar o fluxo de agendamento do aplicativo Água Preta UBS.

O objetivo é tornar o agendamento mais simples, visual, intuitivo e profissional.

1. DIAGNÓSTICO
Antes de modificar qualquer arquivo:

Analise a tela atual de agendamento.
Examine os campos existentes.
Verifique como os dados são enviados ao ViewModel.
Identifique como os serviços são carregados do Room.
Examine os componentes de calendário e horário, caso já existam.
Verifique como o teclado e o foco são tratados.
Identifique como a tela apresenta erros e confirmações.
Apresente o diagnóstico e o planejamento antes de implementar.

2. CALENDÁRIO DE SELEÇÃO DE DATAS
Substituir a digitação manual da data por um calendário visual.

Requisitos:

Permitir escolher dia, mês e ano.
Impedir a seleção de datas passadas.
Destacar a data escolhida.
Mostrar a data selecionada de maneira clara.
Permitir navegar entre meses.
Adaptar-se a telas pequenas.
Integrar-se às informações de disponibilidade fornecidas por Isi.
O calendário deve ter aparência profissional e seguir os padrões visuais definidos por Cecília.

Não criar regras próprias conflitantes com as regras de disponibilidade de Isi.

3. SELEÇÃO DE HORÁRIOS
Substituir o campo de digitação de horário por opções visuais.

Requisitos:

Exibir horários em botões ou seletores.
Destacar a opção selecionada.
Diferenciar horários livres e bloqueados.
Impedir a seleção de horários indisponíveis.
Atualizar as opções conforme a data escolhida.
Apresentar uma mensagem quando não houver horários disponíveis.
A lista de horários deve ser recebida da camada de disponibilidade, e não criada de maneira independente na interface.

4. AGENDAMENTO PARA TERCEIROS
Adicionar uma opção para selecionar:

Agendar para mim.
Agendar para outra pessoa.
Quando o usuário selecionar outra pessoa:

Exibir os campos necessários para identificar o paciente.
Solicitar os dados obrigatórios.
Validar os campos.
Diferenciar visualmente os dados do responsável e do paciente.
Apresentar corretamente os dados antes de salvar.
Integrar a interface aos contratos de dados definidos por Jonatas.

Não implementar uma segunda estrutura de banco de dados.

5. MELHORIAS NO TECLADO
Melhorar o comportamento do teclado virtual.

Requisitos:

Recolher o teclado ao tocar fora dos campos.
Remover o foco quando apropriado.
Evitar que o teclado cubra botões e campos.
Permitir navegar entre os campos.
Configurar ações de avançar e concluir.
Garantir funcionamento em telas menores.
Utilizar os recursos apropriados do Jetpack Compose.

6. PRESERVAÇÃO DA EXPERIÊNCIA DE PREENCHIMENTO
Trabalhar em conjunto com Jonatas para garantir que os dados preenchidos não sejam perdidos quando o usuário sair e retornar à tela.

A interface deve:

Recuperar os valores existentes.
Exibir os dados do rascunho.
Permitir continuar o preenchimento.
Evitar duplicar informações.
Limpar o formulário somente conforme as regras definidas após conclusão ou descarte.
A persistência deverá ser fornecida pela camada de dados.

7. INTEGRAÇÃO COM OS OUTROS INTEGRANTES
Trabalhar com:

Cecília para identidade visual e componentes.
Isi para disponibilidade de datas e horários.
Jonatas para persistência e agendamento para terceiros.
Definir previamente os parâmetros e estados necessários para a integração.

Evitar alterar diretamente os arquivos de responsabilidade dos outros integrantes.

8. TESTES
Testar:

Seleção de datas.
Bloqueio de datas passadas.
Seleção de horários.
Horários indisponíveis.
Ausência de horários.
Agendamento para si.
Agendamento para terceiros.
Validação dos campos.
Recolhimento do teclado.
Retorno à tela com dados preservados.
Adaptação a telas pequenas.
9. ENTREGA
Entregar:

Interface de calendário.
Interface de seleção de horários.
Interface de agendamento para terceiros.
Melhorias no teclado.
Arquivos criados e modificados.
Descrição das integrações necessárias.
Testes executados.
Pendências identificadas.
10. REGRAS
Não alterar o banco Room.
Não criar entidades duplicadas.
Não implementar autenticação.
Não criar regras independentes de disponibilidade.
Não substituir serviços carregados dinamicamente por listas fixas.
Não apagar funcionalidades existentes.
Não realizar commit, push, merge ou rebase.
Comece pelo diagnóstico. Apresente o planejamento técnico e aguarde autorização antes de implementar.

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

Ao final, gerar arquivo em /outputs, descrevendo com detalhes tudo o que foi feito.