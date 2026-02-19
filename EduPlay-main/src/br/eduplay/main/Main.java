package br.eduplay.main;


public class Main {
    public static void main(String[] args) {
        JogoUI ui = new JogoUI();
        JogoController controller = new JogoController(ui);
        controller.iniciarJogo();
    }
}
