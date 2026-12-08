# Aviso de privacidade — Água Preta UBS (beta)

**Versão do aplicativo:** 0.9-beta (`versionCode` 9)  
**Responsável pelo projeto:** Grupo Apollo  
**Contato para dúvidas:** pendente de validação e preenchimento pelos responsáveis do Grupo Apollo antes de qualquer distribuição pública.

Este aviso descreve o comportamento identificado no código desta versão beta. Ele não substitui uma revisão jurídica nem confirma políticas operacionais que não estejam implementadas no aplicativo.

## Informações tratadas

Para preencher uma solicitação de agendamento, o aplicativo solicita:

- nome do paciente;
- número do Cartão SUS;
- serviço, data e horário selecionados;
- indicação de que o paciente é ou não o responsável pelo preenchimento.

Se a pessoa entrar com Google quando a integração estiver configurada, o código obtém do Firebase Authentication o identificador do usuário e, quando disponíveis, nome e e-mail. Esses dados do responsável podem ser associados localmente ao registro do agendamento. O código também salva os dados do formulário incompleto como rascunho local.

## Finalidade e armazenamento

Os dados do formulário são usados pelo aplicativo para validar, guardar e exibir as solicitações e seus rascunhos. O código persiste esses dados no banco Room `ubs_database` no armazenamento privado do aplicativo no dispositivo. A grade de serviços e horários é demonstrativa; não há envio do agendamento para a UBS nem confirmação remota de consulta.

O aplicativo está configurado com `allowBackup="true"`. As regras de backup existentes não declaram exclusões para o banco Room. Conforme a versão do Android e as configurações de backup/transferência do dispositivo, os dados do aplicativo podem ser incluídos em backup ou transferência do sistema. O projeto não define um prazo de retenção nem oferece, nesta versão, uma ação para excluir agendamentos já salvos. O rascunho pode ser descartado pela interface.

## Login e serviços externos

O código contém login com Google usando Android Credential Manager e Firebase Authentication. O seletor de conta é tratado pelos componentes Google disponíveis no dispositivo, e a credencial (ID token Google) é usada para autenticar no Firebase. Nesse fluxo, informações de conta necessárias à autenticação são processadas por esses serviços externos; o código não envia para o Firebase os dados do formulário de agendamento como uma solicitação à UBS.

Na compilação local examinada, existe um `google-services.json` ignorado pelo Git, correspondente ao package `br.edu.ifpe.ubsaude` e com cliente OAuth Web; os recursos Firebase e `default_web_client_id` foram incluídos no APK Debug. O arquivo não é distribuído neste repositório. Essa verificação estrutural não confirma que o provedor Google esteja habilitado no console Firebase, que as assinaturas estejam cadastradas ou que o login tenha sido testado com sucesso. Os responsáveis devem confirmar essas condições e os termos aplicáveis antes da distribuição.

## Compartilhamento e limitações

Não foi encontrado código de API ou backend para sincronizar cadastros, disponibilidade ou agendamentos com a UBS. Os agendamentos ficam no banco local do aplicativo; a autenticação Google, quando configurada e utilizada, envolve Google e Firebase. A possibilidade de backup do Android descrita acima também se aplica.

O aplicativo não apresenta, no código examinado, política implementada de retenção ou exclusão dos agendamentos salvos. Não se deve interpretar este aviso como garantia de criptografia específica, anonimização, eliminação automática ou integração oficial com sistemas públicos de saúde.

## Solicitações e esclarecimentos

Para perguntar sobre os dados tratados ou solicitar esclarecimentos, procure o canal de contato oficial informado pelo Grupo Apollo. **O grupo ainda precisa inserir aqui um endereço ou canal real de contato**; nenhum contato foi inferido ou inventado neste documento.
