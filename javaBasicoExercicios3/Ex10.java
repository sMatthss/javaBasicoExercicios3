//10. Crie `parOuImpar(int numero)` retornando 'PAR' ou 'IMPAR'.

public class Ex10 {
    static String parOuImpar(int numero){
        if(numero % 2 == 0){
            return "Par";
        } else{
            return "Ímpar";
        }
    }

    static void main(String[] args) {
        String resultadoMetodo = parOuImpar(50);
        System.out.println(resultadoMetodo);
    }
}
