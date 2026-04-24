import java.util.*;

class Aresta {

    String destino;
    int peso;

    public Aresta(String destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

public class GrafoDijkstra {
    
    private Map<String, List<Aresta>> adjacencia; // O grafo é representado como um mapa onde a chave é o vértice e o valor é uma lista de arestas (vizinhos e seus pesos)

    public GrafoDijkstra() {
        adjacencia = new HashMap<>(); // Inicializa o mapa de adjacências
    }

    public void adicionarVertice(String vertice) {
        adjacencia.putIfAbsent(vertice, new ArrayList<>()); // Adiciona o vértice ao mapa se ele ainda não existir, associando-o a uma lista vazia de arestas
    }

    public void adicionarAresta(String origem, String destino, int peso) {
        adjacencia.putIfAbsent(origem, new ArrayList<>());
        adjacencia.putIfAbsent(destino, new ArrayList<>());
        
        adjacencia.get(origem).add(new Aresta(destino, peso));
    }

    public void dijkstra(String inicio) { // Implementação do algoritmo de Dijkstra para encontrar o caminho mais curto a partir do vértice inicial

        Map<String, Integer> distancias = new HashMap<>(); // Mapa para armazenar as distâncias mínimas de cada vértice a partir do vértice inicial, inicialmente configuradas como infinito (Integer.MAX_VALUE) para indicar que ainda não foram calculadas

        for (String v : adjacencia.keySet()) {
            distancias.put(v, Integer.MAX_VALUE); // Inicializa as distâncias para todos os vértices como infinito
        }

        distancias.put(inicio, 0); // A distância do vértice inicial para ele mesmo é zero, pois não há caminho a percorrer

        PriorityQueue<String> fila = new PriorityQueue<>( // Cria uma fila de prioridade para processar os vértices com base nas distâncias atuais, garantindo que o vértice com a menor distância seja processado primeiro
            Comparator.comparingInt(distancias::get) // Cria uma fila de prioridade que ordena os vértices com base nas distâncias atuais, garantindo que o vértice com a menor distância seja processado primeiro
        );

        fila.add(inicio); // Adiciona o vértice inicial à fila de prioridade para começar o processamento

        while (!fila.isEmpty()) { // Enquanto houver vértices na fila de prioridade para processar
            String atual = fila.poll(); // Remove o vértice com a menor distância da fila de prioridade para processar

            for (Aresta aresta : adjacencia.get(atual)) { // Itera sobre as arestas (vizinhos) do vértice atual para atualizar as distâncias dos vizinhos

                int novaDistancia = distancias.get(atual) + aresta.peso; // Calcula a nova distância para o vizinho através do vértice atual, somando a distância atual do vértice atual com o peso da aresta que conecta o vértice atual ao vizinho

                if (novaDistancia < distancias.get(aresta.destino)) { // Se a nova distância calculada para o vizinho for menor do que a distância atualmente armazenada para esse vizinho, atualiza a distância no mapa de distâncias e adiciona o vizinho à fila de prioridade para ser processado posteriormente, garantindo que os caminhos mais curtos sejam explorados primeiro
                    distancias.put(aresta.destino, novaDistancia); // Atualiza a distância para o vizinho no mapa de distâncias, indicando que um caminho mais curto foi encontrado
                    fila.add(aresta.destino); // Adiciona o vizinho à fila de prioridade para ser processado posteriormente, garantindo que os caminhos mais curtos sejam explorados primeiro
                }
            }
        }

        System.out.println("\nMenores distâncias a partir de " + inicio + ":");
        for (String v : distancias.keySet()) {
            System.out.println(v + ": " + distancias.get(v)); // Imprime as menores distâncias de cada vértice a partir do vértice inicial, mostrando o resultado do algoritmo de Dijkstra
        }
    }

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        GrafoDijkstra grafo = new GrafoDijkstra();

        System.out.println("\nQuantos vértices deseja adicionar?");
        int numVertices = scan.nextInt();
        scan.nextLine(); // Limpa o buffer do scanner após ler um número

        for (int i = 0; i < numVertices; i++) {
            System.out.println("Digite o nome do vértice ");
            String v = scan.nextLine();
            grafo.adicionarVertice(v);
        } 

        System.out.println("\nQuantas arestas deseja adicionar?");
        int numArestas = scan.nextInt();
        scan.nextLine(); // Limpa o buffer do scanner após ler um número

        for (int i = 0; i < numArestas; i++) {
            System.out.println("\nOrigem:");
            String origem = scan.nextLine();

            System.out.println("\nDestino:");
            String destino = scan.nextLine();

            System.out.println("Peso:");
            int peso = scan.nextInt();
            scan.nextLine(); // Limpa o buffer do scanner após ler um número

            grafo.adicionarAresta(origem, destino, peso);
        }

        System.out.println("Digite o vértice inicial:");
        String inicio = scan.nextLine();

        grafo.dijkstra(inicio);

        scan.close();
    }
}
