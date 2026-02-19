package br.eduplay.builder;

import br.eduplay.model.*;
import java.util.*;

public class TabuleiroBuilder {
    private final List<ElementoTabuleiro> casas = new ArrayList<>();

    public TabuleiroBuilder tamanho(int tamanho) {
        for (int i = 0; i < tamanho; i++) casas.add(new CasaNormal());
        return this;
    }

    public TabuleiroBuilder adicionarCasa(int pos, ElementoTabuleiro casa) {
        casas.set(pos, casa);
        return this;
    }

    public ElementoTabuleiro[] build() {
        return casas.toArray(new ElementoTabuleiro[0]);
    }
}
