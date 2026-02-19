package br.eduplay.model;

import br.eduplay.observer.Sujeito;

public class CasaDesafio implements ElementoTabuleiro {

    private final DesafioStrategy desafio;

    public CasaDesafio(DesafioStrategy desafio) {
        this.desafio = desafio;
    }

    public DesafioStrategy getDesafio() {
        return desafio;
    }

    
    public int interagir(Jogador jogador, String resposta, Sujeito sujeito) {
        boolean acertou = desafio.verificarResposta(resposta);
        int pontos = acertou ? desafio.getPontos() : -2;
        if (acertou) {
            sujeito.notificar("Resposta correta!");
        } else {
            sujeito.notificar("Resposta incorreta!");
        }
        jogador.adicionarPontos(pontos);
        sujeito.notificar("Pontuação atual: " + jogador.getPontos());
        return pontos;
    }
}
