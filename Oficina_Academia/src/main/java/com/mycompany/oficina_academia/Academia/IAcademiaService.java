package com.mycompany.oficina_academia.Academia;

public interface IAcademiaService {
    void cadastrarAluno(Aluno aluno);
    void cadastrarInstrutor(Instrutor instrutor);
    void criarPlanoTreino(String cpfAluno, String nomePlano);
    void adicionarExercicioAoPlano(String cpfAluno, String nomeExercicio, int series, int repeticoes);
    void associarInstrutorAoAluno(String cpfAluno, String nomeInstrutor);
    void exibirPlanoTreinoAluno(String cpfAluno);
    void listarAlunosEInstrutores();
}