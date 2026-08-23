package com.mycompany.oficina_academia.Academia;

import java.util.ArrayList;
import java.util.List;

public class PlanoTreino {
    private String nomePlano;
    private List<Exercicio> exercicios;

    public PlanoTreino(String nomePlano) {
        this.nomePlano = nomePlano;
        this.exercicios = new ArrayList<>();
    }

    public void adicionarExercicio(String nome, int series, int repeticoes) {
        this.exercicios.add(new Exercicio(nome, series, repeticoes));
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public List<Exercicio> getExercicios() {
        return exercicios;
    }
}