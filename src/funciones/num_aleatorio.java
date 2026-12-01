package funciones;

import java.util.Scanner;
import java.util.Random;

public class num_aleatorio {

	public static void main(String[] args) {

		Random rand = new Random();
		Scanner scan = new Scanner(System.in);
		Scanner scan_s = new Scanner(System.in);

		int upperbound = 26;
		int int_random = rand.nextInt(upperbound);

		int nivel = 0;
		int respuesta = 0;
		int intentos_restantes = 0;

		String jugar_con_intentos = "";

		System.out.println("Quieres jugar con intentos? (si/no)");
		jugar_con_intentos = scan_s.nextLine();

		if (jugar_con_intentos.toUpperCase().equals("SI")) {
			jugar_intentos_si(nivel, scan, intentos_restantes, respuesta, int_random);
		} else if (jugar_con_intentos.toUpperCase().equals("NO")) {
			jugar_intentos_no(respuesta, scan, int_random);
		} else {
			System.out.println("Introduce un valor valido, vuelve a ejecutar el codigo.");
		}

		scan.close();
	}

	public static void jugar_intentos_si(int nivel, Scanner scan, int intentos_restantes, int respuesta,
			int int_random) {
		System.out.println("Introduce la dificultad del juego (1-3)");
		nivel = scan.nextInt();
		if (nivel == 1) {
			intentos_restantes = 4;

			System.out.println("Nivel facil seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			num_correcto(intentos_restantes, respuesta, int_random, scan);
		}

		if (nivel == 2) {
			intentos_restantes = 3;

			System.out.println("Nivel medio seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			num_correcto(intentos_restantes, respuesta, int_random, scan);
		}

		if (nivel == 3) {
			intentos_restantes = 2;

			System.out.println("Nivel difícil seleccionado");
			System.out.println("Introduce un número (0-25)");
			respuesta = scan.nextInt();

			num_correcto(intentos_restantes, respuesta, int_random, scan);
		}

		if (intentos_restantes == 0) {
			System.out.println("Te has quedado sin intentos, has perdido");
		}
	}

	public static void jugar_intentos_no(int respuesta, Scanner scan, int int_random) {

		System.out.println("Nivel sin intentos seleccionado");
		System.out.println("Introduce un número (0-25)");
		respuesta = scan.nextInt();

		
		num_correcto_sin_intentos(respuesta, int_random, scan);

	}

	public static void num_correcto(int intentos_restantes, int respuesta, int int_random, Scanner scan) {
		while (intentos_restantes > 0) {
			System.out.println("Intentos restantes: " + intentos_restantes);
			if (respuesta > int_random) {
				System.out.println("el número es mas pequeño que " + respuesta);
				respuesta = scan.nextInt();
				intentos_restantes--;
			} else if (respuesta < int_random) {
				System.out.println("el número es mas grande que " + respuesta);
				respuesta = scan.nextInt();
				intentos_restantes--;
			} else if (respuesta == int_random) {
				System.out.println("Felicidades, has ganado!");
				intentos_restantes = -1;
			}

			if (intentos_restantes == 0) {
				System.out.println("Te has quedado sin intentos, has perdido");
			}

		}
	}
	
	public static void num_correcto_sin_intentos(int respuesta, int int_random, Scanner scan) {
		int temp = 0;

		while (temp == 0) {

			if (respuesta > int_random) {
				System.out.println("el número es mas pequeño que " + respuesta);
				respuesta = scan.nextInt();
			} else if (respuesta < int_random) {
				System.out.println("el número es mas grande que " + respuesta);
				respuesta = scan.nextInt();
			} else if (respuesta == int_random) {
				System.out.println("Felicidades, has ganado!");
				temp++;
			}

		}
	}
}

