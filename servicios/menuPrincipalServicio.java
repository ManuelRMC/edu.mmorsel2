/**
 * @author Manuel Roberto
 * 03/12/2025
 */


package servicios;

import java.util.Scanner;

/**
 * Clase desde donde implementamos el menú principal; donde el usuario selecciona las opciones del menú.
 */
public class menuPrincipalServicio implements menuServicio {
	
	public Scanner sc = new Scanner(System.in);
	public menuSubServicio menuSub = new menuSubServicio();
	
	@Override
	public void mostrarMenu() {
		int opcion = -1;
		
		do {
			System.out.println("--- MENÚ PRINCIPAL ---");
			System.out.println("1. Abrir submenú.");
			System.out.println("2. Cerrar menú.");
			System.out.print("Seleccione una de las opciones: ");
					
					opcion = sc.nextInt();
/// Selección de opciones.
					switch (opcion) {
					case 1:
						menuSub.mostrarMenu();
						break;
					case 2:
						System.out.println("Cerrando el menú principal.");
						break;
						default:
							System.out.println("Por favor, seleccione una de las opciones puestas.");
							
					}
					/// Bucle para que se repita de forma cíclica.
		} while (opcion != 0);
	}
	
}