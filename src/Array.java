import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array {
    
    public static void adicionarvalor() { //Métodos static pertecem a classe, sem o static ele pertece aos objetos

        Scanner scan = new Scanner(System.in);
        int[] array = new int[5];
        int[] aleatorio = new int[10];
        Random random = new Random();

        System.out.println("Digite os valores a serem adicionados: ");
        for (int i = 0; i < array.length; i++) {
            array[i] = scan.nextInt(); //Aqui eu defino os valores do array manualmente
        }
        Arrays.sort(array); //Ordena o array em ordem crescente
        System.out.println("-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Valores adicionados: " + Arrays.toString(array) //Exibe o array em formato de string, o que deixa mais organizado    
        );
        System.out.println("Gerar números aleatórios: ");
        System.out.println("-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        for (int i = 0; i < aleatorio.length; i++) {
            aleatorio[i] = random.nextInt(100); //Gerar números aleatórios entre 0 e 99
        }
        Arrays.sort(aleatorio);
        System.out.println("Números aleatórios gerados: " + Arrays.toString(aleatorio));
        System.out.println("-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        scan.close();
    }
    public static void main(String[] args) {
        adicionarvalor();
        System.out.println("-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        
    }
}
