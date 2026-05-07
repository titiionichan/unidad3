package Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

	static Scanner entrada = new Scanner(System.in);
	static int opcion;
	static int puntajeIngresado;
	static int puntajeMax = 0;

	public static void main(String[] args) {

		do {

			mostrarMenu();
			
			switch (opcion) {

			case 1:

				registrarPuntaje();
				validarIngreso();

				break;

			case 2:

				mostrarMejorPuntaje();

				break;

			case 3:

				salir();

				break;

			default:
				System.out.println("Opcion incorrecta");

				break;

			}

		} while (opcion != 3);
	}

	private static void mostrarMenu() {

		System.out.println("Eliga una opcion.");

		System.out.println("1. Registrar puntaje");

		System.out.println("2. Mostar mejor puntaje");

		System.out.println("3. Salir");

		opcion = entrada.nextInt();

	}

	private static void registrarPuntaje() {

		System.out.println("Ingrese su puntaje: ");
		puntajeIngresado = entrada.nextInt();
		 while (puntajeIngresado < 0 || puntajeIngresado > 500) {
	            System.err.println("Error: Puntaje no válido. Ingrese un puntaje entre el 0 y el 500:");
	            puntajeIngresado = entrada.nextInt();
	        }


	}

	private static void validarIngreso() {

		if (puntajeIngresado > puntajeMax) {

			puntajeMax = puntajeIngresado;

		}

	}

	private static void mostrarMejorPuntaje() {
		System.out.println("El mejor puntaje es: " + puntajeMax);

	}

	private static void salir() {
		System.out.println("Saliste del menu.");

	}
}