# Entrega — Disponibilidade demonstrativa da UBS

**Branch:** `feature/disponibilidade-ubs`  
**Origem:** `origin/integracao/correcao-funcionalidades`

## Resumo

Foi criado um núcleo independente para calcular disponibilidade demonstrativa por serviço e data. O módulo consulta os agendamentos já armazenados pelo Room e identifica horários ocupados pela combinação data, horário e serviço.

O ViewModel passou a oferecer `disponibilidadeDia` e `atualizarDisponibilidade(...)`. Antes de salvar, ele verifica a data e o horário contra o núcleo local.

Nenhuma entidade, DAO, migração, dependência Gradle ou tela Compose foi alterada nesta entrega. Os horários não são apresentados como oficiais.

## Arquivos criados

- `src/app/src/main/java/br/edu/ifpe/ubsaude/DisponibilidadeUbs.kt`
- `src/app/src/test/java/br/edu/ifpe/ubsaude/DisponibilidadeUbsTest.kt`
- `docs/20261201-disponibilidade-ubs.md`
- `docs/outputs/20261201-disponibilidade-ubs.md`

## Arquivos modificados

- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoValidation.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AgendamentoViewModel.kt`
- `src/app/src/main/res/values/strings.xml`

## Regra aplicada

```text
data + horário + serviço
```

Datas passadas, dias sem atendimento, datas bloqueadas e horários ocupados são recusados pelo ViewModel.

## Testes

Foram adicionados testes unitários puros para os estados principais e atualização após agendamento. A execução depende de um Android SDK disponível no ambiente.

## Situação Git

- Branch criada corretamente a partir da integração remota.
- Alteração anterior não rastreada do prompt preservada.
- Commit, push e Pull Request não realizados.

## Próximos responsáveis

**Marília:** consumir `disponibilidadeDia` e implementar o calendário somente após alinhar mensagens e identidade visual.

**Jonatas:** revisar a integração sem mudar entidade ou DAO antes da autorização.

**Isi:** solicitar o review da branch e autorizar commit/push.
