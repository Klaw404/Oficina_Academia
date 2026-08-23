package com.mycompany.oficina_academia.Academia;

public class Instrutor {
    private String nome;
    private String especialidade;
    
    public Instrutor(String nome, String especialidade){
        this.nome = nome;
        this.especialidade = especialidade;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public String getEspecialidade(){
        return especialidade;
    }
    
    public void setEspecialidade(String especialidade){
        this.especialidade = especialidade;
    }
}
