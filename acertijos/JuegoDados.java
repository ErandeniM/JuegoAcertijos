package com.erandeni.acertijos;


public class JuegoDados {
     Dado dado1;
     Dado dado2;

    public JuegoDados () {
        this.dado1 = new Dado();
        this.dado2 = new Dado();
    }

    public boolean sonIguales () {
        int resultado1 = dado1.generarDadosRandom();
        int resultado2 = dado2.generarDadosRandom();
        System.out.println("\uD83C\uDFB2 Dado 1 : " + resultado1 + "| \uD83C\uDFB2 Dado 2 : " + resultado2);
        return resultado1 == resultado2;
    }
}
