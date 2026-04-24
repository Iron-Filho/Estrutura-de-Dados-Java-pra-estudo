import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Fila {

    public static void Adicionar(Queue<String> Fila, Scanner scan) {
        
        for (int i = 0; i < 5; i++) { //Complexidade O(n)
            Fila.add(scan.nextLine());
        }
        if (!Fila.isEmpty() && !Fila.contains("")) {
            System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
            System.out.println("O tamanho da fila é: " + Fila.size());
            System.out.println("Seus dados são: ");
            for (String nomes : Fila) { //Complexidade O(n)
                System.out.println(nomes);
            }
            System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        } 
    }
       
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Queue<String> Fila = new LinkedList<>();

        Adicionar(Fila, scan);

        if (!Fila.isEmpty() && !Fila.contains("")) {
            System.out.println("Quem tá na frente: " + Fila.peek());
            Fila.poll();
        
            while (!Fila.isEmpty()) { //Complexidade O(n)
                System.out.println("E depois: " + Fila.poll());
            }
        } else {
            System.out.println("Fila vazia, preencha a fila:");
            Adicionar(Fila, scan);
        }
    }     
}   
//Fila, estrutura de dados tipo FIFO(First In, First Out)
//Primeiro elemento a entrar, primeiro elemento a sair
//Principais métodos:
//.add() = adiciona elemntos a fila
//.poll() = remove elementos da fila
//.peek() = acessa o primeiro elemento da fila sem removê-lo