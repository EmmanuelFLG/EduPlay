package br.eduplay.observer;

public interface Sujeito {
    void adicionarObservador(Observador o);
    void removerObservador(Observador o);
    void notificar(String mensagem);
}
