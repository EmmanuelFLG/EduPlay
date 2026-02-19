package br.eduplay.main;

import br.eduplay.builder.TabuleiroBuilder;
import br.eduplay.facade.EduPlayFacade;
import br.eduplay.model.*;
import br.eduplay.observer.Placar;

import java.util.*;

public class JogoController {

    private EduPlayFacade jogo;
    private JogoUI ui;
    private ElementoTabuleiro[] tabuleiro;

    public JogoController(JogoUI ui) {
        this.ui = ui;
    }

    public void iniciarJogo() {
        List<Jogador> jogadores = ui.cadastrarJogadores();
        tabuleiro = criarTabuleiro();

        jogo = new EduPlayFacade(tabuleiro, jogadores);
        jogo.adicionarObservador(new Placar());

        jogo.iniciar();

        jogarLoop();
    }

    private ElementoTabuleiro[] criarTabuleiro() {
        TabuleiroBuilder builder = new TabuleiroBuilder();

        return builder.tamanho(10)
                .adicionarCasa(1, new CasaDesafio(new DesafioPortaLogica("AND")))
                .adicionarCasa(3, new CasaDesafio(new DesafioMatematica()))
                .adicionarCasa(5, new CasaDesafio(new DesafioPortaLogica("OR")))
                .adicionarCasa(7, new CasaDesafio(new DesafioMatematica()))
                .build();
    }

    private void jogarLoop() {
        boolean rodando = true;
        Scanner sc = new Scanner(System.in);

        while (rodando) {
            Jogador atual = jogo.getJogadorAtual();
            ui.exibirStatus(atual, jogo.getVoltasRestantes(atual));

            String op = sc.nextLine();

            switch (op.toLowerCase()) {
                case "j":
                    jogarDado(atual, sc);
                    break;
                case "s":
                    jogo.finalizar(); 
                    rodando = false;  
                    break;
                default:
                    ui.exibirMensagem("Opção inválida!");
            }
        }

        ui.exibirMensagem("Jogo encerrado!");
        sc.close();
    }

    private void jogarDado(Jogador atual, Scanner sc) {
        int dado = (int) (Math.random() * 6) + 1;
        ui.exibirMensagem("Você tirou: " + dado);

        int posicaoAntes = atual.getPosicao();
        int proxPos = (atual.getPosicao() + dado) % tabuleiro.length;

        ElementoTabuleiro casa = tabuleiro[proxPos];
        String resp = null;

        if (casa instanceof CasaDesafio) {
            resp = ui.perguntarResposta((CasaDesafio) casa, sc);
        }

        jogo.jogar(dado, resp);

        boolean errouDesafio = (casa instanceof CasaDesafio) &&
                !((CasaDesafio) casa).getDesafio().verificarResposta(resp);

        if (errouDesafio && jogo.getVoltasRestantes(atual) > 0) {
            boolean usarVolta = ui.perguntarVolta(sc);

            if (usarVolta) {
                jogo.desfazer();
                jogo.usarVolta(atual);
                atual.setPosicao(posicaoAntes);
                ui.exibirMensagem("Voltas restantes: " + jogo.getVoltasRestantes(atual));
                return;
            }
        }

        jogo.passarVez();
        System.out.println("\n------------------------------\n");
    }
}
