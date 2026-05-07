package Ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	static Scanner entrada = new Scanner(System.in); 
	
	public static void main(String[] args) {
		
		float numeroDecimal;
		System.out.println("Ingrese un numero con decimales: ");
		numeroDecimal = entrada.nextFloat();

		float numeroFinal = cambioNumDecimal(numeroDecimal);
		
		System.out.println("El numero final es: "+numeroFinal);
		
	}

	private static float cambioNumDecimal(float numeroDecimal) {
		
		int pasajeNumDec = (int) numeroDecimal;
		float resultado = numeroDecimal - pasajeNumDec;
		
		return resultado;
	}

	

}

