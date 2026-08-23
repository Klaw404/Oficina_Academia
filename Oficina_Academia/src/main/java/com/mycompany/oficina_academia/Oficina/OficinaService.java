package com.mycompany.oficina_academia.Oficina;

import java.util.ArrayList;
import java.util.List;

public class OficinaService implements IOficinaService {
    private List<Veiculo> veiculos = new ArrayList<>();
    private List<Funcionario> funcionarios = new ArrayList<>();

    @Override
    public void cadastrarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
        System.out.println("Veículo cadastrado com sucesso!");
    }

    @Override
    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    @Override
    public void registrarServico(String placa, Servico servico) {
        Veiculo v = buscarVeiculoPorPlaca(placa);
        if (v != null) {
            v.adicionarServico(servico);
            System.out.println("Serviço registrado no veículo " + placa + "!");
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    @Override
    public void associarFuncionarioAtendimento(String placa, Funcionario funcionario) {
        Veiculo v = buscarVeiculoPorPlaca(placa);
        if (v != null) {
            v.adicionarFuncionario(funcionario);
            System.out.println("Funcionário " + funcionario.getNome() + " associado ao veículo " + placa + "!");
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    @Override
    public void exibirInformacoesVeiculo(String placa) {
        Veiculo v = buscarVeiculoPorPlaca(placa);
        if (v != null) {
            System.out.println("\n--- INFORMAÇÕES DO VEÍCULO ---");
            System.out.println("Modelo: " + v.getModelo() + " | Placa: " + v.getPlaca() + " | Ano: " + v.getAno());
            System.out.println(v.getMotor());
            
            System.out.println("Funcionários Responsáveis:");
            for (Funcionario f : v.getFuncionarios()) {
                System.out.println(" - " + f.getNome() + " (" + f.getCargo() + ")");
            }

            System.out.println("Serviços Realizados:");
            for (Servico s : v.getServicos()) {
                System.out.println(" - " + s.getDescricao() + " | R$ " + s.getValor());
            }
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    @Override
    public void listarFuncionarios() {
        System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
        for (Funcionario f : funcionarios) {
            System.out.println("Nome: " + f.getNome() + " | Cargo: " + f.getCargo());
        }
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}