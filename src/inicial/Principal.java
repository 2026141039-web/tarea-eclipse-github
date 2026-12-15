package inicial;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int opcion = 0;

		do {
			System.out.println("\n--- SISTEMA DE GESTION DE NOTAS UNIVERSITARIAS ---");
			System.out.println("Estudiante: Daniela Alexandra Felix Puente");
			System.out.println("1. Calcular promedio de curso");
			System.out.println("2. Salir");
			System.out.print("Seleccione una opcion: ");
			opcion = entrada.nextInt();

			if (opcion == 1) {
				System.out.print("\nIngrese el nombre del curso: ");
				entrada.nextLine(); 
				String curso = entrada.nextLine();

				System.out.print("¿Cuantas notas desea ingresar? ");
				int cantidad = entrada.nextInt();

				double suma = 0;
				for (int i = 1; i <= cantidad; i++) {
					double nota;
					do {
						System.out.print("Ingrese la nota " + i + " (0 a 20): ");
						nota = entrada.nextDouble();
						if (nota < 0 || nota > 20) {
							System.out.println("Error: La nota debe estar entre 0 y 20.");
						}
					} while (nota < 0 || nota > 20);
					suma += nota;
				}

				double promedio = suma / cantidad;
				System.out.printf("\nResultado en %s: Promedio = %.2f -> ", curso, promedio);
				if (promedio >= 10.5) {
					System.out.println("APROBADO");
				} else {
					System.out.println("DESAPROBADO");
				}
			} else if (opcion != 2) {
				System.out.println("Opcion no valida. Intente nuevamente.");
			}

		} while (opcion != 2);

		System.out.println("Programa finalizado. Proyecto enlazado correctamente con GitHub.");
		entrada.close();
	}

}