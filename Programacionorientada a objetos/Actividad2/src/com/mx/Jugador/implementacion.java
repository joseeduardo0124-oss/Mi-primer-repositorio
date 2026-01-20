package com.mx.Jugador;

import java.util.ArrayList;
import java.util.List;


public class implementacion implements IMETODOS {
	//
	List<jugador> lista = new ArrayList<jugador>();

	@Override
	public void create(int indice, jugador jugador) {
		lista.add(jugador);
		
		
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void update(int indice, jugador jugador) {
		lista.set(indice, jugador);
		
	}

	@Override
	public void delete(int indice) {
		lista.remove(indice);
		
	}

	@Override
	public jugador buscar(int indice) {
		// TODO Auto-generated method stub
		return null;
	}
	

}
