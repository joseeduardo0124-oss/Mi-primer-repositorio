package com.mx.Jugador;

public interface IMETODOS {
	public void create(int indice, jugador jugador);
	
	public void read();
	
	public void update(int indice, jugador jugador);
	
	public void delete(int indice);
	
	public jugador buscar(int indice);

}
