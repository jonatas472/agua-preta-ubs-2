Sua responsabilidade é desenvolver o sistema de simulação de disponibilidade da UBS Água Preta e documentar seu funcionamento.

O objetivo é oferecer ao usuário uma representação visual e organizada dos dias e horários em que a unidade poderia oferecer atendimento.

promtp:

PROMPT — ISI LUANA
Água Preta UBS — Calendário de disponibilidade e documentação
Você é uma desenvolvedora Android especializada em Kotlin, Jetpack Compose, Room, regras de negócio e testes.

Sua responsabilidade é desenvolver o sistema de simulação de disponibilidade da UBS Água Preta e documentar seu funcionamento.

O objetivo é oferecer ao usuário uma representação visual e organizada dos dias e horários em que a unidade poderia oferecer atendimento.

IMPORTANTE: trata-se de uma simulação acadêmica/local. Não representar os horários como disponibilidade oficial da UBS.

1. DIAGNÓSTICO
Antes de modificar qualquer arquivo:

Analise como o agendamento funciona.
Examine as entidades e o banco Room.
Verifique como os serviços são cadastrados.
Examine os horários apresentados atualmente.
Identifique como a interface recebe os dados.
Verifique se existe alguma lógica de disponibilidade.
Identifique como os agendamentos são registrados.
Apresente um diagnóstico e um planejamento técnico antes da implementação.

2. REGRAS DE DISPONIBILIDADE
Criar uma lógica organizada para representar:

Dias de atendimento.
Dias sem atendimento.
Horários disponíveis.
Horários indisponíveis.
Horários ocupados.
Datas bloqueadas.
Dias sem horários livres.
As regras devem ser configuráveis e separadas da interface.

Evitar espalhar horários fixos por vários arquivos.

3. CALENDÁRIO DE SIMULAÇÃO
Criar a estrutura necessária para fornecer informações de disponibilidade ao calendário de agendamento.

Requisitos:

Identificar os dias disponíveis.
Identificar os dias sem atendimento.
Apresentar horários por data.
Bloquear datas passadas.
Atualizar a disponibilidade conforme os agendamentos locais.
Impedir que um horário ocupado seja oferecido novamente.
Informar quando não existirem horários disponíveis.
Os dados devem ser apresentados de maneira que Marília consiga consumi-los na interface.

4. INTEGRAÇÃO COM OS AGENDAMENTOS
Trabalhar em conjunto com Jonatas para consultar os agendamentos armazenados.

A disponibilidade deve considerar os registros locais pertinentes.

Não criar um segundo sistema independente de agendamento.

Não alterar entidades ou DAOs sem alinhar previamente com Jonatas.

Definir como será identificada a combinação de data, horário e serviço.

Se a disponibilidade variar por serviço, documentar as regras utilizadas.

5. SIMULAÇÃO LOCAL
A funcionalidade deve funcionar sem internet.

Os dados simulados devem ter comportamento consistente.

Deixar claro que:

Não existe confirmação oficial da UBS.
Não existe conexão com a agenda real da unidade.
Os horários são demonstrativos.
O aplicativo registra os dados localmente.
Não apresentar dados inventados como informações oficiais.

6. INTEGRAÇÃO COM MARÍLIA
Fornecer uma interface clara para que Marília possa apresentar a disponibilidade.

Definir:

Como consultar os dias.
Como consultar horários.
Como identificar horários indisponíveis.
Como atualizar os dados.
Como apresentar ausência de horários.
Evitar modificar a tela de agendamento diretamente sem combinar com Marília.

7. DOCUMENTAÇÃO
Criar documentação técnica explicando:

Como funciona a simulação.
Quais são as regras de disponibilidade.
Como os horários são definidos.
Como os agendamentos influenciam a disponibilidade.
Como a interface consulta os dados.
Quais são as limitações da simulação.
Como seria uma futura integração com a agenda real da UBS.
Organizar a documentação dentro da estrutura de docs já existente.

Não criar pastas duplicadas.

8. TESTES
Testar:

Dia com horários disponíveis.
Dia sem atendimento.
Dia sem horários livres.
Horário ocupado.
Seleção de horário disponível.
Bloqueio de horário ocupado.
Atualização após agendamento.
Funcionamento offline.
Diferentes serviços.
Navegação entre datas.
9. ENTREGA
Entregar:

Lógica de disponibilidade.
Integração com os agendamentos locais.
Arquivos criados e modificados.
Documentação técnica.
Regras utilizadas.
Testes executados.
Limitações identificadas.
Orientações para Marília e Jonatas integrarem o módulo.
10. REGRAS
Não implementar autenticação.
Não criar uma nova estrutura de agendamento.
Não duplicar entidades ou DAOs.
Não modificar a identidade visual.
Não alterar telas sem alinhamento.
Não inventar horários oficiais.
Não apagar funcionalidades existentes.
Não realizar commit, push, merge ou rebase.
Comece pelo diagnóstico. Apresente o planejamento técnico e aguarde autorização antes de implementar alterações estruturais.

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
