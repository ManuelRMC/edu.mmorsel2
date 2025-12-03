/**
 * @author Manuel Roberto
 * 03/12/2025
 */


package controladores;

import servicios.menuPrincipalServicio;

/**
 * Clase inicio con el que iniciamos la aplicación y método main donde se usa el resto de métodos.
 */

public class Inicio {

    public static void main(String[] args) {
        menuPrincipalServicio menu = new menuPrincipalServicio();
        menu.mostrarMenu(); 
    }
}


