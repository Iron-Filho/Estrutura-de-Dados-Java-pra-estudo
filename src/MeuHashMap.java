import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MeuHashMap {

    public static void adicionar(HashMap<String, Integer> meuhash, Scanner scan) {
        System.out.println("-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-");

        System.out.println("Quantos elementos você quer adicionar?");
        int n =  scan.nextInt();
        scan.nextLine();

        for (int i = 0; i < n; i++){
            System.out.println("Nome:");
            String nome = scan.nextLine().toLowerCase();

            System.out.println("Idade:");
            int idade = scan.nextInt();
            scan.nextLine();

            meuhash.put(nome.toLowerCase(), idade);
        }
    }

    public static void remover(HashMap<String, Integer> meuhash, Scanner scan) {
        System.out.println("-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-");

        System.out.println("Quem deseja retirar do HashMap?");
        String nomeretirar = scan.nextLine().toLowerCase();

        if (meuhash.containsKey(nomeretirar)) {
            meuhash.remove(nomeretirar);
            System.out.println("Nome retirado com sucesso");
        } else {
            System.out.println("Nome não encontrado");
        }
    }

    public static void exibirValores(HashMap<String, Integer> meuhash, Scanner scan) {
        System.out.println("-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-");

        System.out.println("Os valores contidos no HashMap são: ");

        for (Map.Entry<String, Integer> tamanho : meuhash.entrySet()) {
            System.out.println(tamanho.getKey() + " -> " + tamanho.getValue());
        }
    }

    public static void limparHasMap(HashMap<String, Integer> meuhash, Scanner scan) {

        System.out.println("-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-");
        meuhash.clear();
        
        System.out.println("HashMap limpo");
    }

    public static void buscar(HashMap<String, Integer> meuhash, Scanner scan) {

        System.out.println("-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-");
        System.out.println("Quem deseja procurar?");
        String procura = scan.nextLine().toLowerCase();

        if (meuhash.containsKey(procura)) {
            System.out.println("Valor encontrado: " + meuhash.get(procura));
        } else {
            System.out.println("Valor não encontrado");
        }
    }

    public static void main(String[] args) {

        HashMap<String, Integer> meuhash = new HashMap<>();
        Scanner scan = new Scanner(System.in);

        adicionar(meuhash, scan);  //Adiciona elementos ao HashMap, onde o nome é a chave, e a idade o valor;
        remover(meuhash, scan);  //Remove o elemento do HashMap
        exibirValores(meuhash, scan); //Mostra os elementos que compõem o hashmap, sua chave e seu valor;
        limparHasMap(meuhash, scan); // Apenas limpa o hashmap
        buscar(meuhash, scan); //Faz a busca dos elementos no hashmap, nesse ponto sempre vai dar false, pois o método vem depois que o hashmap está limpo.

        scan.close();
    }
}