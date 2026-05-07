package Ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

	static Scanner entrada = new Scanner(System.in); 
	
	public static void main(String[] args) {

		double monto = montoIngresado();
		double descuento = 0.1;
		double montoDescontado = calculoDescuento ( monto,  descuento);
		sistemaCalculo(monto, montoDescontado);

	}

	private static void sistemaCalculo(double monto, double montoDescontado) {
		
		if (monto > 15000) {
			
			System.out.println("Se aplico un descuento del 10%. Precio total: $"+ montoDescontado);
		}
		
		else {
			
			System.out.println("El costo es menor a $15000, no se aplicara el descuento. Precio total: $"+ monto);
			
		}
				
	}

	private static double calculoDescuento (double monto, double descuento) {

		double costoDescontado = monto * descuento;
		double resultado = monto - costoDescontado;
		
		return resultado;
	}


	

	private static double montoIngresado() {

		double costo;
		System.out.println("------ SISTEMA DE DESCUENTOS ------");
		System.out.println("Ingrese el costo: ");
		costo = entrada.nextDouble();
		
		while (costo < 0) {
            System.err.println("Error: Costo no válido. Ingrese un valor mayor a 0:");
            costo = entrada.nextDouble();
        }

		return costo;
	}

}
