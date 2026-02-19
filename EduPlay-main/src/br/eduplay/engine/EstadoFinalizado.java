package br.eduplay.engine;

import br.eduplay.facade.EduPlayFacade;

public class EstadoFinalizado implements EstadoJogo {

    @Override
    public void jogar(EduPlayFacade jogo, int valorDado, String resposta) {
        jogo.notificar("O jogo já foi finalizado.");
    }

    @Override
    public boolean estaFinalizado() {
        return true;
    }
}
