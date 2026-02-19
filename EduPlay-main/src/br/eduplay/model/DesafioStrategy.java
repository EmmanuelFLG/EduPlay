package br.eduplay.model;

public interface DesafioStrategy {
    String getEnunciado();
    boolean verificarResposta(String resposta);
    int getPontos();
}
