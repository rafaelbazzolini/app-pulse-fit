# Pulse Fit — instalação e primeiro treino

Versão beta 0.1.1, criada para seu Galaxy S25 Ultra e Galaxy Watch Ultra. Sem assinatura, anúncios ou cadastro. O relógio não exige uma licença extra.

## Arquivos

- `Pulse_Fit_Celular.apk`: instale somente no celular.
- `Pulse_Fit_Watch.apk`: instale somente no relógio.
- `Pulse_Fit_Projeto_Privado.zip`: código-fonte, mídias, testes e chave pessoal para futuras atualizações. Guarde este arquivo em local privado.

## Instalar no celular

1. Baixe e abra `Pulse_Fit_Celular.apk` no S25 Ultra.
2. Autorize a instalação por esse aplicativo quando o Android solicitar. Dependendo das suas configurações, o Bloqueador Automático da Samsung pode impedir a instalação; siga as opções oferecidas pelo próprio aparelho.
3. Instale e abra **Pulse Fit**.

Essa beta é distribuída diretamente, fora da Play Store. Não é necessário desinstalar aplicativos de treino já existentes.

## Instalar no Galaxy Watch Ultra

Não basta abrir o APK do relógio no celular. Ele precisa ser instalado no próprio Watch. Para esta beta, use um computador com Android SDK Platform-Tools (ADB). Não é necessário comprar um aplicativo para fazer isso.

1. Baixe os Platform-Tools para seu computador em https://developer.android.com/tools/releases/platform-tools e extraia a pasta.
2. Deixe o computador e o relógio na mesma rede Wi-Fi. Mantenha o relógio pareado ao S25 Ultra pelo Galaxy Wearable.
3. No relógio, abra **Configurações → Sobre o relógio → Informações do software**. Toque repetidamente em **Versão do software** até habilitar as opções de desenvolvedor. Os nomes podem variar com a versão da One UI Watch.
4. Volte às configurações e abra **Opções do desenvolvedor**. Ative a depuração ADB e a **Depuração sem fio**.
5. Abra **Parear novo dispositivo** e anote o IP, a porta de pareamento e o código temporário mostrados no relógio.
6. No terminal, dentro da pasta dos Platform-Tools, execute no Mac/Linux:

```bash
./adb pair IP_DO_RELOGIO:PORTA_DE_PAREAMENTO
```

Digite o código quando solicitado. No Windows, use `adb.exe` ou `./adb.exe`, conforme o terminal.

7. Volte à tela principal de **Depuração sem fio**. Use agora a porta de conexão dessa tela — ela pode ser diferente da porta de pareamento:

```bash
./adb connect IP_DO_RELOGIO:PORTA_DE_CONEXAO
./adb devices
```

8. Instale o APK do relógio usando o caminho onde você o salvou:

```bash
./adb -s IP_DO_RELOGIO:PORTA_DE_CONEXAO install -r "/caminho/Pulse_Fit_Watch.apk"
```

9. Após a mensagem `Success`, abra **Pulse Fit** na lista de aplicativos do relógio. Depois da instalação, desative a depuração sem fio; ela não é necessária para sincronizar os treinos.

Referências oficiais: https://developer.android.com/training/wearables/get-started/debug-wifi e https://developer.samsung.com/health/sensor/guide/connect-watch.html.

## Verificar a sincronização antes de treinar

1. Abra o Pulse Fit nos dois aparelhos, com eles conectados pelo Galaxy Wearable.
2. No celular, inicie o treino. No relógio, aguarde aparecer **Continuar treino**. Se necessário, use **Preferências e sincronização → Tentar sincronizar**.
3. Continue no relógio e registre uma série, informando carga e repetições. Verifique se ela aparece no celular.
4. No celular, registre outra série e confira no relógio.
5. Para testar offline, desconecte temporariamente os dispositivos, registre séries diferentes e depois reconecte. Use **Tentar sincronizar** e verifique se ambas foram preservadas.
6. Se esse teste não funcionar, continue registrando em um único aparelho até investigarmos a conexão; os dados ficam salvos localmente.

Evite iniciar uma sessão diferente em cada aparelho ao mesmo tempo. O app preserva ambas, mas elas serão dois treinos distintos. Para compartilhar um treino, inicie em um aparelho e retome a mesma sessão no outro.

## Como usar

- **Meu plano:** consulte as quatro fichas e as demonstrações.
- **Iniciar treino:** abre a próxima ficha da sequência.
- **Registrar série:** informe a carga em kg e as repetições realizadas. Para halteres, registre o peso de um halter, mantendo sempre o mesmo critério. Nos exercícios sem carga externa, use 0 kg.
- **Editar série / Desmarcar:** corrige marcações feitas por engano.
- **Como executar:** mostra o GIF e instruções em português. No relógio, toque para abrir, evitando gastar bateria com animação permanente na tela do treino.
- **Descanso:** toque para escolher 30, 60, 90 ou 120 segundos. O prazo é salvo; a vibração ocorre com o app aberto. Nesta versão não existe alarme em segundo plano.
- **Salvar e sair:** conserva o treino para retomar depois.
- **Concluir treino:** pede confirmação se houver séries pendentes e avança para a próxima ficha. É preciso ter pelo menos uma série registrada.
- **Histórico e cargas:** mostra as sessões e os valores registrados.
- **Preferências:** escolha 3 ou 4 dias e altere entre readaptação e plano completo. Mudanças de fase afetam novos treinos.

## Seu plano inicial

A readaptação vem ativada, limitando a duas séries por exercício. Use carga leve e deixe 3–4 repetições de reserva. Após as primeiras duas semanas, se estiver recuperando bem, altere para o plano completo. Se precisar fazer só uma série na retomada, conclua a sessão com as demais não realizadas, em vez de marcá-las como feitas.

Com quatro dias: segunda Superiores A; terça Pernas A; quinta Superiores B; sexta Pernas B. Com três dias: segunda, quarta e sexta, continuando a sequência entre semanas.

As demonstrações disponíveis levaram a algumas escolhas específicas: puxada com pegada neutra; panturrilha sentada; elevação pélvica no solo em lugar da máquina; abdominal curto com pernas apoiadas. Essas variantes estão identificadas no plano.

## Backup e atualizações

No celular, use **Preferências → Exportar backup** e salve o JSON em uma pasta sua. **Importar backup** combina os eventos sem duplicá-los. Não há conta nem backup automático em servidor.

Exporte antes de desinstalar. Para atualizar, instale a nova versão por cima da anterior, mantendo o mesmo identificador e a mesma assinatura. A chave incluída no arquivo de projeto privado permite continuar atualizando sem apagar os dados; não publique esse arquivo.

## O que esta beta ainda precisa validar

A instalação, o encaixe da interface na tela redonda e a entrega real entre S25 Ultra e Watch Ultra precisam ser testados nos seus aparelhos. Um aparelho conectado não é uma confirmação de recebimento de todas as alterações; a interface não afirma que tudo foi sincronizado quando isso não foi comprovado.

Os GIFs alternam duas poses, não mostram a trajetória contínua ou a velocidade ideal. As ilustrações são referências e não avaliam sua execução. Se houver dúvida sobre a regulagem, peça uma demonstração presencial antes de usar carga.

Sem sensores, integração com Samsung Health, cronômetro com alarme em segundo plano ou editor livre de fichas nesta beta. Essas funções podem ser acrescentadas ao projeto.
