package com.mx.automovil;

public class Automovil {
// declaciones  los atributos
	private String marca;
	private String subMarca;
	private int precio;
	private String color;
	// declaraciondelosconstructore:incializan la clase
	//constructor por defecto 
	public Automovil() {
		
	}
	//constructor con parametros oconstructor paramestrixados
	//iniciliza la clase con sus atrinutos
	public Automovil(String marca, String subMarca, int precio, String color ){
        this.marca= marca;
        this.subMarca= subMarca;
        this.precio = precio;
        this.color = color;
        
	}
	
	// gettery setter: noos permiten accdere de forma controladaa los atributs
	// get sirve para obener elvalor del atributo
	public String getMarca(){
		return marca;
	}
	// set: ocambiar el valor del atributo 
	public void setMarca(String marca) {
		this.marca =marca;
	}
	public String getSubMarca() {
		return subMarca;
		
	}
	public void setSubMarca(String subMarca) {
		this.subMarca = subMarca;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio= precio;
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color) {
		this.color= color;
		
	}
//metodotoString: convertir las cadenas legibles para que se puedan interpreter
	@Override
	public String toString() {
		return "Automovi=[marca=" + marca + "subMarca = " + subMarca +"precio = "+ precio
				+ "color = "+ color + "]/n";
	
	}
}
