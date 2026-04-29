// Nome: Victor Guimarães Rodrigues
// RA: 1261946761


public class Exercicio03 {
public static void main(String[] args){
        int[] numeros = {4, 7, 2, 9, 1};
        int resultado = encontrarMaior(numeros);
        System.out.println("Maior valor: " + resultado);
}
    public static int encontrarMaior(int[] array) {
    int maior = array[0];
    
    for (int i = 0; i < array.length; i++) {
        if (array[i] > maior) {
            maior = array[i];
        }
    }
        return maior;
    }
}
    