package funciones;

import java.util.Scanner;

public class vocal_o_no {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Introduce tu nombre:");
		String nombre = scan.nextLine();
		char letra = nombre.charAt(0);

		funcion(letra);
	}

	public static void funcion(char letra) {

		if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
			System.out.println("La letra si que es vocal. ");
		} else {
			System.out.println("La letra no es vocal");
		}

	}

}