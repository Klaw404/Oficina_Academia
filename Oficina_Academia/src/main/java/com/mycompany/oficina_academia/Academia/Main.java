package com.mycompany.oficina_academia.Academia;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AcademiaService academia = new AcademiaService();
        int opcao = 0;

        do {
            System.out.println("\n=== SISTEMA DE ACADEMIA ===");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Cadastrar instrutor");
            System.out.println("3. Criar plano de treino");
            System.out.println("4. Adicionar exercícios ao plano");
            System.out.println("5. Associar instrutor a um aluno");
            System.out.println("6. Exibir o plano de treino de um aluno");
            System.out.println("7. Listar alunos e seus instrutores");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Aluno: ");
                    String nomeAluno = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    academia.cadastrarAluno(new Aluno(nomeAluno, cpf));
                    break;

                case 2:
                    System.out.print("Nome do Instrutor: ");
                    String nomeInstrutor = scanner.nextLine();
                    System.out.print("Especialidade: ");
                    String especialidade = scanner.nextLine();

                    academia.cadastrarInstrutor(new Instrutor(nomeInstrutor, especialidade));
                    break;

                case 3:
                    System.out.print("CPF do Aluno: ");
                    String cpfPlano = scanner.nextLine();
                    System.out.print("Nome do Plano (ex: Treino A - Hipertrofia): ");
                    String nomePlano = scanner.nextLine();

                    academia.criarPlanoTreino(cpfPlano, nomePlano);
                    break;

                case 4:
                    System.out.print("CPF do Aluno: ");
                    String cpfExercicio = scanner.nextLine();
                    System.out.print("Nome do Exercício: ");
                    String nomeExercicio = scanner.nextLine();
                    System.out.print("Número de Séries: ");
                    int series = scanner.nextInt();
                    System.out.print("Número de Repetições: ");
                    int repeticoes = scanner.nextInt();
                    scanner.nextLine();

                    academia.adicionarExercicioAoPlano(cpfExercicio, nomeExercicio, series, repeticoes);
                    break;

                case 5:
                    System.out.print("CPF do Aluno: ");
                    String cpfAssoc = scanner.nextLine();
                    System.out.print("Nome do Instrutor: ");
                    String instrutorAssoc = scanner.nextLine();

                    academia.associarInstrutorAoAluno(cpfAssoc, instrutorAssoc);
                    break;

                case 6:
                    System.out.print("CPF do Aluno: ");
                    String cpfExibir = scanner.nextLine();

                    academia.exibirPlanoTreinoAluno(cpfExibir);
                    break;

                case 7:
                    academia.listarAlunosEInstrutores();
                    break;

                case 8:
                    System.out.println("Saindo do sistema da academia...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 8);

        scanner.close();
    }
}