import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CadastroPessoas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        String continuar;

        do {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o sexo (M/F): ");
            String sexo = scanner.nextLine().toUpperCase();

            if (sexo.equals("M")) {
                masculino.add(nome);
            } else if (sexo.equals("F")) {
                feminino.add(nome);
            } else {
                System.out.println("Sexo inválido!");
            }

            System.out.print("Deseja continuar? (S/N): ");
            continuar = scanner.nextLine().toUpperCase();

        } while (continuar.equals("S"));

        // 🔥 Ordenando as listas
        Collections.sort(masculino);
        Collections.sort(feminino);

        // Convertendo para array com split
        String dadosMasculinos = String.join(",", masculino);
        String dadosFemininos = String.join(",", feminino);

        String[] arrayMasculino = dadosMasculinos.split(",");
        String[] arrayFeminino = dadosFemininos.split(",");

        // Exibindo resultados
        System.out.println("\n--- Masculino (Ordenado) ---");
        for (String nome : arrayMasculino) {
            System.out.println(nome);
        }

        System.out.println("\n--- Feminino (Ordenado) ---");
        for (String nome : arrayFeminino) {
            System.out.println(nome);
        }

        scanner.close();
    }
}