package br.eduplay.model;

import br.eduplay.observer.Sujeito;

public interface ElementoTabuleiro {
    int interagir(Jogador jogador, String resposta, Sujeito sujeito);
}
