package br.eduplay.facade;

import br.eduplay.model.*;
import br.eduplay.engine.*;
import br.eduplay.observer.*;

import java.util.*;

public class EduPlayFacade implements Sujeito {

    private ElementoTabuleiro[] tabuleiro;
    private List<Jogador> jogadores;
    private int indiceJogadorAtual = 0;

    private EstadoJogo estado;
    private Stack<Command> historico = new Stack<>();
    private List<Observador> observadores = new ArrayList<>();

    private final int VOLTAS_MAX = 3;
    private Map<Jogador, Integer> voltasRestantes = new HashMap<>();

    public EduPlayFacade(ElementoTabuleiro[] tabuleiro, List<Jogador> jogadores) {
        this.tabuleiro = tabuleiro;
        this.jogadores = jogadores;
        this.estado = new EstadoNaoIniciado();

        for (Jogador j : jogadores) {
            voltasRestantes.put(j, VOLTAS_MAX);
        }
    }

    public void jogar(int valorDado, String resposta) {
        estado.jogar(this, valorDado, resposta);
    }

    public void executarJogada(int valorDado, String resposta) {
        Jogador jogador = getJogadorAtual();

        int proxPos = (jogador.getPosicao() + valorDado) % tabuleiro.length;

        ElementoTabuleiro casa = tabuleiro[proxPos];

        Command cmd = new ComandoJogada(jogador, proxPos, casa, resposta, this);
        cmd.executar();
        historico.push(cmd);
    }

    public void iniciar() {
        notificar("Jogo iniciado!");
        estado = new EstadoEmAndamento();
    }

    public void finalizar() {
        estado = new EstadoFinalizado();
    }

    public boolean estaFinalizado() {
        return estado.estaFinalizado();
    }

    public int getVoltasRestantes(Jogador jogador) {
        return voltasRestantes.getOrDefault(jogador, 0);
    }

    public void usarVolta(Jogador jogador) {
        int v = getVoltasRestantes(jogador);
        if (v > 0) {
            voltasRestantes.put(jogador, v - 1);
        }
    }

    public void desfazer() {
        if (!historico.isEmpty()) {
            Command cmd = historico.pop();
            cmd.desfazer();
        } else {
            notificar("Não há jogadas para desfazer.");
        }
    }

    public void passarVez() {
        indiceJogadorAtual = (indiceJogadorAtual + 1) % jogadores.size();
        Jogador atual = getJogadorAtual();

        notificar("Próximo jogador: " + atual.getNome());
        notificar("Pontuação atual: " + atual.getPontos());
        notificar("Voltas restantes: " + getVoltasRestantes(atual));
    }

    public Jogador getJogadorAtual() {
        return jogadores.get(indiceJogadorAtual);
    }

    public ElementoTabuleiro[] getTabuleiro() {
        return tabuleiro;
    }

    @Override
    public void adicionarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar(String mensagem) {
        for (Observador o : observadores) {
            o.atualizar(mensagem);
        }
    }
}
