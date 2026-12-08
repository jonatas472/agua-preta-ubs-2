# Organização da entidade `Agendamento`

A entidade Room `Agendamento` está definida em `src/app/src/main/java/br/edu/ifpe/ubsaude/Agendamento.kt`. Antes da extração, sua declaração ficava junto das demais entidades em `Data.kt`; a separação colocou o modelo de agendamento no próprio arquivo, enquanto `Data.kt` permaneceu responsável pelas entidades `Cadastro` e `Vacina`.

Manter uma única definição de `Agendamento` evita divergências entre cópias da classe. Se a mesma classe fosse declarada duas vezes no mesmo pacote, o código não compilaria; se houvesse cópias com nomes ou campos divergentes, cada parte do projeto poderia passar a depender de uma estrutura diferente. As mudanças no modelo também ficariam mais difíceis de localizar e revisar.

O arquivo dedicado deixa explícita a fronteira da entidade, facilita encontrar seus campos e anotações Room e permite que DAOs, repositório, validação e ViewModel reutilizem a mesma classe. A extração não altera, por si só, a persistência nem as regras de agendamento: `AgendamentoDao` continua usando a classe única declarada em `Agendamento.kt`.
