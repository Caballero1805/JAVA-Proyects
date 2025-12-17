package Main;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author jl393
 */
public class App {

    public static void main(String[] args) {

        Random generador = new Random();
        Scanner ingreso = new Scanner(System.in);

        //Constantes para estandarizar los valores del programa
        final short MAX_TARJETAS_GRUPO = 7; //Tarjetas por grupo
        final short MAX_GRUPOS = 3; //Cantidad de grupos
        final short MAX_TARJETAS = MAX_TARJETAS_GRUPO * MAX_GRUPOS; //Total de tarjetas.
        final short MIN_TARJETA_VALOR = 'A'; //Tarjeta incial, en este caso letra A.
        final short MAX_TARJETA_VALOR = (char) (MAX_TARJETAS + (int) ('A') - 1); //Tarjeta final.

        //Variables que deben usarse para resolver el problema.
        char[] grupo1 = new char[MAX_TARJETAS_GRUPO],
                grupo2 = new char[MAX_TARJETAS_GRUPO],
                grupo3 = new char[MAX_TARJETAS_GRUPO];

        char[] deck = new char[MAX_TARJETAS];

        int indice = generador.nextInt((int) MAX_TARJETA_VALOR - (int) MIN_TARJETA_VALOR) + 1 + (int) (MIN_TARJETA_VALOR);

        //lenado del deck 
        int posicion = 0;
        while (posicion < MAX_TARJETAS) {

            char candidato = (char) (generador.nextInt(MAX_TARJETAS) + 'A');

            boolean repetido = false;
            for (int entrada = 0; entrada < posicion; entrada++) {
                if (deck[entrada] == candidato) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                deck[posicion] = candidato;
                posicion++;
            }
        }

        //llenado de los grupos
        for (posicion = 0; posicion < MAX_TARJETAS_GRUPO; posicion++) {
            grupo1[posicion] = deck[posicion * 3];
            grupo2[posicion] = deck[posicion * 3 + 1];
            grupo3[posicion] = deck[posicion * 3 + 2];

        }

        System.out.println("Haremos 3 secuencias- Empecemos...");
        System.out.println("Secuencia 1 :");

        for (int letra = 0; letra < MAX_TARJETAS_GRUPO; letra++) {
            System.out.print(grupo1[letra] + " ");
            System.out.print(grupo2[letra] + " ");
            System.out.println(grupo3[letra]);
        }

        int secuencia = 0;

        while (secuencia < 3) {
            System.out.println("En que grupo esta tu tarjeta [1,2,3];");
            int grupo = ingreso.nextInt();
            ingreso.nextLine();
            char[] nuevoDeck = new char[MAX_TARJETAS];

            if (grupo == 1) {

                for (posicion = 0; posicion < MAX_TARJETAS_GRUPO; posicion++) {

                    nuevoDeck[posicion] = grupo2[posicion];
                    nuevoDeck[posicion + MAX_TARJETAS_GRUPO] = grupo1[posicion];
                    nuevoDeck[posicion + (2 * MAX_TARJETAS_GRUPO)] = grupo3[posicion];

                }
            } else if (grupo == 2) {
                for (posicion = 0; posicion < MAX_TARJETAS_GRUPO; posicion++) {

                    nuevoDeck[posicion] = grupo1[posicion];
                    nuevoDeck[posicion + MAX_TARJETAS_GRUPO] = grupo2[posicion];
                    nuevoDeck[posicion + (2 * MAX_TARJETAS_GRUPO)] = grupo3[posicion];

                }
            } else if (grupo == 3) {
                for (posicion = 0; posicion < MAX_TARJETAS_GRUPO; posicion++) {

                    nuevoDeck[posicion] = grupo1[posicion];
                    nuevoDeck[posicion + MAX_TARJETAS_GRUPO] = grupo3[posicion];
                    nuevoDeck[posicion + (2 * MAX_TARJETAS_GRUPO)] = grupo2[posicion];

                }

            } else {
                System.out.println("Ingreso incorrecto. Intente de nuevo");
            }

            System.arraycopy(nuevoDeck, 0, deck, 0, MAX_TARJETAS);

            for (posicion = 0; posicion < MAX_TARJETAS_GRUPO; posicion++) {
                grupo1[posicion] = deck[posicion * 3];
                grupo2[posicion] = deck[posicion * 3 + 1];
                grupo3[posicion] = deck[posicion * 3 + 2];

            }

            secuencia++;
            if (secuencia < 3) {
                System.out.println("Secuencia " + (secuencia + 1) + " :");
                for (int letra = 0; letra < MAX_TARJETAS_GRUPO; letra++) {
                    System.out.println(grupo1[letra] + " " + grupo2[letra] + " " + grupo3[letra]);
                }

            }

        }

        System.out.println("¡Tu carta es: " + deck[10] + "!");

    }
}
