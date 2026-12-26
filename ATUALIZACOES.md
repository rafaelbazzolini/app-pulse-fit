# Atualizações do Pulse Fit — 0.4.1

Abra **Ajustes → Atualizações → Verificar**. Quando houver uma versão nova, toque em **Atualizar**. O app baixa o APK, verifica SHA-256, pacote, variante e assinatura e solicita sua instalação. Não há botão separado de baixar/instalar nem uma segunda confirmação dentro do Pulse Fit. Seus treinos são mantidos ao instalar por cima.

O mesmo fluxo é usado no celular e no relógio. Quando as condições da API pública do Android permitem autoatualização, o Pulse Fit solicita instalação sem a confirmação extra do instalador. Se o sistema exigir confirmação, ela é aberta diretamente quando a tela de atualizações está em primeiro plano. Caso contrário, há um botão para retomá-la.

## Autorizações do sistema

O botão **Atualizar** não concede permissões ao aplicativo. Se o Android ainda exigir autorização de instalação para o Pulse Fit, o app abre a tela nativa correspondente. Após o usuário autorizar e voltar, a instalação é retomada, sem outro toque em instalar. Essa retomada só vale para uma solicitação recente, feita pelo usuário, com um APK baixado e válido; abrir o app com um arquivo em cache não autoriza uma instalação.

Alguns firmwares do Wear OS não oferecem essa tela. Políticas do sistema, o Bloqueador Automático da Samsung ou a proteção de propriedade de atualização também podem impedir a operação. O Pulse Fit informa o bloqueio; não desativa nem contorna essas proteções. Portanto, a distribuição por APK não garante atualizar com todas essas restrições ativas. A Samsung documenta que o Bloqueador Automático pode bloquear inclusive atualizações de apps instalados fora das lojas autorizadas.

O caminho de distribuição pelas lojas autorizadas usa as regras de atualização da própria loja. Para um app de celular e Wear OS, isso exige preparar e publicar a distribuição correspondente, com a conta e os requisitos da loja; não é um recurso que um botão dentro de um APK libera sozinho.

## Comparação com Vitra Radio

O atualizador **Atualizar e reiniciar** do Vitra Radio é implementado no cliente nativo de **macOS**. Ele valida um ZIP e usa um auxiliar para trocar o bundle `.app` e reabri-lo, em um diretório onde o usuário tem permissão de escrita. Esse mecanismo não substitui o instalador de pacotes do Android. A edição compartilhada do Vitra documenta um fluxo diferente.

Código comparado: https://github.com/rafaelbazzolini/vitra-radio/blob/main/Sources/VitraRadio/UpdateInstaller.swift
Documentação: https://github.com/rafaelbazzolini/vitra-radio/blob/main/docs/RELEASING.md

## Primeira atualização e testes

A versão já instalada usa seu próprio atualizador antigo para chegar à 0.4.1. O novo fluxo fica disponível depois de instalar esta versão. Não desinstale o aplicativo.

Os instaladores preservam o identificador e a assinatura originais. Downloads conferidos podem ser retomados após recriar a tela; arquivos alterados são rejeitados e podem ser baixados novamente. A validação automatizada e a compilação não substituem um teste físico em cada firmware de celular/relógio.

As fichas continuam podendo ser atualizadas separadamente do APK; planos próprios e sessões iniciadas mantêm suas versões. A implementação não modifica o plano original nem o histórico.

Referências oficiais:
- https://developer.android.com/reference/android/content/pm/PackageInstaller.SessionParams#setRequireUserAction(int)
- https://www.samsung.com/uk/support/mobile-devices/protect-your-galaxy-device-with-the-new-auto-blocker-feature/
