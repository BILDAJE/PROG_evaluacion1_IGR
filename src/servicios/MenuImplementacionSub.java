package servicios;

import controladores.Inicio;

/**
 * Clase que contiene los métodos para gestionar el Sub Menú
 * @author ILDE
 */

public class MenuImplementacionSub  {
	
	/**
	 * Mostrará las opciones del menú por consola
	 * @author ILDE
	 */
	
	public void mostrarMenu() {
		
		System.out.println("\\\\\\\\\\MENÚ 2//////////");
		System.out.println("0. Volver al Menú Principal");
		System.out.println("1. Solicitar tamaño de la base");
		System.out.println("2. Dibujar triángulo");
		System.out.println("\\\\\\\\\\//////////");
	}

	/**
	 * Solicita la opción elegida  y la pasa al controlador.
	 * @return La opción seleccionada (byte)
	 */
	
	public byte seleccionarOpcion() {
		
		byte opcionUsuario;
		System.out.println("Elija una opción");
		opcionUsuario = Inicio.sc.nextByte();
		return opcionUsuario;
	}
}
