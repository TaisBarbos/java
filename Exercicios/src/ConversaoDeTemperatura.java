import java.util.Scanner;

public class ConversaoDeTemperatura {
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
   
    System.out.print("Digite a temperatura em graus celsius: ");
    double celcius = scanner.nextDouble();

    double formula = (celcius * 1.8) + 32;


System.out.println(celcius + "° Em fahrenheit é:  %,2f°\n" + formula);

scanner.close();





}

    
}
