package funciones;

import java.util.Scanner;
import java.util.Random;

public class piedra_papel_tijeras {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int modo = 0;

		System.out.println("Quieres jugar contra otra persona (1) o contra la IA (2)?");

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

		int jugador1 = 0;
		int jugador2 = 0;
		boolean valido1 = false;
		boolean valido2 = false;

		System.out.println("Turno del jugador 1");
		System.out.println("1. Piedra");
		System.out.println("2. Papel");
		System.out.println("3. Tijeras");
		jugador1 = scan.nextInt();

		System.out.println("Turno del jugador 2");
		System.out.println("1. Piedra");
		System.out.println("2. Papel");
		System.out.println("3. Tijeras");
		jugador2 = scan.nextInt();

		movimiento_valido(jugador1, valido1);
		movimiento_valido(jugador2, valido2);

		if (jugador1 >= 1 && jugador1 <= 3 && jugador2 >= 1 && jugador2 <= 3) {
			comprobar_ganador(jugador1, jugador2);
		} else {
			System.out.println("Uno de los movimientos no es valido");
		}
	}

	public static void jugar_ia(Scanner scan) {

		Random rand = new Random();

		int jugador = 0;
		int ia = 0;
		boolean valido = false;

		System.out.println("Selecciona tu movimiento:");
		System.out.println("1. Piedra");
		System.out.println("2. Papel");
		System.out.println("3. Tijeras");
		jugador = scan.nextInt();

		movimiento_valido(jugador, valido);

		if (jugador >= 1 && jugador <= 3) {

			ia = rand.nextInt(3) + 1;

			System.out.println("La IA ha elegido: " + ia);

			comprobar_ganador(jugador, ia);

		} else {
			System.out.println("Movimiento no valido");
		}
	}

	public static void movimiento_valido(int movimiento, boolean valido) {

		if (movimiento == 1 || movimiento == 2 || movimiento == 3) {
			valido = true;
		} else {
			valido = false;
		}
	}

	public static void comprobar_ganador(int jugador1, int jugador2) {

		if (jugador1 == jugador2) {
			System.out.println("Empate");
		} else if (jugador1 == 1 && jugador2 == 3) {
			System.out.println("Gana el jugador 1");
		} else if (jugador1 == 2 && jugador2 == 1) {
			System.out.println("Gana el jugador 1");
		} else if (jugador1 == 3 && jugador2 == 2) {
			System.out.println("Gana el jugador 1");
		} else {
			System.out.println("Gana el jugador 2");
		}
	}
}
