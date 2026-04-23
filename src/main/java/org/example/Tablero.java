package org.example;
import java.util.Random;

public class Tablero {


    public char[] tablero;
    public static final int BARCOS = 3;
    public static final int TAM = 4;
    public int barcosRestantes;
    public int intentos;

    public static final String DIVISOR;
    static {
        String temp = "+";
        for (int i = 0; i < TAM; i++) {
            temp += "---+";
        }
        DIVISOR = temp;
    }

    public Tablero() {
        tablero = new char[TAM * TAM];

        for (int i = 0; i < tablero.length; i++) {
            tablero[i] = '~';
        }
        intentos = 0;
        colocarBarcos();
    }

    public void colocarBarcos() {

        Random random = new Random();
        int barcosColocados = 0;

        while (barcosColocados < BARCOS) {
            int pos = random.nextInt(TAM * TAM);

            if (tablero[pos] != 'B') {
                tablero[pos] = 'B';
                barcosColocados++;
            }
        }
        barcosRestantes = barcosColocados;
        System.out.println(DIVISOR);

        for (int i = 0; i < TAM; i++) {
            System.out.print("| ");

            for (int j = 0; j < TAM; j++) { // columnas
                int pos = i * TAM + j;

                System.out.print(tablero[pos]);

                System.out.print(" | ");
            }
            System.out.println();
            System.out.println(DIVISOR);
        }
    }

    public void ataque(int x, int y) {

        System.out.println("Disparo en: (" + x + ", " + y + ")");
        int pos = x * TAM + y;
        System.out.println(pos);

        if (tablero[pos] == 'X' || tablero[pos] == 'O') {
            System.out.println("Ya disparaste aqui");
            return;
        }

        if (tablero[pos] == 'B') {
            System.out.println("Tocado");
            tablero[pos] = 'X';
            barcosRestantes--;
        } else {
            System.out.println("Awa");
            tablero[pos] = 'O';
        }
        intentos++;
    }

    public boolean finJuego() {
        return barcosRestantes == 0;
    }

    public int getIntentos() {
        return intentos;
    }

    public void mostrar() {
        System.out.println(DIVISOR);

        for (int i = 0; i < TAM; i++) {
            System.out.print("| ");

            for (int j = 0; j < TAM; j++) { // columnas
                int pos = i * TAM + j;

                if (tablero[pos] == 'B'){
                    System.out.print('~');
                } else {
                    System.out.print(tablero[pos]);
                }
                System.out.print(" | ");
            }
            System.out.println();
            System.out.println(DIVISOR);
        }
    }
}


