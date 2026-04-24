import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class ArrayListExemplo {

    public static void adicionarvalor(ArrayList<Integer> arraylist, Scanner scan) {
        System.out.println("Digite os valores a serem adicionados: ");
        for (int i = 0; i < 10; i++) {
           arraylist.add(scan.nextInt()); // Adiciona os valores digitados pelo usuário à lista
        }
        arraylist.sort(null); // Ordena a lista em ordem crescente
        System.out.println("-=-=-=-=-=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Valores adicionados: " + arraylist); 
    }

    public static void removerValor(ArrayList<Integer> arraylist, Scanner scan) {

        System.out.println("Digite um valor a ser removido: ");
        int valorRemover = scan.nextInt();

        if (arraylist.contains(valorRemover)) {
            arraylist.remove(Integer.valueOf(valorRemover)); // Remove o valor da lista, caso exista
            System.out.println("Valor removido: " + valorRemover);
            System.out.println(arraylist);
        } else {
            while (!arraylist.contains(valorRemover)) {//verifica se o valor existe na lista, caso contrário, solicita novamente
                System.out.println("Valor não encontrado, digite novamente: ");
                valorRemover = scan.nextInt();
            }
            arraylist.remove(Integer.valueOf(valorRemover)); // Remove o valor da lista, caso exista
            System.out.println("Valor removido: " + valorRemover);
            System.out.println(arraylist);
        }
    }

    public static void adicionaraleatoriamente(ArrayList<Integer> arraylistran, Random random) {

        for (int i = 0; i < 15; i++) {
            int num = random.nextInt(1, 26);
           if (!arraylistran.contains(num)) {
                 arraylistran.add(num); // Adiciona os valores aleatórios à lista, garantindo que não haja duplicatas
           } else {
                i--; // Se o número já estiver na lista, decrementa o contador para tentar novamente
           }
        }
        arraylistran.sort(null); // Ordena a lista em ordem crescente
        System.out.println("-=-=-=-=-=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Valores adicionados: " + arraylistran);
    }
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> arraylist = new ArrayList<>();
        ArrayList<Integer> arraylistran = new ArrayList<>();
        Random random = new Random();

        adicionarvalor(arraylist, scan);
        removerValor(arraylist, scan);
        adicionaraleatoriamente(arraylistran, random);
    }// Usar o ArrayList é melhor do que arrays simples, pois é mais dinâmico
}
