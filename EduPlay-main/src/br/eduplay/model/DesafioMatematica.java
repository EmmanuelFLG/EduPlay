package br.eduplay.model;

import java.util.Random;

public class DesafioMatematica implements DesafioStrategy {
    private int num1, num2, resultado;

    public DesafioMatematica() {
        Random rand = new Random();
        this.num1 = rand.nextInt(10) + 1;
        this.num2 = rand.nextInt(10) + 1;
        this.resultado = num1 * num2;
    }

    @Override
    public String getEnunciado() {
        return "DESAFIO MATEMÁTICA: Quanto é " + num1 + " x " + num2 + "?";
    }

    @Override
    public boolean verificarResposta(String resposta) {
        try {
            return Integer.parseInt(resposta) == resultado;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public int getPontos() { return 10; }
}
