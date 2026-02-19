package br.eduplay.model;

public class Jogador {
    private String nome;
    private int posicao = 0;
    private int pontos = 0;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public int getPosicao() { return posicao; }
    public int getPontos() { return pontos; }

    public void avancar(int casas) { posicao += casas; }
    public void setPosicao(int posicao) { this.posicao = posicao; }

    public void adicionarPontos(int pts) { pontos += pts; }
    public void setPontos(int pontos) { this.pontos = pontos; }
}
