//8. Crie `maiorDeDois(int a, int b)` retornando o maior.

public class Ex08 {
    static int maiorDeDois(int numero01, int numero02){
        return Math.max(numero01, numero02);
    }

    static void main(String[] args) {
        int resultado = maiorDeDois(20, 6);
        System.out.println("Maior número: " + resultado);
    }
}
