package colecoes_parte_2;

import java.util.*;

public class PessoasPorSexo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite nome e sexo no formato Nome-Sexo separado por virgula:");
        String entrada = scanner.nextLine();

        Map<String, List<String>> pessoasPorSexo = new LinkedHashMap<>();

        String[] pessoas = entrada.split(",");

        for (String pessoa : pessoas) {

            String[] dados = pessoa.trim().split("-");

            if (dados.length != 2) {
                System.out.println("Entrada ignorada: " + pessoa.trim());
                continue;
            }

            String nome = dados[0].trim();
            String sexo = dados[1].trim();

            if (nome.isEmpty() || sexo.isEmpty()) {
                System.out.println("Entrada ignorada: " + pessoa.trim());
                continue;
            }

            pessoasPorSexo
                    .computeIfAbsent(sexo, k -> new ArrayList<>())
                    .add(nome);
        }

        System.out.println("\nPessoas separadas por sexo:");

        pessoasPorSexo.forEach((sexo, nomes) -> {

            System.out.println("\nSexo: " + sexo);

            nomes.forEach(System.out::println);

        });

        scanner.close();
    }
}
