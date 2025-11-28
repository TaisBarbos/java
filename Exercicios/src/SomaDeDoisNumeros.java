import java.util.Scanner;

public class SomaDeDoisNumeros {
public static void main(String[] args) {
    Scanner scanner = new Scanner( (System.in));


    //solicita o primeiro numero
    System.out.println("Digite um numero inteiro:");
    int numero1 = scanner.nextInt();


    //solicita o segundo numero
    System.out.println("Digite um segundo numero;" );
    int numero2 = scanner.nextInt();


    //calcule o resultado
    int resultado = numero1 + numero2;


    //Exibir o resultado
    System.out.println("A soma dos dois numeros é: " + resultado);

    scanner.close();
    
}    

    
}
