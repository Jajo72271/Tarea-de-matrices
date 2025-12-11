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
    static Random random = new Random();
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
                 BuscaMinas();
                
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
                    System.out.println("Saliendo del juego");
                    break;
                default:
                    System.out.println("Opcion invalida");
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
          public static void imprimirTablero(String[][] tablero) {
        System.out.println("    0 1 2 3 4");
        System.out.println("   ------------");

        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j].equals("X")) {
                    System.out.print("X ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
   public static void colocarBarcosLargos(String[][] t) {

        colocarBarco(t, 2);
        colocarBarco(t, 3); 
    }

    public static void colocarBarco(String[][] tablero, int tam) {
        boolean colocado = false;

        while (!colocado) {

            int filabarco = (int)(Math.random() * 5);
            int columnabarco = (int)(Math.random() * 5);
            boolean horizontal = Math.random() < 0.5;

            if (horizontal) {
                if (columnabarco + tam <= 5) {
                    boolean libre = true;
                    for (int i = 0; i < tam; i++) {
                        if (!tablero[filabarco][columnabarco + i].equals(" ")) libre = false;
                    }
                    if (libre) {
                        for (int i = 0; i < tam; i++) {
                            tablero[filabarco][columnabarco + i] = "*";
                        }
                        colocado = true;
                    }
                }
            } else { 
                if (filabarco + tam <= 5) {
                    boolean libre = true;
                    for (int i = 0; i < tam; i++) {
                        if (!tablero[filabarco + i][columnabarco].equals(" ")) libre = false;
                    }
                    if (libre) {
                        for (int i = 0; i < tam; i++) {
                            tablero[filabarco + i][columnabarco] = "*";
                        }
                        colocado = true;
                    }
                }
            }
        }
    }

           public static void modoUnJugador() {

        System.out.println("MODO UN JUGADOR");

        String[][] tablero = crearTablero();
        colocarBarcosLargos(tablero);

        int golpes = 0;
        int meta = 5; 
        while (golpes < meta) {

            imprimirTablero(tablero);

            System.out.print("Fila: ");
            int Fila = leer.nextInt();
            System.out.print("Columna: ");
            int Columna = leer.nextInt();

            if (Fila < 0 || Fila >= 5 || Columna < 0 || Columna >= 5) {
                System.out.println("Coordenada invalida.");
                continue;
            }

            if (tablero[Fila][Columna].equals("*")) {
                System.out.println("Le has dado a un barcoooooo");
                tablero[Fila][Columna] = "X";
                golpes++;
            } else if (tablero[Fila][Columna].equals("X")) {
                System.out.println("Ya atacaste aqui");
            } else {
                System.out.println("Bomba al agua!");
                tablero[Fila][Columna] = "X";
            }
            System.out.println();
        }

        System.out.println("Hundiste todos los barcos. Ganaste");
    }
           public static void modoDosJugadores() {

        System.out.println("MODO DOS JUGADORES ");

        String[][] tableroA = crearTablero();
        String[][] tableroB = crearTablero();

        colocarBarcosLargos(tableroA);
        colocarBarcosLargos(tableroB);

        int golpesA = 0;
        int golpesB = 0;
        int meta = 5;

        int turno = 1;

        while (golpesA < meta && golpesB < meta) {

            System.out.println("Turno del jugador " + turno);

            if (turno == 1)
                imprimirTablero(tableroB);
            else
                imprimirTablero(tableroA);

            System.out.print("Fila: ");
            int filas = leer.nextInt();
            System.out.print("Columna: ");
            int columnas = leer.nextInt();

            if (filas < 0 || filas >= 5 || columnas < 0 || columnas >= 5) {
                System.out.println("Coordenada invalida");
                continue;
            }

            if (turno == 1) {
                if (tableroB[filas][columnas].equals("*")) {
                    System.out.println("Le has dado a un barcoooooo");
                    tableroB[filas][columnas] = "X";
                    golpesA++;
                } else {
                    System.out.println("Bomba al agua");
                    tableroB[filas][columnas] = "X";
                }
                turno = 2;
            } else {
                if (tableroA[filas][columnas].equals("*")) {
                    System.out.println("Le has dado a un barcoooooo");
                    tableroA[filas][columnas] = "X";
                    golpesB++;
                } else {
                    System.out.println("Bomba al agua");
                    tableroA[filas][columnas] = "X";
                }
                turno = 1;
            }
        }

        if (golpesA == meta) {
            System.out.println("Jugador 1 gana");
        } else {
            System.out.println("Jugador 2 gana");
        }
    }

    public static void BuscaMinas() {
        int opcion;
        do {
            System.out.println("Buscaminas");
            System.out.println("1) Jugar");
            System.out.println("2) Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                    InicioDeBM();
                    break;
                case 0:
                    System.out.println("Ha salido");
                    break;
                default:
                    System.out.println("Opción invalida, intente de nuevo");
            }
        } while (opcion != 0);
    }

    public static void InicioDeBM() {
        int filas = 6;
        int cols = 6;
        int cantidadBombas = 5;

        char[][] tablero = new char[filas][cols];
        boolean[][] bombas = new boolean[filas][cols];

        inicializarTablero(tablero);
        colocarBombas(bombas, cantidadBombas);

        System.out.println("Seleccione modo: 1) Silencioso 2) Simple");
        int modo = leer.nextInt();

        boolean juegoTerminado = false;
        while (!juegoTerminado) {
            mostrarTablero(tablero, bombas, modo);
            int[] coords = leerCoordenadas(filas, cols, tablero);
            juegoTerminado = verificarCasilla(coords[0], coords[1], tablero, bombas);
        }

        System.out.println("Tablero final:");
        mostrarTablero(tablero, bombas, 2); // mostrar todas las bombas
    }

    public static void inicializarTablero(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = ' ';
            }
        }
    }

    public static void colocarBombas(boolean[][] bombas, int cantidad) {
        int colocadas = 0;
        while (colocadas < cantidad) {
            int filas = random.nextInt(bombas.length);
            int columnas = random.nextInt(bombas[0].length);
            if (!bombas[filas][columnas]) {
                bombas[filas][columnas] = true;
                colocadas++;
            }
        }
    }

    public static void mostrarTablero(char[][] tablero, boolean[][] bombas, int modo) {
        int filas = tablero.length;
        int cols = tablero[0].length;
        System.out.print("    ");
        for (int j = 0; j < cols; j++) {
            System.out.print(j + "   ");
        }
        System.out.println();
        System.out.print("  +");
        for (int j = 0; j < cols; j++) {
            System.out.print("---+");
        }
        System.out.println();
        for (int i = 0; i < filas; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < cols; j++) {
                char columnas;
                if (tablero[i][j] == 'X') {
                    columnas = 'X';
                } else if (modo == 2 && bombas[i][j]) {
                    columnas = '*';
                } else {
                    columnas = ' ';
                }
                System.out.print(" " + columnas + " |");
            }
            System.out.println();
            System.out.print("  +");
            for (int j = 0; j < cols; j++) {
                System.out.print("---+");
            }
            System.out.println();
        }

    }

    public static int[] leerCoordenadas(int filas, int cols, char[][] tablero) {
        int fila, columna;
        while (true) {
            System.out.print("Ingrese fila (0-" + (filas - 1) + "): ");
            fila = leer.nextInt();
            System.out.print("Ingrese columna (0-" + (cols - 1) + "): ");
            columna = leer.nextInt();

            if (fila < 0 || fila >= filas || columna < 0 || columna >= cols) {
                System.out.println("Coordenadas inválidas, intente de nuevo.");
            } else if (tablero[fila][columna] == 'X') {
                System.out.println("Ya seleccionaste esa casilla, elige otra.");
            } else {
                break;
            }
        }
        return new int[]{fila, columna};
    }

    public static boolean verificarCasilla(int fila, int col, char[][] tablero, boolean[][] bombas) {
        if (bombas[fila][col]) {
            System.out.println("BOOM! Caiste en una bomba.");
            tablero[fila][col] = 'X';
            return true;
        } else {
            System.out.println("Uff, no era una bomba.");
            tablero[fila][col] = 'X';
            return false;
        }
    }

}
