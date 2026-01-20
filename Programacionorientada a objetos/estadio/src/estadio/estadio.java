package estadio;

public class estadio {
// DECLARACIONES 
	private String equipo;
	private String ciudad;
	private int campeonatos;
	private String mascota;
	//delcaracion de costructor parametrizados
	// incia clase con atributos
	public estadio() { 
	
}
//constructor con  parametros
	public estadio( String equipo, String ciudad, int campeonatos, String mascota) {
		this.equipo= equipo;
		this.ciudad= ciudad ;
		this.campeonatos=campeonatos;
		this.mascota= mascota ;
		
	}
//gettry setter: nos permiten acceder de formacontrolada 
	public String getEquipo() {
		return equipo;

	}
	//set:cambiar el valor 
	public void setEquipo(String equipo) {
		this.equipo =equipo;
		
	}
	
	public String getciudad(){
		return ciudad;
		
	}
	public void setciudad(String ciudad) {
		this.ciudad =ciudad;
	}
	public int getcampeonatos() {
		return campeonatos;
	}
	
public void setcapeonatos(int campeonatos) {
	this.campeonatos= campeonatos;
}
public String getmascota() {
	return mascota;
}
public void setmascota(String mascota) {
	this.mascota= mascota;
}
//metodoString: comvertirlas cadenas legibles 
@Override
public String toString() {
	return "Estadio=[equipo = "+ equipo + " ciudad = " + ciudad + " campeonatos = " + campeonatos
			+ " mascota = " + mascota + "]\n ";
			
}

}