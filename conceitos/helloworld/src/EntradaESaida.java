public class EntradaESaida {
    public static void main(String[] args){

        // entrada de dados: solicitando nome do usuário
        String nome = System.console().readLine("Digite seu nome: ");
        // string: tipo da variavel (texto)
        // nome: nome da variavel
        // System.console().readLine(): funçôes que permitem o usuário digitar informações no console

        System.out.println("olá " + nome + ". Seja Bem-Vindo!");
        // saida de dados para o usuário

    }
    
}
