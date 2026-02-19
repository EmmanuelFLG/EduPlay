package br.eduplay.engine;

import br.eduplay.model.Jogador;

public interface Command {
    void executar();
    void desfazer();
    Jogador getJogador(); 
}
