import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Armazenamento dos dados
        String[] nomesFrutas = new String[3];
        int[] quantidades = new int[3];
        int frutasComEstoqueBaixo = 0;

        // Entrada de dados
        for (int i = 0; i < 3; i++) {
            System.out.println("Digite o nome da " + (i + 1) + "ª fruta:");
            nomesFrutas[i] = scanner.nextLine();
            System.out.println("Digite a quantidade de " + nomesFrutas[i] + ":");
            quantidades[i] = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer do scanner
        }

        // Verificação e contagem de estoque baixo
        System.out.println("\n--- Frutas com Estoque Baixo ---");
        for (int i = 0; i < 3; i++) {
            if (quantidades[i] < 10) {
                System.out.println("- " + nomesFrutas[i] + " (Quantidade: " + quantidades[i] + ")");
                frutasComEstoqueBaixo++;
            }
        }

        // Chamada da função para calcular o total de frutas com estoque baixo
        int totalFrutasBaixas = calcularTotalFrutasBaixas(quantidades);

        // Saída de dados
        System.out.println("\n---------------------------------");
        System.out.println("Total de frutas com estoque baixo: " + totalFrutasBaixas);

        scanner.close();
    }

    /**
     * Calcula a quantidade de frutas com estoque menor que 10.
     * @param quantidades Array com as quantidades de cada fruta.
     * @return O número total de frutas com estoque baixo.
     */
    public static int calcularTotalFrutasBaixas(int[] quantidades) {
        int contador = 0;
        for (int quantidade : quantidades) {
            if (quantidade < 10) {
                contador++;
            }
        }
        return contador;
    }
}