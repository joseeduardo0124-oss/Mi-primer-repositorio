package estadio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		estadio a1 = new estadio("pachuca", "Pachuca", 8, "Tuzo");
		estadio a2 = new estadio("Tigres", "Nuevo leon",8, "Tigre");
		estadio a3 = new estadio("Pumas", "cdmx", 7, "Puma");
		estadio a4 = new estadio("Xolos", "Tijuana", 1, "Xoloitzcuintle");
		estadio a5 = new estadio("Santos", "Torreon",6, "Guerrero");
		estadio a6 = new estadio("Toluca", "Toluca",11, "Diablo");
		//Objetivo auxiliar
		estadio auAux = null;
		
		//declaracionde una lista 
		List<estadio> lista = new ArrayList<estadio>();
		 
		//agregar los objetivos void la lista 
		
		lista.add(a1);
		lista.add(a2);
		lista.add(a3);
		lista.add(a4);
		lista.add(a5);
		lista.add(a6);
		
		
		/*
		// mostrar loque esta en la lista 
		System.out.println(lista);
		// buscar elementoespecifico 
		auAux= lista.get(1);
		System.out.println("Elemento encontrado" + auAux);
		
		// editar
		auAux = lista.get(2);
		auAux.setmascota("Jaguar");
		auAux.setcapeonatos(3);
		System.out.println("Elemento editado" + auAux);
		// eliminar elemanto de la lista 
		lista.remove(3);
		System.out.println("lista actualizada/n" + lista);
		//encontrar elemtos de lalista 
		System.out.println("exixten"+ lista.size()+"estadios en la lista ");
		//Eliminar todo 
		lista.clear();
		//validarsisi esta vacia
		if(lista.isEmpty()) {
			System.out.println(lista);
			}
		 */
	//crear un menu interactivo que me ayudara a modificar la lista desde consola 
	
			Scanner scan = null; // se utiliza para leer la entrada de un usuario 
			int menuPrincipal=0, menuEditar=0, indice=0;
	//los menus son variables que almacenaran opciones e indice va a simular el indice de un objeto 
			
			
			//variable locales 
			String equipo, ciudad, mascota;
			int campeonatos;
			
			/*Uso del ciclo Do-While: en java es una estructura que permite ejecutar un bloque de codigo al menos
			 * una vez y este continua su ejecucion hasta cumplir la condicion*/
			
			do {
				System.out.println("----Menu----");
				System.out.println("1.- AGREGAR");
				System.out.println("2.- MOSTRAR LA LISTA");
				System.out.println("3.- EDITAR");
				System.out.println("4.- BUSCAR UN ELMENTO");
				System.out.println("5.- ELIMINAR");
				System.out.println("6.- CONTAR");
				System.out.println("7.- SALIR");
				System.out.println("ELIGE UNA OPCION DENTRO DEL MENU");
				scan = new Scanner(System.in);
				menuPrincipal = scan.nextInt();
				
				
				/*Metodo Switch o case: Es una estrctura de constrol de flujo que nos permite ejecutar diferentes
				 * bloques de codigo basado en el valor de una expresion, tambien conocidos como metodo case
				 * porque denontro del switch se utilizan difenrete case paa menjar los difenrtes casos de una
				 * expresion
				 * */
				switch(menuPrincipal) {
				case 1: 
					System.out.println("1.- Agrega un nuevo estadios");
					System.out.println("Escribe el nombre del equipo");
					scan = new Scanner(System.in);
					equipo = scan.nextLine();
					
					System.out.println("Escribe la cuidad del equipo");
					scan = new Scanner(System.in);
					ciudad = scan.nextLine();
					
					System.out.println("Escribe los campeonatos del equipo");
					scan = new Scanner(System.in);
					campeonatos = scan.nextInt();
					
					System.out.println("Escribe el tipo de mascota del equio");
					scan = new Scanner(System.in);
					mascota = scan.nextLine();
					
					//instanciar 
					auAux = new estadio(equipo, ciudad, campeonatos, mascota);
					//guardar en la lista 
					lista.add(auAux);
					System.out.println("El registro se guardo con existo");
					break; //rompe el case de ese momento y romper el flujo y regresar automaticamente al menu
				case 2: 
					System.out.println("2.- Mostrar la lista");
					System.out.println(lista);
					break;
				case 3: 
					System.out.println("3.- Editar");
					System.out.println("Ingresa el indice para editar");
					scan = new Scanner(System.in);
					indice = scan.nextInt();
					
					auAux = lista.get(indice);
					do {
						System.out.println("1.- Editar equipo");
						System.out.println("2.- Editar ciudad");
						System.out.println("3.- Editar campeonatos");
						System.out.println("4.- Editar mascota");
						System.out.println("5.- Regresar el menu principal");
						System.out.println("Elige una opcion valida en el menu");
						scan = new Scanner(System.in);
						menuEditar = scan.nextInt();
						
						switch(menuEditar) {
						case 1:
							System.out.println("Escribe el nuevo equipo");
							scan = new Scanner(System.in);
							equipo = scan.nextLine();
							auAux.setEquipo(equipo);
							System.out.println("Se edito correctamente");
							break;
						case 2: 
							System.out.println("Escribe la cidad");
							scan = new Scanner(System.in);
							ciudad = scan.nextLine();
							auAux.setciudad(ciudad);
							System.out.println("Se edito correctamente");
							break;
						case 3:
							System.out.println("Escribe el numero de campeonatos");
							scan = new Scanner(System.in);
							campeonatos = scan.nextInt();
							auAux.setcapeonatos(campeonatos);
							System.out.println("Se edito correctamente");
							break;
						case 4:
							System.out.println("Escribe el nuevo tipo de mascota");
							scan = new Scanner(System.in);
							mascota = scan.nextLine();
							auAux.setmascota(mascota);
							break;
						case 5:
							System.out.println("Regresando al menu principal");
							break;
							default: 
								System.out.println("Indice fuera de ramga, intenta con un dentro del menu");
								break;
						}// cierra el switch de editar
						
					}while(menuEditar != 5); //cierra el do de editar
					break;// cierra el case de editar 
				case 4:
					System.out.println("4.-Buscar un elemento");
					System.out.println("Indica el indice para mostras la informacion");
					scan = new Scanner(System.in);
					indice = scan.nextInt();
					auAux = lista.get(indice);
					System.out.println("Esta es la infromacion complemnta: \n" + auAux);
					break;
				case 5:
					System.out.println("5.- Eliminar");
					System.out.println("Indique el indice que desee eliminar");
					scan = new Scanner(System.in);
					indice = scan.nextInt();
					lista.remove(indice);
					System.out.println("Elemento eliminado\n Lista Actualizada\n"+lista);
					break;
				case 6:
					System.out.println("6.- Contar");
					System.out.println("Existen " + lista.size() + " Estadios registrados");
					break;
				case 7: 
					System.out.println("Saliendo del menu, vuelve pronto");
					break;
					default:
						System.out.println("Indice fuera de rango, inetena con uno dentro del menu");
						break;
				}
				
			}while(menuPrincipal != 7);
}
}

		
		
		
			
             

