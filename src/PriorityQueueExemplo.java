import java.util.*;

public class PriorityQueueExemplo {
    
    public void adicionarValor(PriorityQueue<Integer> fila, Scanner scan) {
        System.out.println("Quantos valores deseja adicionar?");
        int numValores = scan.nextInt();

        for (int i = 0; i < numValores; i++) {
            System.out.println("Digite um valor inteiro:");
            int valor = scan.nextInt();
            fila.add(valor);
            scan.nextLine(); // Limpa o buffer do scanner após ler um número
        }
    }

    public void mostrarValores(PriorityQueue<Integer> fila) {

        PriorityQueue<Integer> filaCopia = new PriorityQueue<>(fila);

        System.out.println("Valores na fila de prioridade (ordem natural):");
        while (!filaCopia.isEmpty()) {
            System.out.println(filaCopia.poll());
        }
    }

    public void valoresOrdenados(PriorityQueue<Integer> fila) {
        
        List<Integer> valoresOrdenados = new ArrayList<>(fila);
        Collections.sort(valoresOrdenados);
        System.out.println("Valores ordenados:");
        for (Integer valor : valoresOrdenados) {
            System.out.println(valor);
        }
    }

    public void adicionarValoresInversos(PriorityQueue<Integer> filaInversa, Scanner scan) { //Implementação da max heap usando Collections.reverseOrder()
        System.out.println("Quantos valores deseja adicionar?");
        int numValores = scan.nextInt();
        for (int i = 0; i < numValores; i++) {
            System.out.println("Digite um valor inteiro:");
            int valorMaxHeap = scan.nextInt();
            filaInversa.add(valorMaxHeap);
            scan.nextLine(); // Limpa o buffer do scanner após ler um número
        } 

        for (Integer valor : filaInversa) {
            System.out.println(valor);
        }
    }

    public static void main(String[] args) {
        
        PriorityQueue<Integer> filaInversa = new PriorityQueue<>(Collections.reverseOrder()); // Max heap
        PriorityQueue<Integer> fila = new PriorityQueue<>(); // Min heap (ordem natural)
        Scanner scan = new Scanner(System.in);
        PriorityQueueExemplo exemplo = new PriorityQueueExemplo();

        exemplo.adicionarValor(fila, scan);
        exemplo.mostrarValores(fila);
        exemplo.valoresOrdenados(fila);
        exemplo.adicionarValoresInversos(filaInversa, scan);

        scan.close();
    }
}
