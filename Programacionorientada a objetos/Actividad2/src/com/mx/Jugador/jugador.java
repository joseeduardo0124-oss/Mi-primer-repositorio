package com.mx.Jugador;

public class jugador {
	private String Nombre;
	private String Apodo;
	private String Equipo;
	private long  Dorsal;
	private int Edad;
	private double Salario;
	
	public jugador() {
	
}

	public jugador(String nombre, String apodo, String equipo, long dorsal, int edad, double salario) {
		super();
		Nombre = nombre;
		Apodo = apodo;
		Equipo = equipo;
		Dorsal = dorsal;
		Edad = edad;
		Salario = salario;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApodo() {
		return Apodo;
	}

	public void setApodo(String apodo) {
		Apodo = apodo;
	}

	public String getEquipo() {
		return Equipo;
	}

	public void setEquipo(String equipo) {
		Equipo = equipo;
	}

	public long getDorsal() {
		return Dorsal;
	}

	public void setDorsal(long dorsal) {
		Dorsal = dorsal;
	}

	public int getEdad() {
		return Edad;
	}

	public void setEdad(int edad) {
		Edad = edad;
	}

	public double getSalario() {
		return Salario;
	}

	public void setSalario(double salario) {
		Salario = salario;
	}

	@Override
	public String toString() {
		return "jugador [Nombre=" + Nombre + ", Apodo=" + Apodo + ", Equipo=" + Equipo + ", Dorsal=" + Dorsal
				+ ", Edad=" + Edad + ", Salario=" + Salario + "]";
	}
	
}