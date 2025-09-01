import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner (System.in);
        System.out.println("Insira a quantidade de produtos que você deseja cadastrar");
        int n = s.nextInt();
        Produto produtos []= new Produto[n];

        for (int i=0; i<produtos.length; i++){
            System.out.println("Insira o código do produto");
            String codigo = s.next();
            System.out.println("Digite o peso do produto:");
            float peso = s.nextFloat();
            System.out.println("Digite o valor do produto:");
            float valor = s.nextFloat();
            Produto p = new Produto(codigo,peso,valor);
            produtos[i] = p;
        }
        int cont =0;
        for (Produto p: produtos){
            if (p.peso > 10 && p.valor < 50) {
                cont++;
            }

        }
        System.out.println("A quantidade de produtos com peso maior que 10 e valor menor que 50 é "+cont);


        int indiceMaior = 0;

        for (int i=1; i<produtos.length;i++){
            if (produtos[i].valor>produtos[indiceMaior].valor){
                indiceMaior=i;

            }
        }
        System.out.println("Informações do produto de maior valor:");
        produtos[indiceMaior].mostrar();

        int indiceMenor = 0;

        for (int i=1; i<produtos.length;i++){
            if (produtos[i].peso>produtos[indiceMenor].peso){
                indiceMenor=i;

            }
        }
        System.out.println("Informações do produto mais leve:");
        produtos[indiceMenor].mostrar();


        float soma=0;
        for (int i=0; i<produtos.length; i++){
            soma+=produtos[i].peso;
        }

        System.out.println("A média dos pesos é:" + soma/n);
        int somaMaior = 0;
        int contadorValor=0;
        for (int i=0; i<produtos.length; i++){
            if (produtos[i].peso>10){
                somaMaior+=produtos[i].valor;
                contadorValor++;
            }
        }
        System.out.println("Média dos valores em que o peso é maior que 10"+ somaMaior/contadorValor);
    }


}
