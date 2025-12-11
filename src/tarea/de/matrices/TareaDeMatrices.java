/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.de.matrices;

import java.util.*;

/**
 *
 * @author JARET DOMINGUEZ
 */
public class TareaDeMatrices {
    static Scanner leer = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    
        int opcion;

        do {
            System.out.println("MENU");
            System.out.println("1. BATTLESHIP");
            System.out.println("2. BUSCAMINAS");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                jugarBattleship();
                    break;

                case 2:
                 
                
                    break;

                case 0:
                  
                    break;

                default:
                    System.out.println("Opcion invalida, intenta de nuevo.");
            }

            System.out.println(); 

        } while (opcion != 0);

        
    }
   public static void jugarBattleship() {

        int opcion;

        do {
            System.out.println("BATTLESHIP");
            System.out.println("1. Modo de un jugador");
            System.out.println("2. Modo de dos jugadores");
            System.out.println("0. Salir del juego");
            System.out.print("Elige una opción: ");
            opcion = leer.nextInt();

            switch(opcion) {
                case 1:
                    modoUnJugador();
                    break;
                case 2:
                    modoDosJugadores();
                    break;
                case 0:
                    System.out.println("Saliendo del juego...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while(opcion != 0);
    }
       public static String[][] crearTablero() {
        String[][] tablero = new String[5][5];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                tablero[i][j] = " ";
            }
        }
        return tablero;
    }
          public static void imprimirTablero(String[][] t) {
        System.out.println("    0 1 2 3 4");
        System.out.println("   ------------");

        for (int i = 0; i < t.length; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < t[0].length; j++) {
                if (t[i][j].equals("X")) {
                    System.out.print("X ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
 
}
