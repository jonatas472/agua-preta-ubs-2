# Relatório de identidade visual e profissionalização

Data: 30/11/2026

## Gerenciamento Git

- Branch utilizada: `feature/identidade-visual`
- Branch de origem criada: `integracao/evolucao-aplicativo`
- Base remota utilizada para criar a branch de integração: `origin/integracao/correcao-funcionalidades`
- A branch exigida pelo prompt não existia no remoto; o usuário autorizou a criação da branch local.
- Nenhum commit, push, merge, rebase ou pull request foi realizado.

## Diagnóstico visual

- A identidade existente já utiliza verde, branco e tipografia simples de forma coerente.
- Os principais problemas eram tipografia Material 3 incompleta, bordas pouco padronizadas e repetição de cores literais.
- A tela inicial concentrava os elementos sem rolagem explícita e podia ficar apertada em telas menores.
- O cabeçalho da home misturava unidade, localização e logo em uma hierarquia muito pequena.
- A logo atual não apresentou distorção ou problema que justificasse substituí-la. Por isso, foi preservada e teve seu uso reduzido a uma altura consistente.

## Planejamento executado

1. Organização da paleta semântica e da tipografia Material 3.
2. Criação de componentes compartilhados para cartões e botão primário.
3. Revisão da tela inicial para melhorar hierarquia e adaptação vertical.
4. Aplicação dos componentes compartilhados em agendamento, confirmação, serviços, agendamentos e perfil.
5. Revisão final por diff e compilação.

## Arquivos modificados

- `src/app/src/main/java/br/edu/ifpe/ubsaude/ui/theme/Color.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/ui/theme/Theme.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/ui/theme/Type.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/AccessibilityPreferences.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/MainActivity.kt`
- `src/app/src/main/java/br/edu/ifpe/ubsaude/Screens.kt`

## Arquivo criado

- `src/app/src/main/java/br/edu/ifpe/ubsaude/UiComponents.kt`

## Melhorias implementadas

- Paleta verde revisada com cores de superfície, contorno, erro e sucesso.
- Tipografia com estilos para títulos, corpo e rótulos.
- Componentes `UbsCard` e `UbsPrimaryButton` para reutilização visual.
- Tela inicial com logo mais consistente, localização legível e conteúdo com rolagem vertical.
- Botão principal da home com altura reduzida e contorno visível.
- Cartões padronizados em todas as telas principais.
- Tela de confirmação preparada para rolar em telas menores.
- Mantida a opção de texto ampliado e alto contraste.

## Padrões recomendados

### Cores

- Primária: `#4F7A32`
- Secundária: `#355D27`
- Terciária: `#739F4D`
- Verde claro: `#EAF4E3`
- Superfície variante: `#F4F7F2`
- Contorno: `#B8C2B1`
- Erro: `#B42318`
- Sucesso: `#2E7D32`

### Tipografia

- Título grande: 22sp, peso bold
- Título médio: 18sp, peso bold
- Corpo grande: 16sp
- Corpo médio: 14sp
- Rótulo grande: 14sp, peso bold

### Cartões e botões

- Cartões: `UbsCard`, borda `1.dp`, raio `16.dp`, fundo branco.
- Ações principais: `UbsPrimaryButton`, altura `56.dp`, raio `12.dp`, contorno verde.
- Ações da home: superfície verde clara com contorno verde e altura mínima adequada ao toque.

## Orientação para outros integrantes

- Utilize `UbsCard` para cartões de calendário, disponibilidade e resumo de agendamento.
- Utilize `UbsPrimaryButton` para a ação principal de confirmação.
- Use `MaterialTheme.typography` em vez de definir tamanhos arbitrários.
- Use `accessibleBorderColor()`, `accessiblePrimaryColor()` e `accessibleButtonColor()` para respeitar alto contraste.
- Não altere regras de disponibilidade, banco, entidades ou autenticação.

## Testes e validações

- `git diff --check`: passou sem erros de whitespace.
- Revisão do diff das telas: concluída.
- `gradlew :app:assembleDebug`: não foi iniciado corretamente devido à ausência de SDK Android configurado. O Gradle informou: “SDK location not found” e pediu `ANDROID_HOME` ou `sdk.dir`.
- Nenhum SDK Android foi encontrado nas variáveis do ambiente nem em `C:\Users\miran\AppData\Local\Android\Sdk`.

## Pendências

- Executar o build em uma máquina ou sessão com Android SDK configurado.
- Verificar visualmente em pelo menos uma tela pequena e uma resolução padrão.
- Validar a aparência da logo em `28.dp`, `36.dp` e `44.dp`.
- Confirmar os estilos visuais específicos do calendário com Marília.
- Enviar esta branch para revisão antes de commit e push.

## Situação do Git

- Branch ativa: `feature/identidade-visual`
- Alterações aguardando revisão:
  - seis arquivos modificados;
  - um componente novo;
  - um relatório novo.
- Não foram apagados recursos existentes nem alteradas regras funcionais.
