package com.mx.empleado;
//para implementar ua palabra reservada "implets"

import java.util.ArrayList;
import java.util.List;

public class implementacion implements IMETODOS{

	//declaracion de una lista para agregar un comportamiento
	List<empleado> lista = new ArrayList<empleado>();
	
	@Override //sobre estructura de metodoscambia elcomportamiento
	public void create(int indice, empleado empleado) {
		lista.add(empleado);
		
		
	}

	@Override
	public void read() {
		System.out.println(lista);
	
	}

	@Override
	public void update(int indice, empleado empleado) {
		lista.set(indice, empleado);
		
	}

	@Override
	public void delate(int indice) {
		lista.remove(indice);
	
		
	}

	@Override
	public empleado buscar(int indice) {
		return lista.get(indice);

	}
	public void contar() {
		System.out.println(" Existen " + lista.size() + " empleados " );
	}

}
