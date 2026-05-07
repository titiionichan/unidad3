package Ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

	static Scanner entrada = new Scanner(System.in);
	static int saldo = 1000;
	static int saldoActual = saldo;
	
	public static void main(String[] args) {

		menu();
		
	}

	private static void menu() {	
		int opcion;
		
		do{
		System.out.println("Elija una opcion: ");
		System.out.println("1. Ver saldo actual");
		System.out.println("2. Depositar dinero");
		System.out.println("3. Retirar dinero");
		System.out.println("4. Salir");

		opcion = entrada.nextInt();
		
		
		
		switch (opcion) {
		case 1:
			
			verSaldo();
			
			break;
			
		case 2:
			
			depositarDinero();
			
			break;
			
		case 3:
	
			retirarDinero();
			
			break;
			
		case 4:
				
			salir();
			
		break;
		
		default:
			
			System.out.println("Error!. Vuelva a elegir una opcion.");
			
			break;
		}
	}while (opcion != 4) ;
	}
	private static void salir() {

		System.out.println("Saliste. Gracias!!");
		
	}

	private static void retirarDinero() {

		int dineroRetirado;
		System.out.println("Ingrese el dinero que desea retirar: ");
		dineroRetirado = entrada.nextInt();
		while (dineroRetirado < 0) {
            System.err.println("Error: Monto no válido. Ingrese un valor mayor a 0:");
            dineroRetirado = entrada.nextInt();
        }
		while (dineroRetirado > saldoActual) {
			
			System.err.println("Error: Fondos insuficientes. Vuelva a ingresar el dinero que desea retirar:");
            dineroRetirado = entrada.nextInt();
			
		}
		saldoActual -= dineroRetirado;	
		
	}

	private static void depositarDinero() {
		
		int dineroDepositado;
		System.out.println("Ingrese el dinero que desea depositar: ");
		dineroDepositado = entrada.nextInt();
		while (dineroDepositado < 0) {
            System.err.println("Error: Monto no válido. Ingrese un valor mayor a 0:");
            dineroDepositado = entrada.nextInt();
        }
		saldoActual += dineroDepositado;
			
	}

	private static void verSaldo() {
		
		System.out.println("Saldo actual: $"+ saldoActual);
		
	}

}
