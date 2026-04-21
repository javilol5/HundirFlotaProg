package org.example;
import java.util.Random;

public class Main {

    static String tablero = "0000OOOO0000OOOO";

    public static void main (String [] args){

        Random random = new Random();
        int num = random.nextInt(16);
        tablero = tablero.substring(0, num) + "B" + tablero.substring(num + 1);

        System.out.println("+---+---+---+---+");
        System.out.println("| " + tablero.charAt(0) + " | " + tablero.charAt(1) + " | " + tablero.charAt(2) + " | " + tablero.charAt(3) + " |");
        System.out.println("+---+---+---+---+");
        System.out.println("| " + tablero.charAt(4) + " | " + tablero.charAt(5) + " | " + tablero.charAt(6) + " | " + tablero.charAt(7) + " |");
        System.out.println("+---+---+---+---+");
        System.out.println("| " + tablero.charAt(8) + " | " + tablero.charAt(9) + " | " + tablero.charAt(10) + " | " + tablero.charAt(11) + " |");
        System.out.println("+---+---+---+---+");
        System.out.println("| " + tablero.charAt(12) + " | " + tablero.charAt(13) + " | " + tablero.charAt(14) + " | " + tablero.charAt(15) + " |");
        System.out.println("+---+---+---+---+");

    }

}
