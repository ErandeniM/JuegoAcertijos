package com.erandeni.acertijos;
import java.util.Random;

public class Dado {
    Random random;

public Dado() {
   this.random = new Random();
}

public int generarDadosRandom() {
 return random.nextInt(6) + 1 ;
}





}
