
public class Empleado {
	
	//1.- Atributos 
	String nombre;
	String app;
	int edad;
	String sexo;
	String depto;
	String sueldo;
	
	// 2.- Contructor vacio 
	public Empleado() {
	
	}

	// 3.- COntructor con parametros 
	public Empleado(String nombre, String app, int edad, String sexo, String depto, String sueldo) {
	
		this.nombre = nombre;
		this.app = app;
		this.edad = edad;
		this.sexo = sexo;
		this.depto = depto;
		this.sueldo = sueldo;
	}

	// 4.- Metodo toString 
	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", app=" + app + ", edad=" + edad + ", sexo=" + sexo + ", depto=" + depto
				+ ", sueldo=" + sueldo + "]\n";
	}

	// 5.- encapsulamiento 
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApp() {
		return app;
	}

	public void setApp(String app) {
		this.app = app;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getDepto() {
		return depto;
	}

	public void setDepto(String depto) {
		this.depto = depto;
	}

	public String getSueldo() {
		return sueldo;
	}

	public void setSueldo(String sueldo) {
		this.sueldo = sueldo;
	}
	
	
	

}
