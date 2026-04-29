// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Exercicio04 {
    public static void main(String[] args) throws Exception {
   int[] numeros = {1, 2, 3, 4, 5, 6};
   int resultado = contarPares(numeros);
   System.out.println("Quantidade de pares: " + resultado);
    }
   public static int contarPares(int[]array) {
    int contador = 0;
    for (int i = 0; i < array.length; i++) {
        if (array[i] % 2 == 0) {
            contador++;
        }
   
    }
return contador;
   }
}
