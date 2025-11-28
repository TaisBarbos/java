public class Ternario {
    public static void main(String[] args) {
        int numero = 5;

        //Operador Ternário
        //Variavel = (teste lógico) ? resultado verdadeiro : resultado falso;
        String resultado = ( numero > 0 ) ? " É Positivo" : "Não é positivo";
        System.out.println(resultado);
    }
}
