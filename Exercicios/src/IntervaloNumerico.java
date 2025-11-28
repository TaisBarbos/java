import java.util.Scanner;

public class IntervaloNumerico {
    public static void main(String[] args) {
     Scanner scanner = new Scanner (System.in);

      System.out.println("Digite  o primeiro número:");
    int numero = scanner.nextInt();


    if (numero >=10 &&  numero <= 100) {
    System.out.println(" O numero está entre 10 e 100" );
        
    } else {
       System.out.println(" O numero não está entre 10 e 100" );
    }

    scanner.close();
}
}