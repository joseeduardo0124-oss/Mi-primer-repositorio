package com.mx.empleado;

public interface IMETODOS {
	public void create(int indice, empleado empleado);
	
	public void read();
	
	public void update(int indice, empleado empleado );
	
	public void delate(int indice);
	
	public empleado buscar(int indice);
	
	

}
