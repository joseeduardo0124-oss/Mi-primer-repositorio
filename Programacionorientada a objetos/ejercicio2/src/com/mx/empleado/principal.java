package com.mx.empleado;

import java.util.InputMismatchException;
import java.util.Scanner;

public class principal {
	/**
	 * @param args
	 */
	public static void main(String args[] ) {
		//instanciar objeto
		empleado emp1 = new empleado(" David", " Gonzales ", " Jimenez", 8527418754L, 58, 6500.13);
		empleado emp2 = new empleado(" Jose", " Anaya ", " Sanchez", 7714043645L, 23, 15000);
		empleado emp3 = new empleado(" Daniel", " Cabrera ", " Martinez", 7416043645L, 18, 1000);		
		empleado emp4 = new empleado(" Fernado", " Licona ", " Pacheco", 6712243647L, 28, 100000);
		empleado emp5 = new empleado(" lourdes", " Sanchez ", " Lechuga ", 7712002057L, 23, 15000);
		empleado emp6 = new empleado(" Daniel", " Cabrera ", " Martinez", 7785053744L, 18, 1000);		
		empleado emp7 = new empleado(" Fernado", " Licona ", " Pacheco", 922231641L, 28, 100000);
		
		
		
		
		//
				empleado empAux = null;
				// instanciar
				implementacion imp = new implementacion();
				
				//alamcenartodoslosobjetosenlalista 
				imp.create(1, emp1);
				imp.create(2, emp2);
				imp.create(3, emp3);
				imp.create(4, emp4);
				imp.create(5, emp5);
				imp.create(6, emp6);
				imp.create(7, emp7);
				
//				// mostrar
//				imp.read();
//				//buscar
//				empAux = imp.buscar(1);
//				System.out.println("Elemento encontrado:" + empAux);
//				//editar
//				empAux = imp.buscar(1);
//				empAux.setNombre("julian");
//				empAux.getSueld();
//				imp.update(1, emp1);
//				System.out.println("Elemento editdo" + empAux);
//				//eliminar
//				imp.delate(2);
//				imp.read();
//				//contar
//				imp.contar();
	Scanner scan = new Scanner(System.in);
	int menup = 0, menuE = 0, indice =0;
	
	String nombre, apellidop,apellidoM;
	long telefono;
	int edad;
	double sueldo;
	do {
		System.out.println("·····M E N U ·····");
		System.out.println("1.- CREATE");
		System.out.println("2.- READ");
		System.out.println("3.- UPDATE");
		System.out.println("4.- DELETE");
		System.out.println("5.- SEARCH");
		System.out.println("6.- COUNT");
		System.out.println("7.- EXIT");
		System.out.println(" ELIGE UNA OPCION VALIDADEL MENU");
		
		// DELCARACION DEL BLOQUE
		//USUARIO INTROFUCE VALORES
		try {
			menup = scan.nextInt();
			scan.nextLine();
			
			switch(menup){
				case 1:
					System.out.println("<<< C R E A T E >>>");
					System.out.println("Ingres los sigientes datos para registraralemleado");
					
					System.out.println("Nombre");
					nombre = scan.nextLine();
					
					System.out.println("Apellido paterno ");
					apellidop = scan.nextLine();
					
					System.out.println("Apellido materno");
					apellidoM = scan.nextLine();
					 
					System.out.println("Numero de telefono");
					telefono = scan.nextLong();
					scan.nextLine();
					
					System.out.println("Edad");
					edad = scan.nextInt();
					scan.nextLine();
					System.out.println("Sueldo");
					sueldo = scan.nextDouble();
					scan.nextLine();
					
					//
					empAux =new empleado(nombre, apellidop, apellidoM, telefono, edad, sueldo);
					
					//
					imp.create(indice, empAux);
					break;
				case 2:
					System.out.println("<<< R E A D>>>");
					imp.read();
					break;
				case 3:
					System.out.println("<<<<< U P D A T E >>>>");
					imprimirDatos(imp);
					if(imp.lista.size()> 0) {
						System.out.println(" Indique el indice quedesea editar");
						indice = scan.nextInt();
						scan.nextLine();
						empAux = imp.buscar(indice);
						
						if(indice >= 0 && indice<imp.lista.size()) {
							do {
								System.out.println(" Menu Editar");
								System.out.println("1.-NOMBRE");
								System.out.println("2.-APELIDOPATERNO");
								System.out.println("3.- APELLIDO MATERNO");
								System.out.println("4.- NUMERODE TELEFONO");
								System.out.println("5.- EDAD");
								System.out.println("6.-SUELDO");
								System.out.println("7.- REGRESE AL MENU PRINCIPAL");
								System.out.println(" ELIGEUA OPCION VALIDA ENEL MENU");
								menuE = scan.nextInt();
								scan.nextLine();
								
								switch(menuE) {
								case 1:
									System.out.println(" IINGRESAELNUEVO NUMERO");
									nombre = scan.nextLine();
									empAux.setNombre(nombre);
									break;
								case 2:
									System.out.println("INGRESA EL NUEVOAPELLIDO PATERNO");
									apellidop = scan.nextLine();
									empAux.setApellidP(apellidop);
									break;
								case 3:
									System.out.println("INGRESA NUEVO APELLIDO MATERNO");
								apellidoM= scan.nextLine();
								empAux.setApellidoM(apellidoM);
								break;
								case 4:
									System.out.println(" INGRES ELNUEVO NUMERO DE TELEFONO");
									telefono = scan.nextLong();
									break;
								case 5 :
									System.out.println(" INGRESE LA NUEVA EDAD");
									edad =scan.nextInt();
									empAux.setEdad(edad);
									break;
								case 6: 
									System.out.println(" Ingrese el nuevo sueldo");
									sueldo = scan.nextDouble();
									empAux.setSueld(sueldo);
									break;
								case 7:
									System.out.println(" Regresando al menu principal");
									break;
									default:
										System.out.println(" INDICE FUERA DE RENGO REGRESA ALMENU PRINCIPAL");
										
								
								}
							}while(menuE !=7);
						}else { 
							System.out.println(" INDICE FUERA DE RANGO");
						}
								
					}
					
					break;
				case 4:
					System.out.println("<<<< D E L E T E >>>>");
					imprimirDatos(imp);
					if(imp.lista.size()> 0) {
						System.out.println("INDIQUEEL INDICE QUE DESEA ELIMINAR");
						indice = scan.nextInt();
						if(indice >= 0 && indice <imp.lista.size()) {
							imp.delate(indice);
							System.out.println(" ELIMINACION EXITOSA");
						}else {
							System.out.println(" EL INDICE QUE INTENTA ELIMINAR NO EXIXTE");
							
						}
						
					}
				break;
				case 5:
					System.out.println("<<<<<< S E A R C H>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("INDIQUE EL INDICE QUE BUSCA");
						indice = scan.nextInt();
						if(indice >=0 && indice < imp.lista.size()) {
							empAux = imp.buscar(indice);
							System.out.println(" INFORMACION COMPLETA DELEMPLEADO :" + empAux);
						}else{
							System.out.println(" EL INDICE QUE INTENTABUSCAR NO EXISTE ");
						}
					}
					break;
				case 6:
					System.out.println("<<<<C O N T>>>>");
					imp.contar();
					break;
				case 7:
					System.out.println(" SALIENDO DEL MENU, HASTA LUEGO ");
					break;
					default:
					    System.out.println(" INDICE FUERA DE RANGO, INTENTA CON UNO DENTRO DELMENU)");
					    break;
			}
		}catch(InputMismatchException e) {
				System.out.println(" ENTREDA INVALIDA,PORFAVORINGRESA UNVALOR NUMERICO");
				scan.nextLine();
			}catch(Exception e) {
			
			}
					
			
		
	}while(menup != 7 );
	}//cierra elmetodo main
// es un metod(mienbro)esta oasociado ala clase
	private static void imprimirDatos(implementacion imp) {
		System.out.println("Empleados Registrados ");
		if(imp.lista.size()> 0) {
			for(int i = 0; i> imp.lista.size(); i++) {
				System.out.println("Elempleado[" + i +"] de nombre" + imp.lista.get(i).getNombre());
				
			}
			
		}else {
			System.out.println("No hay empleados registrados");
		}
		
	}
		
	
	
    



	
	
	
}//cierra clase 
