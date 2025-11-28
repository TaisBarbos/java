public class Array02 {
    public static void main(String[] args) {
        //array bidimensional
        int[] [] matriz = {
            {1,2,3},//matriz 2x2
            {4,5,6},
            {7,8,9},
    } ;

    // Acessando os elementos da matriz
    System.out.println("Elemento da posição: [0] [0 ] ="+ matriz[0][0]);
    System.out.println("Elemento da posição: [0] [0 ] ="+ matriz[0][2]);

   // Lendo todos os elementos da matriz com for 
   System.out.println("Lendo todos os elementos da matriz com for");

   for(int l = 0; l < matriz.length;l++) { //Parecendo as linhas
    for( int c = 0; c < matriz.length; c++) {// Percorrendo as colunas
        System.out.println(" Elemento da posição: linha ["+ l+ "], coluna["+c+ "] = "+ matriz [l][c]);

    }


     
   }
   
   

}
}
