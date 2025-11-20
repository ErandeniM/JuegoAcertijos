/**
 * 1. Desarrollar un programa que debe generar un numero secreto
 * entre 1 y 50, el usuario deberá adivinarlo.
 * Por cada intento deberá indicarle al usuario si es el numero mayor o menor
 * el programa debera terminar cuando el jugador adivine, tendrá 10 intentos
 * 2. El juego de los dados
 * simular un lanzamiento de dados 1-6 mostrando los numeros obtenidos y mostrar
 * el número de lanzamiento, será de manera repetitiva hasta que ambos intentos muestren
 * el mismo numero
 * Al final debera mostrar cuantos intentos se tuvieron que hacer para llegar al resultado.
 */

package com.erandeni.acertijos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumeroSecreto numeroSecreto = new NumeroSecreto();
        int opcion;
        System.out.println("Bienvenido al juego de los acertijos.");
        System.out.println("Ecnontrarás dos acertijos, selecciona del menú el acertijo que deseas jugar.");

        do {
            System.out.println("---------MENU DE OPCIONES------");
            System.out.println("1. Adivina el numero secreto 1-50.");
            System.out.println("2. Lanza los dados hasta obtener pares.");
            System.out.println("3. Salir");
            System.out.println("Ingresa la opcion:");
            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("ADIVINA EL NUMERO SECRETO");
                    System.out.println("Se ha generado un número aleatorio.");
                    int intento;
                    for (intento = 10; intento > 0; intento--) {
                        System.out.println("Tienes " + intento + " intentos");
                        System.out.println("Ingrese un numero para adivinar:");
                        int numeroIngresado = input.nextInt();
                        input.nextLine();

                        if (numeroSecreto.adivinar(numeroIngresado)) {
                            System.out.println("Felicidades " + numeroIngresado + " es el número secreto.");
                            break;
                        } else {
                            System.out.println(numeroSecreto.pista(numeroIngresado));
                        }
                    }
                    if (intento == 0) {
                        System.out.println("No tienes mas intentos. El numero secreto era: " + numeroSecreto.getNumeroSecreto());
                    }
                    break;
                case 2:
                    System.out.println("JUEGO DE LOS DADOS");
                    System.out.println("Oprime ENTER para lanzar los dados");

                    JuegoDados dados = new JuegoDados();
                    int lanzadas = 0;
                    boolean ganaste = false;
                    do {
                        input.nextLine();
                        lanzadas++;
                        ganaste = dados.sonIguales();

                        if (ganaste) {
                            System.out.println("\uD83C\uDF89\uD83C\uDF89Ganaste\uD83C\uDF89\uD83C\uDF89");
                        } else {
                            System.out.println("Vuelve a intentar.");
                        }
                    } while (!ganaste);

                    System.out.println("Has encontrado el par de dados en el intento " + lanzadas);
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta con 1, 2 ó 3.");
            }

        } while (opcion != 3);


    }
}

