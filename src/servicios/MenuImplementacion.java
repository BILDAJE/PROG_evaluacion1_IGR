package servicios;

import controladores.Inicio;

/**
 * Clase que contiene los métodos para gestionar el menú principal
 * @author ILDE
 */
public class MenuImplementacion {

	/**
	 * Mostrará las opciones del menú por consola
	 * @author ILDE
	 */
	public void mostrarMenu() {
		
		System.out.println("\\\\\\MENÚ PRINCIPAL//////");
		System.out.println("0. Cerrar menú");
		System.out.println("1. Abrir submenú");
		System.out.println("\\\\\\\\\\//////////");
	
	}
	
	/**
	 * Solicita la opción elegida y la pasa al controlador.
	 * @return La opción seleccionada (byte)
	 */
	public byte solicitarOpcion() {
		
		byte opcionUsuario;
		System.out.println("Elija una opción: ");
		opcionUsuario = Inicio.sc.nextByte();
		return opcionUsuario;
		
	}
	
}