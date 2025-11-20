package com.erandeni.acertijos;

import java.util.Random;

public class NumeroSecreto {
    Random random;
    private int numeroSecreto;


    public NumeroSecreto() {
        this.random = new Random();
        this.numeroSecreto = random.nextInt(50) + 1;
    }

    public boolean adivinar(int numeroIngresado) {
        return numeroIngresado == numeroSecreto;
    }

    public String pista(int numeroIngresado) {
        if (numeroIngresado < numeroSecreto) {
            return "El numero secreto es mayor";
        } else  {
            return "El numero secreto es menor";
        }
    }

    public int getNumeroSecreto() {
        return numeroSecreto;
    }


}
