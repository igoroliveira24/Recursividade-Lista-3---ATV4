import java.util.Scanner;

public class Main {

    // Função recursiva para converter número inteiro em binário
    public static String converterBinario(int n) {
        /*
         * Condição de parada:
         * Quando n < 2, significa que o número é 0 ou 1,
         * então retornamos diretamente como String.
         */
        if (n < 2) {
            return String.valueOf(n);
        }

        /*
         * Passo recursivo:
         * O binário de n é igual ao binário de (n / 2) concatenado
         * com o último dígito (n % 2).
         * Assim, escrevemos o termo n em função do termo anterior.
         */
        return converterBinario(n / 2) + String.valueOf(n % 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do número
        System.out.print("Digite um número inteiro positivo (até 2000): ");
        int numero = scanner.nextInt();

        // Validação da entrada
        if (numero < 0 || numero > 2000) {
            System.out.println("Entrada inválida! O número deve estar entre 0 e 2000.");
        } else {
            String binario = converterBinario(numero);
            System.out.println("O número " + numero + " em binário é: " + binario);
        }

        scanner.close();
    }
}
