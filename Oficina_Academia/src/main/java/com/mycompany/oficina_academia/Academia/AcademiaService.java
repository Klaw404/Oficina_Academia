package com.mycompany.oficina_academia.Academia;

import java.util.ArrayList;
import java.util.List;

public class AcademiaService implements IAcademiaService {
    private List<Aluno> alunos = new ArrayList<>();
    private List<Instrutor> instrutores = new ArrayList<>();

    @Override
    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    @Override
    public void cadastrarInstrutor(Instrutor instrutor) {
        instrutores.add(instrutor);
        System.out.println("Instrutor cadastrado com sucesso!");
    }

    @Override
    public void criarPlanoTreino(String cpfAluno, String nomePlano) {
        Aluno aluno = buscarAlunoPorCpf(cpfAluno);
        if (aluno != null) {
            aluno.setPlanoTreino(new PlanoTreino(nomePlano));
            System.out.println("Plano de treino '" + nomePlano + "' criado para o aluno " + aluno.getNome() + "!");
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    @Override
    public void adicionarExercicioAoPlano(String cpfAluno, String nomeExercicio, int series, int repeticoes) {
        Aluno aluno = buscarAlunoPorCpf(cpfAluno);
        if (aluno != null) {
            if (aluno.getPlanoTreino() != null) {
                aluno.getPlanoTreino().adicionarExercicio(nomeExercicio, series, repeticoes);
                System.out.println("Exercício adicionado com sucesso!");
            } else {
                System.out.println("Aluno ainda não possui um plano de treino criado.");
            }
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    @Override
    public void associarInstrutorAoAluno(String cpfAluno, String nomeInstrutor) {
        Aluno aluno = buscarAlunoPorCpf(cpfAluno);
        Instrutor instrutor = buscarInstrutorPorNome(nomeInstrutor);

        if (aluno != null && instrutor != null) {
            aluno.setInstrutor(instrutor);
            System.out.println("Instrutor " + instrutor.getNome() + " associado ao aluno " + aluno.getNome() + "!");
        } else {
            System.out.println("Aluno ou Instrutor não encontrado.");
        }
    }

    @Override
    public void exibirPlanoTreinoAluno(String cpfAluno) {
        Aluno aluno = buscarAlunoPorCpf(cpfAluno);
        if (aluno != null) {
            System.out.println("\n--- PLANO DE TREINO DE " + aluno.getNome().toUpperCase() + " ---");
            if (aluno.getPlanoTreino() != null) {
                System.out.println("Plano: " + aluno.getPlanoTreino().getNomePlano());
                System.out.println("Exercícios:");
                for (Exercicio e : aluno.getPlanoTreino().getExercicios()) {
                    System.out.println(" - " + e);
                }
            } else {
                System.out.println("Nenhum plano cadastrado.");
            }
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    @Override
    public void listarAlunosEInstrutores() {
        System.out.println("\n--- LISTA DE ALUNOS E INSTRUTORES ---");
        for (Aluno a : alunos) {
            String nomeInstrutor = (a.getInstrutor() != null) ? a.getInstrutor().getNome() : "Sem instrutor";
            System.out.println("Aluno: " + a.getNome() + " (CPF: " + a.getCpf() + ") | Instrutor: " + nomeInstrutor);
        }
    }

    private Aluno buscarAlunoPorCpf(String cpf) {
        for (Aluno a : alunos) {
            if (a.getCpf().equals(cpf)) return a;
        }
        return null;
    }

    private Instrutor buscarInstrutorPorNome(String nome) {
        for (Instrutor i : instrutores) {
            if (i.getNome().equalsIgnoreCase(nome)) return i;
        }
        return null;
    }
}