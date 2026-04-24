import java.util.Scanner;
import java.util.Stack;


public class Pilha {
    
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);

        Stack<Integer> pilha = new Stack<>();

        System.out.println("Digite os valores a serem adicionados na pilha: ");

        for (int i = 0; i < 5; i++) {
            pilha.push(scan.nextInt());
        }

        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

        System.out.println("Os valores na pilha são: ");
        for (int valor : pilha) {  //Em geral for isolado é complexidade O(n), pois percorre n valores
            System.out.println(valor);
        }
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

        int topo = pilha.peek();
        System.out.println("O número que está no topo é: " + topo);
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

        while (!pilha.empty()) {  //Aqui a complexidade é O(n), pois percorre com base no tamanho da pilha
            System.out.println(pilha.pop());
        } 
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        if (pilha.empty()) {
            System.out.println("Pilha Vazia");
        } else {
            System.out.println("Ainda tem valores");
        }
        scan.close();
}
}
//Pilha, estrutura de dados do tipo LIFO(Last In, First Out)
//Primeiro elemento a entrar é o último a sair
//Principais métodos:
//.push() = adiciona elementos ao topo da pilha
//.pop() = remove elementos do topo da pilha
//.peek() = acessa o elemento do topo sem removê-lo
