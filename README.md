Relatório do Trabalho Prático 
Vitor Dosso da Silva 
Tema: Gerenciador do Grêmio 
Estrutura de dados: Lista 
Ordenação: Merge Sort 
Introdução 
Este trabalho implementa em Java uma aplicação que simula um 
sistema de gerenciamento de tarefas, usando uma estrutura de dados e um 
algoritmo de ordenação. Como cada grupo deve ter um tema diferente, as 
tarefas deste projeto são os jogos do Grêmio: o usuário cadastra, edita, 
remove, lista e ordena a agenda de partidas. O sistema também gerencia o 
elenco do time. 
Código fonte 
Main: Menu principal e fluxo do programa. 
Jogo: Modelo da partida (ID, rival, data, prioridade, campeonato, preço, 
estádio, mando, placar). 
Prioridade: Enum com os níveis Alta, Média e Baixa 
AgendaJogos: Guarda a lista de jogos e implementa inserção, remoção, 
buscas, filtros e resultados. 
MergeSort: Algoritmo de ordenação (genérico, recebe um Comparator). 
Jogador e Elenco: Modelo do jogador e lista do elenco. 
Entrada: Leitura e validação dos dados digitados. 
Armazenamento: Salvar e carregar os dados em arquivos CSV. 
Cadastro de tarefas (jogos) 
ID ou código: id (gerado automaticamente pela agenda). 
Nome da tarefa: rival (adversário da partida). 
Data de entrega (dd/mm/aaaa): dataJogo, validada em modo estrito (datas 
inexistentes como 31/02 são recusadas). 
Prioridade (alta, média, baixa): prioridade (enum Prioridade). 
Estrutura de dados escolhida: Lista 
Os jogos são armazenados em uma lista ( List<Jogo> jogos = new ArrayList 
<>() ). 
Justificativa: 
● A agenda é uma coleção que cresce e diminui, em que é preciso 
inserir, remover qualquer jogo (por ID), percorrer todos e reordenar por 
critérios diferentes. A lista atende a tudo isso de forma simples. 
● Inserir no final da lista é rápido, e percorrer a lista para exibir os jogos é 
direto. 
● Ela permite reordenar os mesmos dados por data, prioridade, rival ou 
preço sempre que o usuário quiser, como o próprio enunciado destaca: 
com uma lista, é possível manter todas as tarefas e ordená-las 
facilmente quando necessário. 
● Mantém os dados em memória de forma contínua, com acesso por 
posição. 
Algoritmo de ordenação escolhido: Merge Sort 
Como funciona: o Merge Sort usa a estratégia de dividir para conquistar. Ele 
(1) divide a lista ao meio, (2) ordena cada metade recursivamente e (3) 
intercala (merge) as duas metades já ordenadas, sempre pegando o menor 
elemento entre as duas frentes. 
Funcionalidades 
Inserir nova tarefa: 1 - Adicionar próximo jogo 
Remover tarefa concluída: 3 - Remover jogo 
Listar todas as tarefas: 4 - Listar todos os jogos 
Exibir as tarefas ordenadas pelo critério escolhido: 5 - Ordenar agenda 
(Merge Sort) 
Funcionalidades extras que resolvi adicionar para ficar mais completo: 
editar jogo (2), buscar por rival, campeonato, período ou data com busca 
binária (6), próximo jogo com contagem regressiva (7), custo dos ingressos 
(8), registrar placar (9), histórico de resultados (10), gerenciamento do elenco 
(11) e salvamento automático em CSV ao sair. 
Prints de Execução 
Menu inicial e listagem dos jogos: 
Ordenação por data (crescente): 
Ordenação por prioridade (a ordem por data se mantém entre jogos de 
mesma prioridade, por causa da estabilidade): 
 
Ordenação por rival (ordem alfabética): 
 
 
 
 
 
Inserção de um novo jogo (com validação de data inválida): 
Remoção de um jogo: 
Próximo jogo, histórico de resultados e busca binária por data: 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
