# BlackBattleship – Testes de caixa-preta (Engenharia de Software, Ficha 5)

> 🎥 Vídeo de demonstração: <link do YouTube — acrescentar no fim da Parte 2>

## Membros do grupo

| Nº de aluno | Nome |
|---|---|
| 129819 | João Almeida |
| 129824 | Rodrigo Cristóvão |
| 129831 | Tomás Rei |
| 129839 | Afonso Ribeiro |


Aplicação testada: [Battleship Online (papergames.io)](https://papergames.io/en/battleship)

## Product Backlog

| ID | User Story | Critérios de aceitação |
|---|---|---|
| US1 | Como **visitante**, quero ver as **regras do jogo** na página principal, para saber como se joga antes de começar. | A página mostra as regras: grelha 10x10, cinco navios (5, 4, 3, 3 e 2 casas), tiros à vez, e quem acerta num navio volta a disparar. |
| US2 | Como **jogador**, quero **escolher um nickname**, para ser identificado pelos outros jogadores. | É possível definir um nickname; o nickname escolhido aparece associado ao jogador. |
| US3 | Como **jogador**, quero **jogar contra o robot**, para treinar sem precisar de outra pessoa. | O botão "Play vs robot" inicia uma partida contra o computador. |
| US4 | Como **jogador**, quero **jogar com um amigo** através de um **link de convite**, para jogar com quem eu escolher. | O botão "Play with a friend" gera um link partilhável; o amigo entra com um clique, sem conta. |
| US5 | Como **jogador**, quero **jogar online com um jogador aleatório**, para encontrar adversários rapidamente. | O botão "Play online" (with a random player) coloca o jogador à espera de um adversário. |
| US6 | Como **jogador**, quero que a minha **frota seja colocada automaticamente** no início da partida, para começar a disparar de imediato. | No início da partida, os cinco navios aparecem já colocados na grelha do jogador. |
| US7 | Como **jogador**, quero **disparar sobre a grelha do adversário** e ver o resultado, para tentar afundar a sua frota. | Clicar numa casa dispara; a casa fica marcada como água (miss) ou acerto (fogo). Quem acerta dispara de novo. |
| US8 | Como **jogador**, quero **usar armas especiais** e **apanhar presentes** no tabuleiro, para tornar o jogo mais estratégico. | O jogador começa com 2 big missiles; ao acertar num presente ganha outra arma (missile rain, nuclear missile) que pode usar contra o adversário. |
| US9 | Como **jogador**, quero ver o **resultado no fim da partida**, para saber quem ganhou. | Quando uma frota é totalmente afundada, o jogo indica o vencedor. |
| US10 | Como **organizador**, quero **criar um torneio**, para organizar um campeonato entre vários jogadores. | O botão "Create tournament" permite configurar e criar um torneio. |
| US11 | Como **visitante**, quero ver a **classificação diária** (daily leaderboard), para comparar o meu desempenho com o dos outros. | A página principal mostra o leaderboard diário com contagem decrescente e a lista de jogadores com pontuação. |
| US12 | Como **visitante**, quero **navegar para outros jogos** da plataforma, para experimentar outros jogos. | A lista de jogos (ex.: Tic Tac Toe, Connect 4, Gomoku) está acessível e cada link abre o respetivo jogo. |
| US13 | Como **visitante**, quero aceder à **loja (Shop)**, para ver os itens disponíveis. | A secção Shop mostra itens à venda com os respetivos preços. |
| US14 | Como **visitante**, quero consultar as **estratégias e as FAQ**, para melhorar o meu jogo. | A página inclui secções de estratégia e de perguntas frequentes. |
| US15 | Como **jogador**, quero poder **abandonar uma partida** (Abort game / Resign), com pedido de confirmação, para não sair por engano. | Ao clicar em "Abort game" aparece a pergunta "Are you sure you want to continue?"; "Cancel" mantém a partida e confirmar volta à página principal. |
| US16 | Como **jogador**, quero ver o **tempo que me resta e o do adversário**, para gerir o tempo das minhas jogadas. | Cada jogador começa com um relógio de 03:00; na vez de um jogador só o seu relógio desce. |