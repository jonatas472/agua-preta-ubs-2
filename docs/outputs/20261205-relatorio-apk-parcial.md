# Relatório de Preparação para Release v0.9-beta — UBS+

## A. Diagnóstico da Auditoria
- **Ícones**: Já gerados via Image Asset Studio em todas as densidades (hdpi a xxxhdpi). O manifesto aponta corretamente para `@mipmap/ic_launcher`.
- **Identidade**: O nome do app foi mantido como "UBS+" conforme instrução. O logo institucional `logo_ubs.png` está preservado.
- **Versionamento**: O projeto estava na versão 1.0 (v1). Foi ajustado para 9 (v0.9-beta) para seguir o cronograma de entrega.
- **Impedimento**: Existe um arquivo inválido em `res/drawable/logo-512-2.png`. O uso de hifens em nomes de recursos impede a compilação do Android.

## B. Arquivos Modificados
- `app/src/main/res/values/colors.xml`: Removidas cores padrão e centralizada a paleta verde oficial.
- `app/build.gradle.kts`: Atualizados `versionCode` (9) e `versionName` (0.9-beta).

## C. Arquivos Criados
- `docs/teste-instalacao.md`: Modelo para registro do teste de usabilidade com terceiros.

## D. Status dos Testes
- **AssembleDebug**: FALHOU devido ao nome do arquivo `logo-512-2.png`.
- **AssembleRelease**: Pendente (aguardando correção do nome do arquivo).

## E. Próximos Passos (Ação Manual Necessária)
1. **Renomear** `app/src/main/res/drawable/logo-512-2.png` para `logo_512_2.png` no Android Studio (Refactor > Rename).
2. **Executar** `.\gradlew assembleDebug` novamente para validar o funcionamento.
3. **Gerar o APK assinado** utilizando a Keystore do grupo (conforme orientações na Fase 6 do prompt).
