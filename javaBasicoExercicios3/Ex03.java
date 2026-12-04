//3. Crie `dobro(int numero)` e devolva o dobro.

public class Ex03 {
    static void dobro(int numero){
        int dobroNumero = numero *2;
        System.out.println("O dobro de " + numero + " é igual à " + dobroNumero);
    }

    static void main(String[] args) {
        dobro(10);
    }
}
