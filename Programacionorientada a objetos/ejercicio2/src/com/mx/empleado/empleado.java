package com.mx.empleado;

public class empleado {
	private String nombre;
	private String apellidP;
	private String apellidoM;
	private long telefono;
	private int edad;
	private double sueld;	
	
	public empleado() {
	
	}

	public empleado(String nombre, String apellidP, String apellidoM, long telefono, int edad, double sueld) {
		super();
		this.nombre = nombre;
		this.apellidP = apellidP;
		this.apellidoM = apellidoM;
		this.telefono = telefono;
		this.edad = edad;
		this.sueld = sueld;
	
	
}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidP() {
		return apellidP;
	}

	public void setApellidP(String apellidP) {
		this.apellidP = apellidP;
	}

	public String getApellidoM() {
		return apellidoM;
	}

	public void setApellidoM(String apellidoM) {
		this.apellidoM = apellidoM;
	}

	public long getTelefono() {
		return telefono;
	}

	public void setTelefono(long telefono) {
		this.telefono = telefono;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getSueld() {
		return sueld;
	}

	public void setSueld(double sueld) {
		this.sueld = sueld;
		
	}

	@Override
	public String toString() {
		return "empleado [nombre=" + nombre + ", apellidP=" + apellidP + ", apellidoM=" + apellidoM + ", telefono="
				+ telefono + ", edad=" + edad + ", sueld=" + sueld + "]\n";
	}
}