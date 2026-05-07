package Ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	static Scanner entrada = new Scanner(System.in);
	static String frase;

	public static void main(String[] args) {

		System.out.println("Ingrese la frase que desea analizar: ");
		frase = entrada.nextLine().toLowerCase();

		int vocalesTotales = contarVocales(frase);

		System.out.println("La cantidad de vocales es: " + vocalesTotales);

	}

	private static int contarVocales(String frase) {
		int cantidadCaracteres = frase.length();
		int sumaVocales = 0;

		for (int i = 0; i < cantidadCaracteres; i++) {

			if (	frase.charAt(i) == 'a' || 
					frase.charAt(i) == 'e' || 
					frase.charAt(i) == 'i' || 
					frase.charAt(i) == 'o' ||
					frase.charAt(i) == 'u') {

				sumaVocales++;
			}

		}
		return sumaVocales;

	}
}