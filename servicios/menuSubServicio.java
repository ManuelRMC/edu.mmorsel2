/**
 * @author Manuel Roberto
 * 03/12/2025
 */


package servicios;


import java.util.Scanner;
/**
 * Clase donde implementamos el submenú; donde el usuario seleccionará la opción que busca.
 */
public class menuSubServicio implements menuServicio {
	
	public Scanner sc = new Scanner(System.in);
	public operativaServicio operativa = new operativaServicio();
	
	@Override
	public void mostrarMenu() {
		int opcion = -1;
		
		do {
			System.out.println("--- SUBMENÚ ---");
			System.out.println("1. Solicitar el tamaño de la base.");
			System.out.println("2. Dibujar un triángulo.");
			System.out.println("3. Volver al menú principal.");
			System.out.print("Seleccione una de las opciones: ");
			
			opcion = sc.nextInt();
/// Selección de opciones.
			switch (opcion) {
			case 1:
				operativa.solicitarTamanoBase();
				break;
			case 2:
				operativa.dibujarTriangulo();
				break;
			case 3:
				System.out.println("Volviendo al menú principal.");
				break;
			default:
				System.out.println("Por favor, seleccione una de las opciones puestas.");
			}
			/// Bucle para que se repita de forma cíclica.
		} while (opcion != 0);
	}
}