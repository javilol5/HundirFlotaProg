package org.example;

import java.util.Scanner;

public class Main {

    static int TAMANO = 4;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Tablero t = new Tablero();



        t.inicial();


        int cordX = -1;
        while (cordX < 1 || cordX > TAMANO) {
            System.out.print("Cordenada X →: ");
            cordX = sc.nextInt();

            if (cordX < 1 || cordX > TAMANO) {
                System.out.println("❌ Valor inválido. Debe estar entre 1 y " + TAMANO + ".");
            }
        }

        int cordY = -1;
        while (cordY < 1 || cordY > TAMANO) {
            System.out.print("Cordenada Y ↓: ");
            cordY = sc.nextInt();

            if (cordY < 1 || cordY > TAMANO) {
                System.out.println("❌ Valor inválido. Debe estar entre 1 y " + TAMANO + ".");
            }
        }

        while (Tablero.BARCOSRESTANTES > 0) {
            t.ataque(cordX, cordY);
        }

        sc.close();
    }


}