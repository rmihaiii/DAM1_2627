package funciones;

import java.util.Scanner;
import java.util.Random;

public class tres_en_raya {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int modo = 0;

		System.out.println("Selecciona el modo de juego:");
		System.out.println("1. Dos jugadores");
		System.out.println("2. Jugar contra la IA");

		modo = scan.nextInt();

		if (modo == 1) {
			jugar_dos_jugadores(scan);
		} else if (modo == 2) {
			jugar_ia(scan);
		} else {
			System.out.println("Introduce un valor valido");
		}

		scan.close();
	}

	public static void jugar_dos_jugadores(Scanner scan) {

		String[][] tablero = new String[3][3];

		String J1 = "X";
		String J2 = "O";

		int fila = 0;
		int columna = 0;
		int[] ganador = {0};

		boolean turno = true;
		boolean[] valido = {false};

		while (ganador[0] == 0) {

			if (turno == true) {
				System.out.println("Turno del jugador 1");
			} else {
				System.out.println("Turno del jugador 2");
			}

			System.out.println("Introduce una fila: (0-2)");
			fila = scan.nextInt();

			System.out.println("Introduce una columna: (0-2)");
			columna = scan.nextInt();

			movimiento_valido(tablero, fila, columna, valido);

			if (valido[0] == true) {

				if (turno == true) {
					tablero[fila][columna] = J1;
				} else {
					tablero[fila][columna] = J2;
				}

				for (int i = 0; i < tablero.length; i++) {
					for (int j = 0; j < tablero[i].length; j++) {
						System.out.print(tablero[i][j] + " ");
					}
					System.out.println();
				}

				comprobar_ganador(tablero, ganador);

				if (ganador[0] == 0) {
					turno = !turno;
				}

			} else {
				System.out.println("Posicion ocupada o no valida");
			}
		}
	}

	public static void jugar_ia(Scanner scan) {

		Random rand = new Random();

		String[][] tablero = new String[3][3];

		String J1 = "X";
		String IA = "O";

		int fila = 0;
		int columna = 0;
		int[] ganador = {0};

		boolean[] valido = {false};

		while (ganador[0] == 0) {

			System.out.println("Introduce una fila: (0-2)");
			fila = scan.nextInt();

			System.out.println("Introduce una columna: (0-2)");
			columna = scan.nextInt();

			movimiento_valido(tablero, fila, columna, valido);

			if (valido[0] == true) {

				tablero[fila][columna] = J1;

				for (int i = 0; i < tablero.length; i++) {
					for (int j = 0; j < tablero[i].length; j++) {
						System.out.print(tablero[i][j] + " ");
					}
					System.out.println();
				}

				comprobar_ganador(tablero, ganador);

				if (ganador[0] == 0) {

					fila = rand.nextInt(3);
					columna = rand.nextInt(3);

					movimiento_valido(tablero, fila, columna, valido);

					while (valido[0] == false) {

						fila = rand.nextInt(3);
						columna = rand.nextInt(3);

						movimiento_valido(tablero, fila, columna, valido);
					}

					tablero[fila][columna] = IA;

					System.out.println("La IA ha elegido: " + fila + ", " + columna);

					for (int i = 0; i < tablero.length; i++) {
						for (int j = 0; j < tablero[i].length; j++) {
							System.out.print(tablero[i][j] + " ");
						}
						System.out.println();
					}

					comprobar_ganador(tablero, ganador);
				}

			} else {
				System.out.println("Posicion ocupada o no valida");
			}
		}
	}

	public static void movimiento_valido(String[][] tablero, int fila, int columna, boolean[] valido) {

		valido[0] = false;

		if (fila >= 0 && fila <= 2 && columna >= 0 && columna <= 2) {

			if (tablero[fila][columna] == null) {
				valido[0] = true;
			}
		}
	}

	public static void comprobar_ganador(String[][] tablero, int[] ganador) {

		int contador = 0;

		for (int i = 0; i < tablero.length; i++) {

			for (int j = 0; j < tablero[i].length; j++) {

				if (tablero[i][j] != null) {
					contador++;
				}
			}
		}

		for (int i = 0; i < 3; i++) {

			if (tablero[i][0] != null && tablero[i][0].equals(tablero[i][1])
					&& tablero[i][0].equals(tablero[i][2])) {

				System.out.println("Ganador: " + tablero[i][0]);
				ganador[0] = 1;
			}

			if (tablero[0][i] != null && tablero[0][i].equals(tablero[1][i])
					&& tablero[0][i].equals(tablero[2][i])) {

				System.out.println("Ganador: " + tablero[0][i]);
				ganador[0] = 1;
			}
		}

		if (tablero[0][0] != null && tablero[0][0].equals(tablero[1][1])
				&& tablero[0][0].equals(tablero[2][2])) {

			System.out.println("Ganador: " + tablero[0][0]);
			ganador[0] = 1;
		}

		if (tablero[0][2] != null && tablero[0][2].equals(tablero[1][1])
				&& tablero[0][2].equals(tablero[2][0])) {

			System.out.println("Ganador: " + tablero[0][2]);
			ganador[0] = 1;
		}

		if (contador == 9 && ganador[0] == 0) {
			System.out.println("Empate");
			ganador[0] = 1;
		}
	}
}
