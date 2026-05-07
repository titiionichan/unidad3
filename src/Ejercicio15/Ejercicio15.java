package Ejercicio15;

import java.util.Scanner;

public class Ejercicio15 {
	
	static Scanner entrada = new Scanner(System.in);
	
	public static void main(String[] args) {

		System.out.println("------ GESTIÓN DE CALIFICACIONES ------");	
		float nota1 = ingresoNotas();
		float nota2 = ingresoNotas();
		float nota3 = ingresoNotas();

		float promedio = calculoPromedio (nota1, nota2, nota3);
		
		String apro_Desa = logica (promedio);
		
		muestraFinal (apro_Desa, promedio);
		
	}

	private static void muestraFinal(String apro_Desa, float promedio) {
		System.out.println("------ RESULTADOS ------");
		System.out.println("PROMEDIO: "+ promedio);
		System.out.println("ESTADO: "+ apro_Desa);

	}

	private static String logica(float promedio) {

	
		
		if (promedio >= 6) {
			
			boolean analisisAproDesa = true;
			
			return "APROBADO";
		}
		
		else {
			
			boolean analisisAproDesa = false;
			
			return "DESAPROBADO";
			
		}
		
	}

	private static float calculoPromedio(float nota1, float nota2, float nota3) {
		
		float promedioCalculado;

		float sumaNotas = nota1 + nota2 + nota3;
		promedioCalculado = sumaNotas / 3;

return promedioCalculado;		

	}

	private static float ingresoNotas() {
		
		float nota;
	
		
		System.out.println("Ingrese la nota: ");
		nota = entrada.nextFloat();
		while (nota < 0 || nota > 10) {
            System.err.println("Error: Nota no válida. Ingrese una nota entre 0-10:");
            nota = entrada.nextFloat();
        }
	
		
		return nota;
		
	}

}
