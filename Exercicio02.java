// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Exercicio02 {
    public static void main(String[] args) {
int[]    numeros = {1, 2, 3, 4, 5};
System.out.println("A soma é: " + somarArray(numeros));
}

public static int somarArray(int[] arrayRecebido) {
    int total = 0;
for (int i = 0; i < arrayRecebido.length; i++) { 
total += arrayRecebido[i];
}
return total;
}
    }