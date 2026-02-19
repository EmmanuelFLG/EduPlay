package br.eduplay.engine;

import br.eduplay.facade.EduPlayFacade;
import br.eduplay.model.Jogador;
import br.eduplay.model.ElementoTabuleiro;

public class ComandoJogada implements Command {

    private Jogador jogador;      
    private int posicaoAnterior;  
    private int posicaoNova;      
    private int pontosAlterados;  
    private ElementoTabuleiro casa;
    private String resposta;
    private EduPlayFacade sujeito;

    public ComandoJogada(Jogador jogador, int posicaoNova,
                         ElementoTabuleiro casa,
                         String resposta,
                         EduPlayFacade sujeito) {

        this.jogador = jogador;
        this.posicaoAnterior = jogador.getPosicao();
        this.posicaoNova = posicaoNova;
        this.casa = casa;
        this.resposta = resposta;
        this.sujeito = sujeito;
    }

    @Override
    public void executar() {
        jogador.setPosicao(posicaoNova);
        pontosAlterados = casa.interagir(jogador, resposta, sujeito);
    }

    @Override
    public void desfazer() {
        jogador.setPosicao(posicaoAnterior);
        jogador.adicionarPontos(-pontosAlterados);
        sujeito.notificar("Desfazendo movimento de " + jogador.getNome());
        sujeito.notificar("Pontuação atual: " + jogador.getPontos());
    }

    @Override
    public Jogador getJogador() {
        return jogador;
    }

    // 🔹 Retorna pontos alterados da jogada
    public int getPontosAlterados() {
        return pontosAlterados;
    }
}
