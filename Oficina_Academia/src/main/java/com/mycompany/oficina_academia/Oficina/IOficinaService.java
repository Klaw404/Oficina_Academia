package com.mycompany.oficina_academia.Oficina;

public interface IOficinaService {
    void cadastrarVeiculo(Veiculo veiculo);
    void cadastrarFuncionario(Funcionario funcionario);
    void registrarServico(String placa, Servico servico);
    void associarFuncionarioAtendimento(String placa, Funcionario funcionario);
    void exibirInformacoesVeiculo(String placa);
    void listarFuncionarios();
}