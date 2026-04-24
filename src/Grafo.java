import java.util.*;

public class Grafo {
    private Map<String, List<String>> adjacencia;

    public Grafo() {
        adjacencia = new HashMap<>();
    }

    public void adicionarVertice(String vertice) {
        adjacencia.putIfAbsent(vertice, new ArrayList<>()); //Só cria a lista se o vértice ainda não existir
        // Como adjacencia é um HashMap, a chave vai ser o vértice e o valor será uma lista de adjacências (vértices conectados a ele)
    }

    public void adicionarAresta(String origem, String destino) {

        adjacencia.putIfAbsent(origem, new ArrayList<>()); //Só cria a lista se a origem ainda não existir
        adjacencia.putIfAbsent(destino, new ArrayList<>()); //Só cria a lista se o destino ainda não existir

        adjacencia.get(origem).add(destino); //Adiciona o destino à lista de adjacências da origem
    }

    public void mostrarGrafo() {
        for (String vertice : adjacencia.keySet()) {
            System.out.println(vertice + " -> " + adjacencia.get(vertice));
        }
    }

    public void bfs(String inicio) { //Busca em Largura
        Set<String> visitados = new HashSet<>(); //Conjunto para armazenar os vértices visitados, evitando ciclos e visitas repetidas
        Queue<String> fila = new LinkedList<>(); //Fila para controlar a ordem de visitação dos vértices, seguindo a lógica FIFO (First In, First Out)
// O método começa adicionando o vértice inicial à fila e ao conjunto de visitados. Em seguida, ele entra em um loop que continua enquanto a fila não estiver vazia. Dentro do loop, o vértice atual é removido da fila e impresso. Depois, o método itera sobre os vizinhos do vértice atual (obtidos a partir da lista de adjacências) e, para cada vizinho que ainda não foi visitado, ele é adicionado ao conjunto de visitados e à fila para ser processado posteriormente.
        fila.add(inicio); //Adiciona o vértice inicial à fila para começar a busca
        visitados.add(inicio); //Marca o vértice inicial como visitado para evitar que seja processado novamente

        while (!fila.isEmpty()) { //Enquanto houver vértices na fila para processar
            String atual = fila.poll(); //Remove o próximo vértice da fila para processar
            System.out.println(atual + " ");//Imprime o vértice atual

            for (String vizinho : adjacencia.get(atual)) { //Itera sobre os vizinhos do vértice atual
                if (!visitados.contains(vizinho)) { //Se o vizinho ainda não foi visitado, marca como visitado e adiciona à fila para processamento futuro
                    visitados.add(vizinho); //Marca o vizinho como visitado para evitar que seja processado novamente
                    fila.add(vizinho); //Adiciona o vizinho à fila para ser processado posteriormente
                }
            }
        }
    }

    public void dfs(String inicio) { //Busca em Profundidade
        Set<String> visitados = new HashSet<>(); //Conjunto para armazenar os vértices visitados, evitando ciclos e visitas repetidas
        dfsRecursivo(inicio, visitados); //Chama o método recursivo para iniciar a busca em profundidade a partir do vértice inicial, passando o conjunto de visitados para controlar quais vértices já foram processados
    }

    public void dfsRecursivo(String vertice, Set<String> visitados) { //Método recursivo para realizar a busca em profundidade, processando o vértice atual e depois chamando recursivamente para seus vizinhos
        visitados.add(vertice); //Marca o vértice atual como visitado para evitar que seja processado novamente
        System.out.println(vertice + " "); //Imprime o vértice atual

        for (String vizinho : adjacencia.get(vertice)) { //Itera sobre os vizinhos do vértice atual
            if (!visitados.contains(vizinho)) { //Se o vizinho ainda não foi visitado, chama recursivamente para processar o vizinho e seus vizinhos subsequentes
                dfsRecursivo(vizinho, visitados); //Chama o método recursivo para processar o vizinho, passando o conjunto de visitados para controlar quais vértices já foram processados
            }
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        grafo.adicionarVertice("A"); //Adiciona o vértice "A" ao grafo
        grafo.adicionarVertice("B");
        grafo.adicionarVertice("C");

        grafo.adicionarAresta("A", "B");
        grafo.adicionarAresta("A", "C");
        grafo.adicionarAresta("B", "C");

        grafo.mostrarGrafo();

        System.out.println("BFS: ");
        grafo.bfs("A");

        System.out.println();

        System.out.println("DFS: ");
        grafo.dfs("A");
    }
}
// A complexidade do código em geral é O(V + E), onde V é o número de vértices e E é o número de arestas no grafo. Isso ocorre porque tanto a busca em largura (BFS) quanto a busca em profundidade (DFS) visitam cada vértice e cada aresta uma vez. A operação de adicionar vértices e arestas tem complexidade O(1) devido ao uso de HashMap para armazenar as adjacências.
