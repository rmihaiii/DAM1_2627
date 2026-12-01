package funciones;

public class test {

	public static void main(String[] args) {
		
		int[] tablero = { 1, 2, 3, 4, 5 };
		String palabra = "Robert";
		int edad = 18;
		
		decirHola(palabra, edad);
		imprimirTabla(tablero);
		
		tablero[0] = 30;
		decirHola(palabra, edad);
		
		imprimirTabla(tablero);
		
		System.out.println("\nFuncion terminada");
	}

 // public/private static tipo nombre_funcion (parametros) {
 // **CODIGO**
 //	}
					//parametros --> tipo nombre
	public static void imprimirTabla(int[] tabla) {

		for (int i = 0; i < tabla.length; i++) {
			System.out.println("Numero "+tabla[i]);
		}

	}

	public static void decirHola(String nombre, int años) {
		
		System.out.println("Hola "+nombre);
		
		System.out.println("Edad: "+años);
		
	}
	
}