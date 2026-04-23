package org.example;

import java.util.Scanner;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Tablero t = new Tablero();

        System.out.println("=== HUNDIR LA FLOTA ===");

        while (t.finJuego() != TRUE) {
            t.mostrar();
            System.out.println("Ataques realizados: " + t.getIntentos());

            int cordX = -1;
            while (cordX < 1 || cordX > Tablero.TAM) {
                System.out.print("Cordenada X →: ");
                cordX = sc.nextInt();

                if (cordX < 1 || cordX > Tablero.TAM) {
                    System.out.println("❌ Valor inválido. Debe estar entre 1 y " + Tablero.TAM + ".");
                }
            }

            int cordY = -1;
            while (cordY < 1 || cordY > Tablero.TAM) {
                System.out.print("Cordenada Y ↓: ");
                cordY = sc.nextInt();

                if (cordY < 1 || cordY > Tablero.TAM) {
                    System.out.println("❌ Valor inválido. Debe estar entre 1 y " + Tablero.TAM + ".");
                }
            }


            t.ataque(cordX - 1, cordY - 1);
        }

        t.mostrar();

        sc.close();
    }


}