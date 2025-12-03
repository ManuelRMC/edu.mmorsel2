/**
 * @author Manuel Roberto
 * 03/12/2025
 */


package servicios;

import java.util.Scanner;
/**
 * Clase donde se realizan las opciones para conseguir el triángulo.
 */
public class operativaServicio {
	
	public Scanner sc = new Scanner(System.in);
	public int base = 0;
/**
 * Método que solicita al usuario el tamaño de la base
 *  y la guarda para su uso en la opción de dibujar el triángulo.
 */
	public void solicitarTamanoBase() {
		System.out.print("Introduce el tamaño de la base del triángulo: ");
		base = sc.nextInt();
		System.out.println("Base tomada.");
	} 
	/**
	 * Método que al ser seleccionado por el usuario dibuja el triángulo directamente
	 *  según el tamaño de la base guardada al usar la anterior opción.
	 */
	public void dibujarTriangulo() {
		if (base <=0) {
			System.out.println("Primero debe solicitar el tamaño de la base, debiendo ser un número válido.");
			return;
		}
		System.out.println("Dibujando triángulo con base " + base + ":");
		
		for (int i = 1; i <= base; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}