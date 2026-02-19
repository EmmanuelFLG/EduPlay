package br.eduplay.engine;

import br.eduplay.facade.EduPlayFacade;

public interface EstadoJogo {

    void jogar(EduPlayFacade jogo, int valorDado, String resposta);

    boolean estaFinalizado(); 
}

