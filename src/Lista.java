
public class Lista { //Classe principal
    
    class No { //Classe interna que representa um nó da lista
        int valor; //Valor armazenado no nó
        No proximo; //Referencia pra o proximo nó da lista

        No(int valor) { //Construtor do No
            this.valor = valor; //Valordono
            this.proximo = null; //Inicialmente não aponta pra ninguém
        }
    }
    private No inicio; //Referencia pra o incio da lista, referencia do tipo nó

    public void adicionar(int valor) { //Método que tem uma referencia "novo" que aponta pra o objeto No
        No novo = new No(valor);        //Com o valor passado por parâmetro

        if (inicio == null) { //Se a referencia inicio estiver nula, inicio ai receber o valor da referencia novo
            inicio = novo;
        } else {
            No atual = inicio; //Se não for nulo, se cria uma referencia atual do tipo No qur recebe o valor de inicio
            while (atual.proximo != null) { //Enquanto atual.proximo nao for nulo, 
                atual = atual.proximo;      //atual vai receber atual.proximo
            }
            atual.proximo = novo; //Depois que terminar o loop, o atual.proximo vai ser o novo "novo"
        }
    }

    public void remover(int valor) { //Método pra remover da lista
        if (inicio == null) return;  //Se a lista estiver vazia, não há nada pra remover

        if (inicio.valor ==  valor) {  //Se o valor do inicio for igual ao valor passado por parâmetro
            inicio = inicio.proximo;   //O inicio vai receber o próximo valor
            return;
        }
        No atual = inicio;
        while (atual.proximo != null && atual.proximo.valor != valor) { //Enquanto atual.proximo não for nulo e seu valor não for o mesmo valor passado por parâmetro
            atual = atual.proximo;   //atual vai ser o proximo valor que ele está apontando na lista
        }
        if (atual.proximo != null) { //Se atual.proximo não for nulo
            atual.proximo = atual.proximo.proximo; //atual.proximo vai ser o proximo elemetno que ele aponta
        }
    }

    public void exibir() {
        No atual = inicio; //No atual vai ser o primeiro, que está no inicio
        while (atual != null) { //Enquanto atual não for nulo
            System.out.println(atual.valor + " -> "); //Exibe o valor do no atual
            atual = atual.proximo; //E se pro proximo no, exibindo
        }
        System.out.println("null"); //Último elemento na lista sempre vai ser null
    } 


        public static void main(String[] args) {
        
            Lista lista = new Lista();

            lista.adicionar(10);
            lista.adicionar(20);
            lista.adicionar(30);

            lista.exibir();

            lista.remover(20);

            lista.exibir();
            System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }
} //é confuso, mas dá pra entender