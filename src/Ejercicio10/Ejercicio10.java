package Ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	static Scanner entrada = new Scanner(System.in);

	
	
	public static void main(String[] args) {

		pedirDatos();

		
	}



	private static void pedirDatos() {

		String nombre;
		double precio;
		
		System.out.println("------ TIENDA DE ROPA ------");
		
		System.out.println("Ingrese el nombre del producto: ");
		nombre = entrada.nextLine();
		
		while (nombre.isBlank()) {
            System.err.println("Error: El nombre no puede quedar vacío. Inténtelo de nuevo:");
            nombre = entrada.nextLine();
        }
		
		System.out.println("Ingrese el precio de este producto: ");
		precio = entrada.nextDouble();
		
		while (precio < 0) {
            System.err.println("Error: Precio no válido. Ingrese un valor mayor a 0:");
            precio = entrada.nextDouble();
        }

		
		imprimirEtiqueta(nombre, precio);
		
		
	}



	private static void imprimirEtiqueta(String nombre, double precio) {

		System.out.println("------ TICKET ------");
		System.out.println("- PRODUCTO: "+nombre);
		System.out.println("- PRECIO: $"+precio);

	}

}
