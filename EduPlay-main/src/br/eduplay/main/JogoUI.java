package br.eduplay.main;

import br.eduplay.model.*;

import java.util.*;

public class JogoUI {

    private Scanner sc = new Scanner(System.in);

    public List<Jogador> cadastrarJogadores() {
        System.out.println("🎮 Bem-vindo ao EduPlay!");
        System.out.print("Deseja iniciar o jogo? (s/n): ");
        if (!sc.nextLine().equalsIgnoreCase("s")) System.exit(0);

        System.out.print("Quantos jogadores? (1-4): ");
        int qtd = Integer.parseInt(sc.nextLine());
        List<Jogador> jogadores = new ArrayList<>();
        for (int i = 1; i <= qtd; i++) {
            System.out.print("Nome do jogador " + i + ": ");
            jogadores.add(new Jogador(sc.nextLine()));
        }
        return jogadores;
    }

    public void exibirStatus(Jogador jogador, int voltas) {
        System.out.println("\nJogador atual: " + jogador.getNome());
        System.out.println("Casa atual: " + jogador.getPosicao());
        System.out.println("Pontuação atual: " + jogador.getPontos());
        System.out.println("Voltas restantes: " + voltas);
        System.out.println("[j] Jogar dado | [s] Sair");
    }

    public void exibirMensagem(String msg) {
        System.out.println(msg);
    }

    public String perguntarResposta(CasaDesafio casa, Scanner sc) {
        System.out.println(casa.getDesafio().getEnunciado());
        System.out.print("Digite a resposta para a casa: ");
        return sc.nextLine();
    }

    public boolean perguntarVolta(Scanner sc) {
        System.out.print("Deseja usar uma volta e jogar novamente? (s/n): ");
        return sc.nextLine().equalsIgnoreCase("s");
    }
}
