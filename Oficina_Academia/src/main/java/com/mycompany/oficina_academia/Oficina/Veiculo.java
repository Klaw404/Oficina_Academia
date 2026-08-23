package com.mycompany.oficina_academia.Oficina;

import java.util.ArrayList;
import java.util.List;

public class Veiculo {
    private String placa;
    private String modelo;
    private int ano;
    private Motor motor;
    private List<Funcionario> funcionarios;
    private List<Servico> servicos;
    
    public Veiculo(String placa, String modelo, int ano, String potenciaMotor, String tipoCombustivel){
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.motor = new Motor(potenciaMotor, tipoCombustivel);
        this.funcionarios = new ArrayList<>();
        this.servicos = new ArrayList<>();
    }
    
    public void adicionarFuncionario(Funcionario funcionario) {
        this.funcionarios.add(funcionario);
    }

    public void adicionarServico(Servico servico) {
        this.servicos.add(servico);
    }
    
    public String getPlaca(){
        return placa;
    }
    
    public void setPlaca(String placa){
        this.placa = placa;
    }
    
    public String getModelo(){
        return modelo;
    }
    
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public int getAno(){
        return ano;
    }
    
    public void setAno(int ano){
        this.ano = ano;
    }
    
    public Motor getMotor(){
        return motor;
    }
    
    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public List<Servico> getServicos() {
        return servicos;
    }
}