import java.util.Scanner;

public class ArvoreBinariaExemplo {
    
    public static class No {
        int valor;
        No esquerda;
        No direita;

        public No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

    public static class ArvoreBinaria {

        No raiz; // Raiz da árvore

        public void inserir(int valor) {
            raiz = inserirRec(raiz, valor); // Chama o método recursivo para inserir o valor na árvore
        }

        private No inserirRec(No atual, int valor) {
            if (atual == null) {
                return new No(valor); // Se o nó atual for nulo, cria um novo nó com o valor e retorna
            }
            if (valor < atual.valor) {
                atual.esquerda = inserirRec(atual.esquerda, valor); // Se o valor for menor que o valor do nó atual, insere na subárvore esquerda
            } else if (valor > atual.valor) {
                atual.direita = inserirRec(atual.direita, valor); // Se o valor for maior que o valor do nó atual, insere na subárvore direita
            }
            return atual;
        }
        public void emOrdem() { // Método para percorrer a árvore em ordem (esquerda, raiz, direita)
            emOrdemRec(raiz);
        }
        private void emOrdemRec(No no) { // Método recursivo para percorrer a árvore em ordem
            if (no != null) { // Verifica se o nó atual não é nulo
                emOrdemRec(no.esquerda); // Percorre a subárvore esquerda
                System.out.println(no.valor + " ");
                emOrdemRec(no.direita); // Percorre a subárvore direita
            }
        }

        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            ArvoreBinaria arvore = new ArvoreBinaria();

            System.out.println("Quantos valores deseja inserir na árvore?");
            int quantidade = scan.nextInt();

            for (int i = 0; i < quantidade; i++) {
                System.out.println("Digite um valor:");
                int valor = scan.nextInt();
                arvore.inserir(valor); // Insere o valor digitado pelo usuário na árvore
            }
            System.out.println("\nValores em ordem: ");
            arvore.emOrdem(); // Exibe os valores da árvore em ordem crescente
        }
    }
}
