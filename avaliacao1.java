import java.util.Scanner;

class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Recebendo as 8 notas do aluno
        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calculando médias semestrais
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[i * 2] + mediasBimestrais[i * 2 + 1]) / 2;
        }

        // Calculando média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibindo os resultados
        System.out.println("\nPráticas");
        System.out.println("1º Bimestre: " + mediasBimestrais[0]);
        System.out.println("2º Bimestre: " + mediasBimestrais[1]);
        System.out.println("1º Semestre: " + mediasSemestrais[0]);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + mediasBimestrais[2]);
        System.out.println("4º Bimestre: " + mediasBimestrais[3]);
        System.out.println("2º Semestre: " + mediasSemestrais[1]);
        System.out.println("-----------------------");
        System.out.println("Média Final: " + mediaFinal);

        scanner.close();
    }
}
