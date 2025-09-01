public class Produto {
    String codigo;
     float peso;
     float valor;

    public Produto(String codigo, float peso, float valor){
        this.codigo = codigo;
        this.peso = peso;
        this.valor = valor;
    }

    public void mostrar(){
        System.out.printf("Codigo: "+ codigo + "%n");
        System.out.printf("Peso: "+ peso + "%n");
        System.out.printf("valor: "+ valor + "%n");
    }
}
