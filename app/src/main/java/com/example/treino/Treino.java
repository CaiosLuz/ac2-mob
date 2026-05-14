package com.example.treino;

public class Treino {
    String id, nome, atividade, dataTreino, intensidade, duracaoMinutos;
    boolean treinoConcluido;

    public Treino() {
    }
    public Treino(String id, String nome, String atividade, String dataTreino, String intensidade, String duracaoMinutos, boolean treinoConcluido) {
        this.id = id;
        this.nome = nome;
        this.atividade = atividade;
        this.dataTreino = dataTreino;
        this.intensidade = intensidade;
        this.duracaoMinutos = duracaoMinutos;
        this.treinoConcluido = treinoConcluido;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAtividade() {
        return atividade;
    }

    public void setAtividade(String atividade) {
        this.atividade = atividade;
    }

    public String getDataTreino() {
        return dataTreino;
    }

    public void setDataTreino(String dataTreino) {
        this.dataTreino = dataTreino;
    }

    public String getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(String duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getIntensidade() {
        return intensidade;
    }

    public void setIntensidade(String intensidade) {
        this.intensidade = intensidade;
    }

    public boolean isTreinoConcluido() {
        return treinoConcluido;
    }

    public void setTreinoConcluido(boolean treinoConcluido) {
        this.treinoConcluido = treinoConcluido;
    }

    @Override
    public String toString() {
        return nome + " - " + atividade + " - " + dataTreino + " - " + intensidade + " - " + duracaoMinutos + " - " + (treinoConcluido ? "Concluido" : "pendente");
    }
}
