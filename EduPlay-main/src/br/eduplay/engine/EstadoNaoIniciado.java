package br.eduplay.engine;

import br.eduplay.facade.EduPlayFacade;

public class EstadoNaoIniciado implements EstadoJogo {

    @Override
    public void jogar(EduPlayFacade jogo, int valorDado, String resposta) {
        jogo.notificar("O jogo ainda não começou. Use iniciar() para começar.");
    }

    @Override
    public boolean estaFinalizado() {
        return false;
    }
}
