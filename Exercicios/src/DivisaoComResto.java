import java.util.Scanner;

public class DivisaoComResto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Solicita os dois números inteiros

        System.out.println("Digite um numero para dividir");
        int numero1 = scanner.nextInt();
        
        System.out.print("Digite um numero para dividi");
        int numero2 = scanner.nextInt();

        int resultado  = (numero1/numero2);
        System.out.println("o quociente é: " + resultado);

        int resto = numero1%numero2;

        System.out.println("o resutado é: " + resto);


        scanner.close();
    }
}
