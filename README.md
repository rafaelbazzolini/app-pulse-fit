# Pulse Fit

Aplicativo Android e Wear OS para treinos de hipertrofia, com fichas de três ou quatro dias, demonstrações offline, registro de séries/cargas e sincronização entre celular e relógio.

## Versão 0.4.2 beta

- 16 animações com posições intermediárias de ida e volta, offline, com pausa e meia velocidade. As duas variações de apoio/máquina são sinalizadas, preservando a ficha original. Veja [as demonstrações](DEMONSTRACOES.md).
- Atualização com um botão: baixar, verificar e solicitar instalação no celular e no Watch. Usa a API pública de autoatualização quando autorizada; as exigências e bloqueios do sistema continuam valendo. Veja [o guia de atualizações](ATUALIZACOES.md).
- Planos próprios em **Meus treinos**, com editor, biblioteca, modelos por modalidade, circuitos, cronômetro e registros por repetições, tempo ou distância. Consulte [o guia de planos](MEUS-TREINOS.md).
- O plano original continua ativo e protegido; editar exige criar uma cópia. Histórico, readaptação e sequência original são preservados. Salvar outro plano não o ativa.
- Interface objetiva nos dois apps: sem slogans, com botões curtos e menos texto repetido. Orientações e ajuda ficam em diálogos sob demanda.
- Visual esportivo em laranja vivo e azul escuro nos dois apps, incluindo o ícone.
- Preferências → **Atualizações pelo GitHub** consulta `updates/latest.json` na branch `main`.
- Conteúdo de treino pode ser atualizado sem instalar outro APK. Fichas baixadas são validadas, armazenadas offline e sincronizadas pelo Wearable Data Layer.
- Cada sessão nova fixa uma versão da ficha. Sessões antigas continuam usando a ficha original embutida; sessões em andamento e histórico não mudam quando o conteúdo é atualizado.
- Para atualizar o aplicativo, o download confere SHA-256, identificador, versão, tipo de aparelho e certificado original. A instalação pede autorização do sistema.
- No Watch, após confirmação dentro do Pulse Fit, a API nativa solicita a atualização do próprio pacote sem forçar uma tela extra do instalador. Exige autorização de instalação e condições do Android; políticas do fabricante ainda podem bloquear. Não depende do GeminiMan. Veja [o guia de atualização](ATUALIZACOES.md).

A versão 0.3.0 precisa ser instalada uma vez no relógio pelo método atual para adicionar o novo mecanismo de atualização. Instale por cima, sem desinstalar a versão anterior. O identificador Android e o armazenamento foram preservados para manter os registros.

## Branches

- `main`: versão estável e manifesto consultado pelos apps.
- `dev`: desenvolvimento e testes antes de integrar à main.

Repositório público: https://github.com/rafaelbazzolini/app-pulse-fit. As branches main e dev recebem o mesmo código inicial. A consulta de atualizações depende também da publicação dos instaladores na release correspondente.

## Compilar

JDK 17, Android SDK 35 e Build Tools 35.0.0. Gradle 8.9 / Android Gradle Plugin 8.7.3.

```bash
./gradlew :core:testDebugUnitTest :mobile:assembleDebug :wear:assembleDebug
```

Os testes debug sem chave pessoal usam a chave debug local e não substituem uma instalação assinada com a chave original. Para gerar atualizações compatíveis, configure a chave original fora do Git. Localmente, use `signing/local.properties` (ignorado):

```properties
storePassword=SEU_VALOR_PRIVADO
keyAlias=SEU_ALIAS
keyPassword=SEU_VALOR_PRIVADO
```

O arquivo da chave fica em `signing/rafael-fit.jks` por compatibilidade. É possível definir outro caminho com `PULSE_KEYSTORE_PATH`. As variáveis `PULSE_STORE_PASSWORD`, `PULSE_KEY_ALIAS` e `PULSE_KEY_PASSWORD` substituem o arquivo local. Nunca envie chaves ou senhas para o repositório.

## Publicar uma atualização do aplicativo

Configure os segredos criptografados do GitHub Actions:

- `PULSE_KEYSTORE_BASE64`: arquivo original da chave em Base64.
- `PULSE_STORE_PASSWORD`.
- `PULSE_KEY_ALIAS`.
- `PULSE_KEY_PASSWORD`.

A chave não está neste repositório. Ela foi preservada no ambiente privado de desenvolvimento e no primeiro backup privado do projeto.

1. Aumente `versionName` e `versionCode` nos dois módulos. Os códigos devem superar os anteriores de cada aparelho.
2. Teste em `dev` e integre o código na `main`.
3. Envie uma tag, por exemplo `v0.2.1`, correspondente à versão Gradle.
4. O workflow `Publish signed update` compila com a chave original, publica os APKs e a ficha na release e atualiza `updates/latest.json` na main.

O workflow é fornecido, mas sua execução depende de acesso ao repositório e da configuração dos segredos. Sem isso, não há publicação automática.

## Publicar somente fichas e orientações

Edite `content/catalog.json` na main. O workflow `Publish training data` atualiza o endereço e o hash do conteúdo no manifesto, mantendo os instaladores anteriores. Nos apps, consulte as atualizações e toque em **Atualizar fichas sem trocar o APK**.

O conteúdo original (schema 1) aceita quatro fichas, até seis exercícios por ficha e até três séries por exercício. Planos próprios (schema 2) têm limites independentes e não substituem a ficha original. Reutilize os identificadores estáveis e as dezesseis demonstrações já embutidas. Novas mídias, mudanças de interface e novas funcionalidades ainda exigem uma versão do aplicativo. A validação do app rejeita conteúdo incompatível.

## Dados e limites

Sem anúncios, assinatura, conta ou servidor de registros. O GitHub entrega arquivos públicos de versão e conteúdo; seus registros não são enviados para ele. Treinos ficam nos aparelhos e são sincronizados entre instalações com o mesmo identificador e assinatura. Exporte um backup JSON no celular antes de remover o app.

O descanso vibra apenas com o app aberto. Não há integração com Samsung Health, sensores ou instalação silenciosa garantida no Watch. É possível usar o registro de séries junto com o treino já ativo no Samsung Health.

Instalação real, encaixe da interface no relógio e entrega por Bluetooth/Wi-Fi precisam ser validados nos aparelhos. Testes de lógica, análise estática e compilação não substituem esse teste.

## Mídias

Animações: Open Exercises Dataset / Laurent Wu, CC BY 4.0. Referências de postura: Everkinetic / Greg Priday, CC BY-SA 4.0. Fontes, licenças e correspondência de variações estão em `media-credits.json`, `demo-index.json` e no app. O build baixa os GIFs do commit fixado e confere seus hashes antes de empacotar; eles funcionam offline no APK. Os exercícios cadastrados sem mídia continuam com instruções em texto. O ícone Pulse Fit foi criado para este projeto. Nenhum material do Hevy é usado.
