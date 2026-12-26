# Atualizações do Pulse Fit

## Celular
Em Ajustes → Atualizações pelo GitHub, consulte a publicação, baixe o APK e confirme a instalação pelo Android. Não desinstale: atualizar por cima mantém os registros.

## Galaxy Watch Ultra
A partir da versão 0.3.0, o Pulse Fit usa a API nativa de autoatualização do Android. No próprio relógio:

1. Abra Atualizações pelo GitHub.
2. Use Autorizar instalações e permita que o Pulse Fit solicite instalações, se o sistema oferecer essa tela. Essa configuração é necessária uma vez.
3. Verifique atualizações, baixe a versão nova e toque em instalar. Confirme no Pulse Fit.
4. O Android verifica as condições e instala. O aplicativo pode fechar; reabra e confira a versão instalada.

A versão 0.2.0 ainda não contém esse mecanismo. A instalação inicial da 0.3.0 no relógio precisa ser feita pelo método que já funciona no seu aparelho. Isso não exige desinstalar a versão antiga.

A instalação permanece sujeita à autorização de fontes desconhecidas, às políticas da Samsung e à compatibilidade da versão do Android. Algumas versões do Wear OS não oferecem a tela dessa autorização ou a confirmação extra. Nessa configuração, o app informa o bloqueio: não há promessa de instalação irrestrita em todo firmware. Se a tela da permissão estiver ausente, uma autorização inicial via ADB poderá ser necessária. Não há cliente ADB nem dependência do GeminiMan dentro do Pulse Fit.

A implementação foi compilada e verificada por testes automatizados. O fluxo de autoatualização ainda precisa ser validado fisicamente no Galaxy Watch Ultra do usuário, incluindo a permissão inicial e uma atualização subsequente.

## Integridade e dados
Os downloads são limitados ao repositório configurado, têm SHA-256 verificado e exigem o mesmo pacote, a mesma assinatura e a versão esperada. A variante de relógio também é conferida. As fichas podem ser atualizadas separadamente; sessões iniciadas mantêm sua ficha original.

Referência da API: https://developer.android.com/reference/android/content/pm/PackageInstaller.SessionParams#setRequireUserAction(int)
