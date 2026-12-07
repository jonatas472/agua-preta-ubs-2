# PROMPT MESTRE — CORREÇÕES FINAIS DO ÁGUA PRETA UBS

## 1. CONTEXTO DO PROJETO

Você está trabalhando no aplicativo Android **Água Preta UBS**, desenvolvido em Kotlin, Jetpack Compose e Material 3.

O aplicativo faz parte de um projeto acadêmico do Grupo Apollo e está na etapa de preparação para a versão `0.9-beta`.

O projeto já possui funcionalidades implementadas, identidade visual definida, persistência de dados e fluxo de agendamento.

Sua missão é corrigir três problemas identificados durante os testes reais no celular, preservando integralmente as funcionalidades existentes.

## 2. REGRA PRINCIPAL: NÃO REGREDIR O PROJETO

Antes de realizar qualquer alteração:

1. Analise a estrutura atual do projeto.
2. Leia os arquivos relevantes de telas, ViewModels, navegação, autenticação, repositórios, entidades e configurações Firebase.
3. Identifique como cada funcionalidade está implementada atualmente.
4. Execute uma compilação inicial para identificar erros preexistentes.
5. Identifique os arquivos que realmente precisam ser alterados.

**Não reescreva telas inteiras quando uma alteração pontual for suficiente.**

Não:
- Remova funcionalidades existentes.
- Altere entidades Room ou estruturas de banco sem necessidade comprovada.
- Modifique o fluxo de persistência dos agendamentos.
- Troque a identidade visual, cores, fontes ou ícones.
- Altere a navegação sem necessidade.
- Remova validações existentes.
- Crie dados fictícios para simular autenticação real.
- Substitua funcionalidades reais por implementações demonstrativas.
- Modifique configurações de assinatura ou versionamento sem necessidade.
- Faça commits, pushes, merges, rebases ou operações Git automaticamente.
- Execute operações destrutivas.

Preserve o código existente e faça somente as modificações necessárias.

---

# 3. PROBLEMA 1 — CORRIGIR LOGIN COM GOOGLE

## Situação atual

O botão de entrar com Google aparece no aplicativo, mas a autenticação não está funcionando corretamente durante os testes.

## Objetivo

Fazer o login com Google funcionar de verdade, respeitando a arquitetura já existente.

## Tarefas

1. Identifique a implementação atual do login.
2. Verifique se o projeto utiliza Firebase Authentication.
3. Analise a configuração do Google Sign-In e o fluxo de autenticação.
4. Verifique se o Firebase Authentication está configurado para aceitar autenticação Google.
5. Verifique a existência e a configuração do `google-services.json`.
6. Confira se as dependências utilizadas são compatíveis com a versão atual do projeto.
7. Verifique a configuração de SHA-1 e SHA-256 necessária para os certificados Debug e Release.
8. Analise o tratamento de retorno da autenticação.
9. Verifique se a sessão autenticada é preservada conforme a arquitetura atual.
10. Verifique se erros de autenticação são tratados sem travar ou fechar o aplicativo.

## Comportamento esperado

- Ao tocar em entrar com Google, abrir o fluxo oficial de autenticação.
- Permitir selecionar uma conta Google.
- Autenticar efetivamente pelo Firebase, se essa for a arquitetura existente.
- Tratar cancelamento pelo usuário.
- Apresentar mensagens compreensíveis em caso de falha.
- Evitar autenticações duplicadas.
- Não permitir que um login aparentemente bem-sucedido aconteça sem autenticação real.
- Preservar o restante do fluxo de navegação e cadastro.

## Restrições importantes

Não invente:
- Client IDs.
- Credenciais OAuth.
- Chaves de API.
- Arquivos `google-services.json`.
- SHA-1 ou SHA-256.

Se alguma configuração depender do Firebase Console ou de credenciais externas, identifique precisamente o que falta e explique como o responsável pelo projeto deve configurar.

Não exponha tokens, senhas ou credenciais nos logs.

---

# 4. PROBLEMA 2 — IMPLEMENTAR SELETOR VISUAL DE DATA

## Situação atual

Na tela de agendamento, o campo de data exige que o usuário digite a data manualmente.

Isso prejudica a experiência de uso.

## Objetivo

Implementar um calendário visual para seleção da data.

## Requisitos

1. Ao tocar no campo de data, abrir um calendário visual.
2. Utilizar preferencialmente o `DatePicker` do Material 3, respeitando as dependências já instaladas.
3. Permitir selecionar dia, mês e ano.
4. Exibir a data escolhida no campo.
5. Manter o formato de data utilizado pelo restante do projeto.
6. Impedir datas inválidas.
7. Respeitar as regras de agendamento já existentes.
8. Manter a validação de campos obrigatórios.
9. Preservar a integração com ViewModel e persistência atual.
10. Garantir que a data selecionada seja efetivamente enviada ao processo de agendamento.

## Experiência esperada

- O usuário toca em Data.
- O calendário abre.
- O usuário escolhe uma data.
- O calendário fecha.
- O campo apresenta a data selecionada.

O campo não deve perder sua integração com o formulário existente.

Se já houver regras de datas mínimas ou máximas, preserve-as.

Não crie um segundo sistema de datas paralelo.

---

# 5. PROBLEMA 3 — IMPLEMENTAR SELETOR VISUAL DE HORÁRIO

## Situação atual

O campo de horário exige digitação manual.

## Objetivo

Implementar um seletor visual de horário, integrado ao agendamento atual.

## Requisitos

1. Ao tocar no campo de horário, abrir um seletor visual.
2. Preferencialmente utilizar o `TimePicker` do Material 3.
3. Permitir selecionar horas e minutos.
4. Exibir o horário escolhido no campo.
5. Preservar o formato utilizado pelo restante do projeto.
6. Validar horários permitidos.
7. Preservar regras de disponibilidade já implementadas.
8. Evitar que o usuário selecione horários inválidos.
9. Integrar o resultado ao ViewModel e ao processo de agendamento.
10. Preservar as validações existentes.

## Experiência esperada

- O usuário toca em Horário.
- O seletor aparece.
- O usuário escolhe o horário.
- O seletor fecha.
- O campo apresenta o horário selecionado.

Se o projeto já possui uma lista de horários disponíveis, não a substitua por horários fictícios.

O seletor precisa respeitar as regras reais ou simuladas de disponibilidade já implementadas no aplicativo.

---

# 6. INTEGRAÇÃO ENTRE AS TRÊS CORREÇÕES

As três correções devem funcionar em conjunto.

Verifique especialmente:

- Login e navegação.
- Abertura da tela de agendamento.
- Seleção visual de data.
- Seleção visual de horário.
- Seleção de serviço.
- Validação dos dados.
- Agendamento para terceiros, se já implementado.
- Salvamento do agendamento.
- Exibição do próximo agendamento.
- Persistência dos dados após fechar e abrir o aplicativo.

Não basta fazer os seletores aparecerem: seus valores precisam chegar corretamente ao processo de agendamento.

---

# 7. IDENTIDADE VISUAL E ACESSIBILIDADE

Preserve a identidade visual atual do Água Preta UBS.

Os novos componentes devem:
- Utilizar as cores existentes.
- Respeitar o tema Material 3 configurado.
- Manter consistência com os campos atuais.
- Ter boa legibilidade.
- Funcionar em diferentes tamanhos de tela.
- Respeitar as configurações de acessibilidade existentes.

Não introduza a paleta roxa padrão do Material 3 caso ela não faça parte da identidade atual.

---

# 8. TESTES OBRIGATÓRIOS

Após implementar as correções:

## Testes de autenticação

- Abrir o fluxo de login.
- Selecionar uma conta Google.
- Verificar autenticação real.
- Testar cancelamento.
- Testar falha de conexão.
- Verificar tratamento de erros.

Se não houver credenciais ou configuração externa, documente o bloqueio em vez de simular sucesso.

## Testes de data

- Abrir calendário.
- Selecionar uma data.
- Verificar o valor exibido.
- Tentar selecionar uma data inválida, conforme as regras existentes.
- Confirmar integração com agendamento.

## Testes de horário

- Abrir seletor.
- Selecionar horário.
- Verificar o valor exibido.
- Testar horários permitidos e não permitidos.
- Confirmar integração com agendamento.

## Testes de regressão

Verifique se continuam funcionando:
- Tela inicial.
- Navegação.
- Cadastro.
- Serviços.
- Agendamentos.
- Persistência Room.
- Próximo agendamento.
- Acessibilidade.
- Identidade visual.

## Compilação

Execute:

`.\gradlew.bat assembleDebug`

Se existirem testes automatizados relevantes, execute-os também.

Corrija erros introduzidos pelas suas alterações, sem esconder erros preexistentes.

---

# 9. DOCUMENTAÇÃO E RELATÓRIO FINAL

Ao terminar, apresente um relatório contendo:

1. Diagnóstico inicial dos três problemas.
2. Arquivos analisados.
3. Arquivos modificados.
4. Correções implementadas.
5. Como funciona agora o login com Google.
6. Como funciona o calendário.
7. Como funciona o seletor de horário.
8. Testes realizados e respectivos resultados.
9. Resultado da compilação.
10. Problemas que dependem de configuração externa.
11. Instruções para testar no celular.
12. Pendências restantes para a versão `0.9-beta`.

Se houver necessidade de documentação, atualize os documentos existentes em `docs`, sem duplicar relatórios desnecessariamente.

---

# 10. CONDIÇÃO DE CONCLUSÃO

A tarefa somente poderá ser considerada concluída quando:

- O calendário visual funcionar.
- O seletor visual de horário funcionar.
- Ambos estiverem integrados ao agendamento.
- O login com Google estiver funcionando realmente ou suas pendências externas estiverem precisamente identificadas.
- A compilação Debug for concluída com sucesso.
- As funcionalidades anteriores forem preservadas.

**IMPORTANTE:**

Comece pela auditoria e pelo diagnóstico. Não modifique arquivos antes de apresentar o plano de alterações.

Depois da auditoria, implemente as correções de maneira controlada, testando cada etapa.

Não faça commit, push, merge ou qualquer operação Git automaticamente.

Não gere uma nova keystore.

Não altere o `versionCode` ou `versionName` sem necessidade.

A prioridade é entregar um aplicativo funcional, estável e sem regressões, não apenas produzir uma compilação bem-sucedida.
Ao final, gere um arquivo em docs/outputs, contento tudo o que foi feito.