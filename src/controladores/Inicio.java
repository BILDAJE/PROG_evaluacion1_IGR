package controladores;

import java.util.Scanner;

import servicios.MenuImplementacion;
import servicios.MenuImplementacionSub;


/**
 * Clase controladora de la aplicación
 * @author ILDE
 */
public class Inicio {

	public static Scanner sc = new Scanner(System.in);	
	
	/**
	 * Acceso a la aplicación
	 * @param args configuración del método main
	 * @author ILDE
	 */
	public static void main(String[] args) {
		
		MenuImplementacion mi = new MenuImplementacion();
		MenuImplementacionSub mis = new MenuImplementacionSub();
		
		boolean esCerrado = false;
		byte opcion;
		
		boolean esCerradoSub = false;
		byte opcionSub;
		
		do {
			
			mi.mostrarMenu();
			opcion = mi.solicitarOpcion();
			
			switch(opcion) {
			case 0:
				System.out.println("El Menú se cerrará a continuación.");
				esCerrado = true;
				break;
			case 1:	
				
				do {
					esCerradoSub = false;					
					
					mis.mostrarMenu();
					opcionSub = mis.seleccionarOpcion();
					
					switch(opcionSub) {
					case 0:
						esCerradoSub = true;
						break;
					case 1:
						break;
					default:
						System.out.println("Opción no valida.");
					}
				}while(!esCerradoSub);
				
			
				break;
			case 2:			
				break;
			default:
				System.out.println("Opción no valida.");
				break; 
			}
			
		}while(!esCerrado);
		
		sc.close();
	}
}
