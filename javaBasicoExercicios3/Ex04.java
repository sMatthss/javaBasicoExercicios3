//4. Crie `ehPositivo(int numero)` retornando boolean.

public class Ex04 {
    static boolean ehPositivo(int numero){
        boolean resultado;
        if(numero > 0){
            resultado = true;
        }
        else {
            resultado = false;
        }
        return resultado;
    }

    static void main(String[] args) {
        boolean retornoMetodo = ehPositivo(-9);
        System.out.println(retornoMetodo);
    }
}
