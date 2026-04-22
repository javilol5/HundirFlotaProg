package org.example;
import java.util.Random;

public class Tablero {


    static String tablero = "~~~~~~~~~~~~~~~~";  //reacer usando arrays
    static String tableroInicial = "~~~~~~~~~~~~~~~~";
    static String DIVISOR = "+---+---+---+---+";
    static int BARCOS = 3;
    static int BARCOSRESTANTES = BARCOS;

    public Tablero() {
    }

    public static void main (String [] args){

        Random random = new Random();

        int barcosColocados = 0;


        while (barcosColocados < BARCOS) {
            int num = random.nextInt(16);

            if (tableroInicial.charAt(num) != 'B') {
                tableroInicial = tableroInicial.substring(0, num) + "B" + tableroInicial.substring(num + 1);
                barcosColocados++;
            }
        }



        String salida =
                DIVISOR + "\n" +
                "| " + tablero.charAt(0) + " | " + tablero.charAt(1) + " | " + tablero.charAt(2) + " | " + tablero.charAt(3) + " |\n" +
                DIVISOR + "\n" +
                "| " + tablero.charAt(4) + " | " + tablero.charAt(5) + " | " + tablero.charAt(6) + " | " + tablero.charAt(7) + " |\n" +
                DIVISOR + "\n" +
                "| " + tablero.charAt(8) + " | " + tablero.charAt(9) + " | " + tablero.charAt(10) + " | " + tablero.charAt(11) + " |\n" +
                DIVISOR + "\n" +
                "| " + tablero.charAt(12) + " | " + tablero.charAt(13) + " | " + tablero.charAt(14) + " | " + tablero.charAt(15) + " |\n" +
                DIVISOR;
        System.out.println(salida);

    }

    public void ataque(int x, int y) {
        System.out.println("Disparo en: (" + x + ", " + y + ")");
        int pos = x*4+y-4;
        System.out.println(pos);

        if (tablero.charAt(pos) == '~'){
            System.out.println("Awa");
            tablero = tablero.substring(0, pos) + "X" + tablero.substring(pos + 1);
        }
        if (tablero.charAt(pos) == 'B'){
            System.out.println("Tocado");
            tablero = tablero.substring(0, pos) + "✔" + tablero.substring(pos + 1);
            BARCOSRESTANTES = BARCOSRESTANTES - 1;
        }
        if (tablero.charAt(pos) == 'X'){
            System.out.println("Ya atacado");
        }


    }

    public String inicial() {
        String inicial =
                DIVISOR + "\n" +
                        "| " + tablero.charAt(0) + " | " + tablero.charAt(1) + " | " + tablero.charAt(2) + " | " + tablero.charAt(3) + " |\n" +
                        DIVISOR + "\n" +
                        "| " + tablero.charAt(4) + " | " + tablero.charAt(5) + " | " + tablero.charAt(6) + " | " + tablero.charAt(7) + " |\n" +
                        DIVISOR + "\n" +
                        "| " + tablero.charAt(8) + " | " + tablero.charAt(9) + " | " + tablero.charAt(10) + " | " + tablero.charAt(11) + " |\n" +
                        DIVISOR + "\n" +
                        "| " + tablero.charAt(12) + " | " + tablero.charAt(13) + " | " + tablero.charAt(14) + " | " + tablero.charAt(15) + " |\n" +
                        DIVISOR;
        System.out.println(inicial);
        return inicial;
    }

}
