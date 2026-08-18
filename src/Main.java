import java.util.ArrayList;
import java.util.List;

public class Main {
	
	public static void main(String[] args) {
		
		
		/* listas 
		 *   Autos 
		 *    id
		 *    marca
		 *    modelo
		 *    color
		 *    numeroPuertas
		 *    pais
		 *    cantidad
		 *    precio 
		 *    
		 *    CRUD 
		 *    
		 * 
		 * 
		 * 
		 * */
		
		// Crear la coneccion de objetos 
		
		/*0*/Empleado empleado1 = new Empleado("Juan", "Morales", 30, "M", "Ventas", "$8000");
		/*1*/Empleado empleado2 = new Empleado("Luis", "Montes", 32, "M", "Sporte", "$18000");
		/*2*/Empleado empleado3 = new Empleado("Carlos", "Juarez", 33, "M", "Ventas", "$8000");
		/*3*/Empleado empleado4 = new Empleado("Mario", "Mendez", 32, "M", "Programacion", "$28000");
		/*4*/Empleado empleado5 = new Empleado("Maria", "Rodriguez", 30, "F", "Soporte", "$18000");
		
		List<Empleado> listaEmpleados = new ArrayList<Empleado>();
		
		//================================= Metodo guardar =======================
		listaEmpleados.add(empleado1);
		listaEmpleados.add(empleado2);
		listaEmpleados.add(empleado3);
		listaEmpleados.add(empleado4);
		listaEmpleados.add(empleado5);
		//================================= Metodo listar =======================
		System.out.println("Lista de empleados: "+listaEmpleados);
		//================================= Metodo buscar =======================
		Empleado empleadoBuscar = listaEmpleados.get(1);
		System.out.println("Se encotro el empleado: "+empleadoBuscar);
		//================================= Metodo editar - primero hay que buscar
		Empleado empleadoEditar = listaEmpleados.get(0);
		System.out.println("Se encotro el empleado: "+empleadoEditar);
		// enviar los nuevos valores
		empleadoEditar.setSueldo("$19000");
		empleadoEditar.setDepto("Programacion");
		listaEmpleados.set(0, empleadoEditar);
		System.out.println("Lista de empleados: "+listaEmpleados);
		//================================= Metodo eliminar =======================
		listaEmpleados.remove(4);
		System.out.println("Lista de empleados: "+listaEmpleados);
		
		//================================= validaciones =======================
		
	}

}
