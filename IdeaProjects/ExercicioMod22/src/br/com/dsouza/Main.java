package br.com.dsouza;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite pessoas no formato: nome-sexo, nome-sexo...");
        System.out.println("Exemplo: Maria-F, João-M, Ana-F");

        String entrada = scanner.nextLine();

        String[] pessoasArray = entrada.split(",");

        List<String[]> pessoas = new ArrayList<>();

        for (String p : pessoasArray) {
            String[] dados = p.trim().split("-");
            pessoas.add(dados);
        }

        List<String[]> mulheres = pessoas.stream()
                .filter(p -> {
                    if (p[1].equalsIgnoreCase("F")) {
                        return true;
                    } else {
                        return false;
                    }
                })
                .collect(Collectors.toList());

        System.out.println("\nLista de mulheres:");

        mulheres.forEach(m -> System.out.println(m[0]));

        scanner.close();
    }
}
