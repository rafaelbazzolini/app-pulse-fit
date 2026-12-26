# Demonstrações — Pulse Fit 0.4.2

As 16 demonstrações principais foram substituídas por animações com posições intermediárias do movimento de ida e volta. Cada arquivo tem de 12 a 16 quadros e um ciclo de aproximadamente três segundos, em repetição. São GIFs originais da biblioteca Open Exercises Dataset, de Laurent Wu, licenciada sob CC BY 4.0. Não são montagens que alternam só a posição inicial e final, nem interpolações geradas entre as duas imagens antigas.

O player é nativo e silencioso, com pausa e reprodução em velocidade normal ou reduzida a 0,5×. Funciona também no Android 8/9, sem depender da decodificação estática de `Drawable`. O relógio continua abrindo a demonstração em **Como executar**; no celular ela aparece também no exercício. Ao sair da tela, a animação para. Os controles de reprodução não alteram o cronômetro de exercício, descanso ou registros.

## Correspondência com a ficha

A ficha original e o conteúdo publicado não foram modificados: nomes, séries, repetições, instruções e histórico são mantidos. Os identificadores dos arquivos também permanecem estáveis, permitindo que sessões antigas encontrem as novas animações.

Duas mídias representam variações diferentes da descrição original e são sinalizadas na interface:

- **Abdominal:** a animação mostra pés no chão; a ficha original descreve panturrilhas apoiadas em um banco.
- **Crucifixo na máquina:** a animação usa alças; a ficha descreve apoio nos antebraços.

Nesses dois casos, **Posição da sua ficha** mantém as ilustrações originais como referência explícita do apoio descrito. Elas não são apresentadas como animações de movimento completo. O texto que dizia que a demonstração do crucifixo usava antebraços deixa de ser exibido ao lado da nova animação, para evitar uma indicação contraditória; os dados originais da ficha continuam intactos.

As ilustrações são referências de movimento e não validam a execução individual nem prescrevem uma cadência. Instruções, respiração e amplitude confortável continuam sendo relevantes. Exercícios próprios sem uma mídia correspondente continuam com suas instruções textuais; o app não associa uma animação por semelhança de nome.

## Origem e reprodução do build

`core/src/main/assets/demo-index.json` registra o commit imutável da fonte, URL de cada arquivo, SHA-256, tamanho, dimensões, quadros, duração, autor, licença e eventuais diferenças de variação.

O Gradle executa `scripts/fetch_demo_media.py` antes de empacotar os assets. O script usa somente a biblioteca padrão do Python 3, baixa os 16 arquivos do commit fixado e verifica todos os metadados. O primeiro build precisa de acesso à fonte pública; os seguintes reutilizam arquivos conferidos. Um erro de integridade impede o build. Nenhum download de mídia ocorre ao usar o app: os APKs incluem os GIFs para uso offline.

Os arquivos gerados ficam em `core/build/generated/demoAssets`, fora do Git. As duas referências anteriores ficam em `core/src/main/assets/references`. A licença integral da fonte está em `core/src/main/assets/licenses/open-exercises-CC-BY-4.0.txt`; a atribuição individual e as referências anteriores estão em `media-credits.json` e em **Ajustes → Créditos**.

Fonte: https://github.com/laurentwu/open-exercises-dataset
Licença: https://creativecommons.org/licenses/by/4.0/

Os testes cobrem correspondência dos exercícios originais, integridade dos arquivos empacotados, rejeição de caminhos/mídias inválidos, preservação das referências específicas e o relógio de reprodução (pausa, retomada, repetição e meia velocidade). A qualidade visual foi revisada em quadros do ciclo. Reprodução e encaixe físicos no Galaxy Watch Ultra ainda precisam ser conferidos no aparelho.
