package com.mycompany.oficina_academia.Oficina;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OficinaService oficina = new OficinaService();
        int opcao = 0;

        do {
            System.out.println("\n=== SISTEMA DE OFICINA MECÂNICA ===");
            System.out.println("1. Cadastrar veículo");
            System.out.println("2. Cadastrar funcionário");
            System.out.println("3. Registrar serviço para um veículo");
            System.out.println("4. Associar funcionário a um atendimento");
            System.out.println("5. Exibir informações de um veículo");
            System.out.println("6. Listar funcionários cadastrados");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Placa: ");
                    String placa = scanner.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Potência do Motor (ex: 1.6, 2.0): ");
                    String potencia = scanner.nextLine();
                    System.out.print("Tipo de Combustível: ");
                    String combustível = scanner.nextLine();

                    Veiculo veiculo = new Veiculo(placa, modelo, ano, potencia, combustível);
                    oficina.cadastrarVeiculo(veiculo);
                    break;

                case 2:
                    System.out.print("Nome do funcionário: ");
                    String nome = scanner.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    Funcionario funcionario = new Funcionario(nome, cargo);
                    oficina.cadastrarFuncionario(funcionario);
                    break;

                case 3:
                    System.out.print("Placa do veículo: ");
                    String placaServico = scanner.nextLine();
                    System.out.print("Descrição do serviço: ");
                    String descricao = scanner.nextLine();
                    System.out.print("Valor do serviço: ");
                    double valor = scanner.nextDouble();
                    scanner.nextLine();

                    Servico servico = new Servico(descricao, valor);
                    oficina.registrarServico(placaServico, servico);
                    break;

                case 4:
                    System.out.print("Placa do veículo: ");
                    String placaAtendimento = scanner.nextLine();
                    System.out.print("Nome do funcionário que atendeu: ");
                    String nomeFuncionario = scanner.nextLine();

                    Funcionario funcEncontrado = null;
                    for (Funcionario f : oficina.getFuncionarios()) {
                        if (f.getNome().equalsIgnoreCase(nomeFuncionario)) {
                            funcEncontrado = f;
                            break;
                        }
                    }

                    if (funcEncontrado != null) {
                        oficina.associarFuncionarioAtendimento(placaAtendimento, funcEncontrado);
                    } else {
                        System.out.println("Funcionário não encontrado!");
                    }
                    break;

                case 5:
                    System.out.print("Placa do veículo: ");
                    String placaInfo = scanner.nextLine();
                    oficina.exibirInformacoesVeiculo(placaInfo);
                    break;

                case 6:
                    oficina.listarFuncionarios();
                    break;

                case 7:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 7);

        scanner.close();
    }
}