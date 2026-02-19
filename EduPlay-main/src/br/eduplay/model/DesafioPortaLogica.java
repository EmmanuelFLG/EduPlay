package br.eduplay.model;

import java.util.Random;

public class DesafioPortaLogica implements DesafioStrategy {

    private int entradaA, entradaB, resultadoEsperado;
    private final String tipoPorta;

    public DesafioPortaLogica(String tipo) {
        this.tipoPorta = tipo.toUpperCase();
        Random rand = new Random();
        this.entradaA = rand.nextInt(2);
        this.entradaB = rand.nextInt(2);
        calcularResultado();
    }

    private void calcularResultado() {
        switch (tipoPorta) {
            case "AND": resultadoEsperado = (entradaA & entradaB); break;
            case "OR":  resultadoEsperado = (entradaA | entradaB); break;
            case "XOR": resultadoEsperado = (entradaA ^ entradaB); break;
        }
    }

    @Override
    public String getEnunciado() {
        return "PORTA LÓGICA " + tipoPorta +
               " | Entrada A = " + entradaA +
               " | Entrada B = " + entradaB +
               "\nQual o resultado (0 ou 1)?";
    }

    @Override
    public boolean verificarResposta(String resposta) {
        try { return Integer.parseInt(resposta) == resultadoEsperado; }
        catch (Exception e) { return false; }
    }

    @Override
    public int getPontos() { return 15; }
}
