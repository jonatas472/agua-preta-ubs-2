# Disponibilidade demonstrativa da UBS

## Propósito

Este módulo representa uma agenda acadêmica local da UBS Água Preta. Os horários são simulados e não confirmam atendimento real. O aplicativo funciona sem conexão e mantém os agendamentos no Room.

Não existe integração com agenda real, SUS, ConecteSUS ou servidor externo.

## Arquitetura

O núcleo da solução está em `DisponibilidadeUbs.kt`:

- `RegraDisponibilidade` configura dias da semana, horários e datas bloqueadas.
- `DiaDisponibilidade` informa o estado de uma data.
- `HorarioDisponivel` informa livre ou ocupado.
- `AgendamentoViewModel` consulta o núcleo e impede gravação de horários ocupados.
- `AgendamentoRepository` continua sendo a única fonte de persistência dos agendamentos.

Nenhuma entidade ou DAO foi criado ou alterado.

## Regras simuladas

| Serviço | Dias demonstrativos | Horários simulados |
|---|---|---|
| Clínico Geral | Segunda a sexta | 08:00–11:30 e 13:00–16:30 |
| Odontologia | Terça e quinta | 09:00–16:00 |
| Vacinação | Segunda a sexta | 08:00–11:30 e 13:00–16:30 |
| Pré-Natal | Quarta-feira | 08:00–11:30 |

Os intervalos são de 30 minutos. As regras ficam centralizadas em `DisponibilidadeUbs.kt`, separadas da interface Compose.

## Ocupação

A combinação usada para identificar ocupação é:

```text
data + horário + serviço
```

Os campos de `Agendamento` são comparados exatamente após os formatos locais serem aplicados:

- data: `DD/MM/AAAA`;
- horário: `HH:MM`;
- serviço: nome cadastrado no Room.

Um horário continua disponível somente quando não existe agendamento local com essa combinação. Depois de salvar, o `StateFlow` dos agendamentos atualiza a consulta e remove o horário da disponibilidade.

## Estados disponíveis

`StatusDiaDisponibilidade` representa:

- `DISPONIVEL`: existe pelo menos um horário livre;
- `SEM_ATENDIMENTO`: o serviço não atende naquele dia;
- `PASSADO`: a data já ocorreu;
- `DATA_BLOQUEADA`: a data está configurada como bloqueada;
- `SEM_HORARIOS_LIVRES`: todos os horários daquele dia estão ocupados.

`StatusHorarioDisponibilidade` representa:

- `LIVRE`;
- `OCUPADO`;
- `BLOQUEADO`.

## Interface para Marília

Marília pode consultar os dados do ViewModel pelo estado:

```kotlin
val disponibilidade by agendamentoViewModel.disponibilidadeDia.collectAsState()
```

Para atualizar uma data e um serviço:

```kotlin
agendamentoViewModel.atualizarDisponibilidade(
    servico = nomeDoServico,
    data = "04/11/2026"
)
```

Depois da atualização, use `disponibilidade.status` e `disponibilidade.horarios`. Exiba horários com `status == StatusHorarioDisponibilidade.LIVRE` como disponíveis e os demais como indisponíveis.

Quando `status == SEM_HORARIOS_LIVRES`, informe que não existem horários livres no dia. Não altere a tela sem alinhar o texto e o desenho com Marília.

## Integração com Jonatas

Os agendamentos são lidos pelo `Flow<List<Agendamento>>` já fornecido pelo Room. Não altere `Agendamento`, `AgendamentoDao`, tabelas ou migrações sem alinhamento prévio.

O ViewModel bloqueia o horário ocupado antes de chamar `AgendamentoRepository.salvar()`. O Room continua responsável pela única persistência local.

## Testes

O teste `DisponibilidadeUbsTest` cobre:

- dia com horário disponível;
- dia sem atendimento;
- dia sem horários livres;
- horário ocupado;
- data passada;
- regras diferentes por serviço;
- atualização da consulta após agendamento local.

O teste unitário existente continua preservado.

## Limitações

- Não existe confirmação oficial da UBS.
- Não há calendário visual completo nesta entrega.
- Não há sincronização entre celulares.
- Os dias e horários podem ser alterados depois de aprovação da equipe.
- Não há bloqueio concorrente além da validação local no fluxo atual.

## Futuro com agenda real

Uma integração futura deve substituir apenas `DisponibilidadeUbs` por uma fonte remota autorizada ou unificar com ela. A interface deverá manter os estados abaixo e continuar usando `data + horário + serviço` até existir um identificador oficial definido pela UBS.
