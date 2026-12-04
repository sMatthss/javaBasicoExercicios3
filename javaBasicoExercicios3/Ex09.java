//9. Crie `saudacao(String nome)` retornando uma String pronta para imprimir.

public class Ex09 {
    static String saudacao(String nome){
        return "Olá " + nome;
    }

    static void main(String[] args) {
        String resultadoSaudacao = saudacao("Laura");
        System.out.println(resultadoSaudacao);
    }
}
