public class EstruturaCondicional {
    public static void main(String[] args) {
        int numero =10;


        // Estrutura simples
        if (numero > 0) {

            System.out.println("Onúmero é positivo!");
        }

            // Estrutura composta
            if (numero > 0) {
                System.out.println("O número é positivo!");
             
               }   else{

                System.out.println("O número é negativo!");

                //Estrutura encadeada
                if (numero > 0) {
                    System.out.println("O número é positivo!");

                    
                }else if (numero > 0) {
                    System.out.println("O número é negativo!");
                    
                }else{
                    System.out.println("O número é nulo");
                }
               }
                
                
            
            
        
    }
    
}
