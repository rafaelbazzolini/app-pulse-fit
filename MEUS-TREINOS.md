# Planos próprios — Pulse Fit 0.4.0

## Criar e usar

Na tela inicial, abra **Meus treinos → Novo plano**. Escolha uma ficha vazia ou um modelo de hipertrofia, força, resistência, funcional, cardio ou mobilidade. Modelos são pontos de partida editáveis; não são uma prescrição individual.

Defina nome, modalidade e frequência de 1 a 7 dias por semana. Cada plano pode ter de 1 a 12 fichas, com até 30 exercícios por ficha e de 1 a 20 séries por exercício. A frequência é uma preferência; o app não impede treinos em outros dias nem envia lembretes de agenda.

No editor de uma ficha, adicione exercícios pela busca de nome/grupo ou crie um exercício com suas próprias instruções. Há mais de 50 exercícios na biblioteca. Os 16 exercícios do plano original têm animações com posições intermediárias, pausa e meia velocidade; duas variações de máquina/apoio são sinalizadas e preservam a referência da ficha. Exercícios novos sem mídia mostram as instruções textuais e informam que não há demonstração.

Para cada exercício, configure séries, carga inicial, meta por repetições (12 ou 8–12), tempo em segundos ou distância em metros, descanso de 0 a 1800 segundos, observações e bloco/circuito. Itens e fichas podem ser reordenados ou removidos. Nome e descrição das fichas ficam em **Opções da ficha**.

**Salvar plano não o ativa.** Volte à lista, abra o plano e selecione **Usar este plano**. Para trocar de plano, conclua ou descarte o treino em andamento primeiro. A tela inicial exibe apenas o treino atual/próximo e os acessos à biblioteca, histórico e ajustes.

## Plano original e histórico

O **Plano original** não tem ações de editar, remover ou arquivar. Para adaptar essa ficha, use **Duplicar**; a cópia é independente. Na atualização, o plano original continua selecionado por padrão e mantém as configurações de frequência e readaptação existentes.

Cada plano mantém sua própria sequência. Treinar em outro plano não avança o original. Cargas anteriores são buscadas dentro do mesmo plano, evitando misturar progressões.

Um treino iniciado guarda uma versão imutável de sua ficha. Alterações salvas depois valem para novas sessões e não mudam exercícios, ordem, séries ou demonstrações de sessões anteriores/em andamento. Os registros antigos continuam sendo lidos no formato original.

## Durante o treino

Registre carga, repetições, tempo ou distância, com esforço RPE opcional (0 significa não informado) e observações. Séries podem ser editadas ou desmarcadas. O histórico exibe também os novos tipos de registro.

Nos exercícios por tempo ou distância, o cronômetro pode ser iniciado, pausado e zerado. Usa o relógio do sistema para manter o tempo ao sair da tela; não é um serviço de alarme em segundo plano nem usa GPS ou sensores. O tempo medido preenche o registro da série e o cronômetro é zerado ao salvá-la.

Exercícios com o mesmo nome de bloco formam um circuito: após registrar uma série, o app passa ao próximo exercício pendente da rodada e volta para a rodada seguinte. Sem bloco, a navegação permanece manual. O descanso continua disponível.

## Organização e transferência

Planos próprios podem ser duplicados e arquivados/restaurados. A importação/exportação como JSON é feita no celular; as fichas salvas sincronizam com o relógio. O plano ativo ou de uma sessão aberta não pode ser arquivado. Arquivar mantém o histórico.

Rascunhos são salvos localmente durante a edição e podem ser retomados. Não são sincronizados antes de salvar o plano. Importar uma ficha cria um novo identificador e não substitui uma existente. Backups completos incluem planos, versões e registros novos, além dos antigos.

Planos salvos, seleção, cronômetros e séries são sincronizados pelo Wearable Data Layer. **Atualize celular e relógio para 0.4.0 antes de usar planos próprios nos dois.** Versões anteriores não conhecem esses formatos. O editor funciona nos dois aparelhos; a montagem é mais confortável no celular. Não há conta, compartilhamento público automático ou servidor de registros.

## Formato e validação

A ficha original usa schema 1 e seu asset permanece com o mesmo SHA-256. Planos próprios usam schema 2, com `programId`, `programName`, `category`, `days`, definições de exercícios e fichas. O limite por ficha de plano é 60 KB de JSON UTF-8. Somente mídias já incluídas no app são aceitas; URLs e caminhos externos são rejeitados.

Versões são armazenadas como eventos `catalog` identificados por SHA-256. Referências `program` selecionam uma versão por plano; `activeProgram` é separado da seleção de conteúdo original. Sessões guardam `plan` e `scope`. Novos registros `result` coexistem com os eventos `set` antigos; ambas as representações usam a mesma resolução determinística de conflitos.

Testes cobrem preservação do catálogo original, isolamento de sequências, versões fixadas nas sessões, sincronização fora de ordem, formatos de registro, limites, modelos de treino, circuitos e cronômetro. O encaixe das telas e a sincronização física ainda devem ser conferidos nos aparelhos.
