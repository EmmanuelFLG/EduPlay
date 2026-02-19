package br.eduplay.engine;

import br.eduplay.facade.EduPlayFacade;

public class EstadoEmAndamento implements EstadoJogo {

    @Override
    public void jogar(EduPlayFacade jogo, int valorDado, String resposta) {
        jogo.executarJogada(valorDado, resposta);
    }

    @Override
    public boolean estaFinalizado() {
        return false;
    }
}
