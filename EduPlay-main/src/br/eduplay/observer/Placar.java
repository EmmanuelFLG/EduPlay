package br.eduplay.observer;

public class Placar implements Observador {
    @Override
    public void atualizar(String mensagem) {
        System.out.println("[SISTEMA] " + mensagem);
    }
}
