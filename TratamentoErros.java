/**
 * TratamentoErros — como tratar erros em Java com try/catch.
 *
 * Demonstra três erros comuns e como o programa se recupera de cada um
 * sem travar: divisão por zero, conversão de texto inválido para número
 * e acesso a índice fora do array.
 */
public class TratamentoErros {

    static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("divisão por zero não é permitida");
        }
        return a / b;
    }

    static int converterParaInteiro(String texto) {
        return Integer.parseInt(texto.trim());
    }

    public static void main(String[] args) {
        System.out.println("=== Tratamento de Erros em Java ===");
        int recuperados = 0;

        // 1) Divisão por zero
        try {
            double resultado = dividir(10, 0);
            System.out.println("10 / 0 = " + resultado);
        } catch (ArithmeticException e) {
            recuperados++;
            System.out.println("Erro tratado (divisão): " + e.getMessage());
            System.out.println("  Recuperação: usando divisão segura 10 / 2 = " + dividir(10, 2));
        }

        // 2) Texto inválido ao converter para número
        String entrada = "abc";
        try {
            int numero = converterParaInteiro(entrada);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            recuperados++;
            System.out.println("Erro tratado (conversão): \"" + entrada + "\" não é um número");
            System.out.println("  Recuperação: usando valor padrão 0");
        }
        System.out.println("Conversão válida: \"42\" -> " + converterParaInteiro("42"));

        // 3) Índice fora do array
        String[] frutas = {"maçã", "banana", "laranja"};
        try {
            System.out.println("Fruta na posição 5: " + frutas[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            recuperados++;
            System.out.println("Erro tratado (índice): posição 5 não existe (tamanho " + frutas.length + ")");
            System.out.println("  Recuperação: última fruta válida = " + frutas[frutas.length - 1]);
        }

        System.out.println("Erros tratados e recuperados: " + recuperados + " de 3");
        boolean ok = recuperados == 3 && dividir(9, 3) == 3.0;
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
