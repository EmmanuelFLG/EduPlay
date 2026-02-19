package br.eduplay.model;

import br.eduplay.observer.Sujeito;

public class CasaNormal implements ElementoTabuleiro {
    @Override
    public int interagir(Jogador jogador, String resposta, Sujeito sujeito) {
        sujeito.notificar("Casa comum. Nenhuma ação especial.");
        return 0;
    }
}
