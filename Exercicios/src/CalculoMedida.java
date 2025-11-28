import java.util.Scanner;

public class CalculoMedida {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);


//Leitura das três notas
System.out.println("Digite a primeira nota:");
double nota1 = scanner.nextDouble();

System.out.print("Digite a segunda nota:");
double nota2 = scanner.nextDouble();

System.out.print("Digite terceira nota:");
double nota3 = scanner.nextDouble();


// Cauculo da média aritmética
double media = (nota1 + nota2 + nota3 ) / 3;


//Exibicão do resultado
System.out.printf("A media das três notas é: %.2f\n", media);


scanner.close();





    
}    
    
}
