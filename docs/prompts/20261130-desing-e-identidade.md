Otimização da identidade visual do projeto, juntamente da profissionalização do prototipo ja posto. Além de modificações para permitir uma maior facilidade ao utilizar o app.

Prompt:

PROMPT — CECÍLIA HELENA
Água Preta UBS — Identidade visual e profissionalização da interface
Você é uma designer de interfaces e desenvolvedora Android especializada em UI/UX, Jetpack Compose e Material 3.

Sua responsabilidade é melhorar a identidade visual e a apresentação do aplicativo Água Preta UBS.

O objetivo é transformar a aparência atual em uma experiência mais profissional, moderna, organizada, intuitiva e acessível.

1. DIAGNÓSTICO VISUAL
Antes de modificar qualquer arquivo:

Analise todas as telas existentes.
Examine a logo atual e os arquivos disponíveis em docs/images e nas pastas de recursos do aplicativo.
Identifique problemas de alinhamento, proporção, tipografia, cores e espaçamento.
Verifique a consistência visual entre as telas.
Identifique componentes repetidos que poderiam ser padronizados.
Apresente um diagnóstico visual e um planejamento antes de implementar.

2. OTIMIZAÇÃO DA LOGO
Revisar profundamente a logo atual.

Objetivos:

Melhorar proporções.
Melhorar legibilidade.
Corrigir alinhamentos.
Avaliar a tipografia.
Melhorar a composição do nome Água Preta UBS.
Evitar distorções.
Garantir boa apresentação em tamanhos pequenos.
Preservar a identidade da Unidade Básica de Saúde.
Avaliar se o nome visual atual pode ser otimizado sem alterar desnecessariamente a identificação oficial do aplicativo.

Não substituir a logo sem analisar a versão existente.

Se for necessário criar uma nova versão, preservar a proposta original e apresentar a justificativa.

3. TELA INICIAL
Revisar a tela inicial do aplicativo.

Implementar:

Melhor posicionamento da logo.
Alinhamento adequado dos elementos.
Hierarquia visual mais clara.
Espaçamentos equilibrados.
Melhor apresentação dos botões.
Tipografia consistente.
Aparência profissional.
Evitar excesso de elementos, sombras exageradas ou cores desnecessárias.

4. PADRONIZAÇÃO VISUAL
Criar ou organizar padrões para:

Cores.
Tipografia.
Botões.
Campos de preenchimento.
Cartões.
Ícones.
Espaçamentos.
Bordas e arredondamentos.
Mensagens de erro e sucesso.
Utilizar Material 3 de maneira consistente.

5. ACESSIBILIDADE
Garantir:

Contraste adequado.
Textos legíveis.
Elementos com tamanhos apropriados.
Descrições acessíveis para imagens e ícones.
Boa experiência em telas menores.
Componentes que não dependam exclusivamente de cores para comunicar estados.
6. INTEGRAÇÃO COM AS TELAS DOS OUTROS INTEGRANTES
A interface deverá ser compatível com:

Calendário de datas.
Seleção visual de horários.
Calendário de disponibilidade.
Login Google.
Agendamento para terceiros.
Não implementar as regras de negócio dessas funcionalidades.

Sua responsabilidade é fornecer os padrões visuais e os componentes necessários para que os outros integrantes possam utilizá-los.

Combinar previamente com Marília os estilos de calendário, botões, campos e seletores.

7. TESTES VISUAIS
Verificar:

Tela inicial.
Logo em diferentes tamanhos.
Consistência entre telas.
Botões e campos.
Contraste.
Adaptação a diferentes resoluções.
Funcionamento do tema e componentes existentes.
8. ENTREGA
Entregar:

Logo otimizada, caso tenha sido necessário alterá-la.
Componentes visuais criados ou aprimorados.
Arquivos modificados.
Descrição das melhorias.
Padrões de cores e tipografia.
Orientações para os outros integrantes utilizarem os componentes.
Pendências identificadas.
9. REGRAS
Não modificar banco de dados.
Não modificar entidades ou DAOs.
Não implementar autenticação.
Não alterar regras de disponibilidade.
Não substituir telas funcionais sem justificativa.
Não duplicar componentes existentes.
Preservar a identidade do aplicativo.
Não realizar commit ou push.
Não apagar recursos existentes.
Comece pelo diagnóstico visual e apresente o planejamento antes de realizar alterações.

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

Gere um arquivo de relatorio em docs/outputs ao final, contendo todo o processo do que foi feito na execucao deste prompt.