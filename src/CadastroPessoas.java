import java.util.ArrayList;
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

            // Armazenamento no formato "nome-sexo"
            String pessoa = nome + "-" + sexo;

            if (sexo.equals("M")) {
                masculino.add(pessoa);
            } else if (sexo.equals("F")) {
                feminino.add(pessoa);
            } else {
                System.out.println("Sexo inválido!");
            }

            System.out.print("Deseja continuar? (S/N): ");
            continuar = scanner.nextLine().toUpperCase();

        } while (continuar.equals("S"));

        // Juntando os dados em String
        String dadosMasculinos = String.join(",", masculino);
        String dadosFemininos = String.join(",", feminino);

        // Usando split para transformar em arrays
        String[] arrayMasculino = dadosMasculinos.split(",");
        String[] arrayFeminino = dadosFemininos.split(",");

        // Exibindo resultados
        System.out.println("\n--- Masculino ---");
        for (String m : arrayMasculino) {
            String[] partes = m.split("-");
            System.out.println("Nome: " + partes[0] + " | Sexo: " + partes[1]);
        }

        System.out.println("\n--- Feminino ---");
        for (String f : arrayFeminino) {
            String[] partes = f.split("-");
            System.out.println("Nome: " + partes[0] + " | Sexo: " + partes[1]);
        }

        scanner.close();
    }
}
