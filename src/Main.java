import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		
		/* -> Git es un control de versiones distriuido, nos ayuda a llevar un control de todos los cambios que realices en el proyecto
		 *  -> LLevar el historial de cambios 
		 *  -> reperar versiones anteriores 
		 *  -> permte trabajar en equipo, sin sobre excribir el trnajo de los otros desarrolladores 
		 *  -> podemos crar ramas 
		 *  --> Integracion GitHub, GitLab, azure devops 
		 *  
		 *  Git --> es que esta en la computadira 
		 *  Github -> el contenedor 
		 * 
		 * 
		 * Tarea 
		 *   productos 
		 *    id 
		 *    nombre
		 *    marca
		 *    sabor 
		 *    cantidad
		 *    porcion 
		 *    precio 
		 *    
		 *    Main CRUD 
		 *    SCanner 
		 * 
		 * 
		 * 
		 * */
		
		
		

		String nombre;
		String app;
		int edad;
		String sexo;
		String depto;
		String sueldo;
		Empleado empleado = null; // estoy reservado espacio en memoria

		Scanner lec = null;
		List<Empleado> lista = new ArrayList<Empleado>();
		int indice, menu, subMenu;

		do {
			System.out.println("Bienvenidos a RH");
			System.out.println("1.- ⫶☰ Alta Masivo"); // pruebas
			System.out.println("2.- 💾 Guardar");
			System.out.println("3.- 💻 Listar");
			System.out.println("4.- 🔎 Buscar");
			System.out.println("5.- 🗘 Editar");
			System.out.println("6.- 🗑️ Eliminar");
			System.out.println("7.- Salir");

			lec = new Scanner(System.in);
			menu = lec.nextInt();

			if (menu < 1 || menu > 7) {
				System.out.println("Seleccione una opcion valida!");
			} else {
				
				switch(menu) {
				case 1: 
					/*0*/Empleado empleado1 = new Empleado("Juan", "Morales", 30, "M", "Ventas", "$8000");
					/*1*/Empleado empleado2 = new Empleado("Luis", "Montes", 32, "M", "Sporte", "$18000");
					/*2*/Empleado empleado3 = new Empleado("Carlos", "Juarez", 33, "M", "Ventas", "$8000");
					/*3*/Empleado empleado4 = new Empleado("Mario", "Mendez", 32, "M", "Programacion", "$28000");
					/*4*/Empleado empleado5 = new Empleado("Maria", "Rodriguez", 30, "F", "Soporte", "$18000");
					
					lista.add(empleado1);
					lista.add(empleado2);
					lista.add(empleado3);
					lista.add(empleado4);
					lista.add(empleado5);
					System.out.println("Alta cin exito!");
					break;
				case 2: 
					System.out.println("Ingrese el nombre");
					lec = new Scanner(System.in);
					nombre = lec.nextLine();
					
					System.out.println("Ingrese el app");
					lec = new Scanner(System.in);
					app = lec.nextLine();
					
					System.out.println("Ingrese la edad");
					lec = new Scanner(System.in);
					edad = lec.nextInt();
					
					System.out.println("Ingrese el sexo");
					lec = new Scanner(System.in);
					sexo = lec.nextLine();
					
					System.out.println("Ingrese el depto");
					lec = new Scanner(System.in);
					depto = lec.nextLine();
					
					System.out.println("Ingrese el sueldo");
					lec = new Scanner(System.in);
					sueldo = lec.nextLine();
					
				
					// inicilizar un object --> Ambitos --> singgleton --> para no estar crerando objetos 
					empleado = new Empleado(nombre, app, edad, sexo, depto, sueldo);
					lista.add(empleado);
					System.out.println("Se registro el empleado " + empleado.getNombre() + " en el area de " + empleado.getDepto());
					break;
				case 3: 
					System.out.println("Lista de empleados: "+ lista);
					break;
				case 4: 
					System.out.println("Lista de empleados en la Base de datos");
					for(int i=0; i < lista.size(); i++) {
						System.out.printf("\n [%d]" + lista.get(i).getNombre(), i);						
					}
					System.out.println("\nSelecion el indice del empleado a buscar!");
					lec = new Scanner(System.in);
					indice = lec.nextInt();
					
					Empleado empleadoBuscar = lista.get(indice);
					System.out.println("SE encotro el empleado: "+empleadoBuscar);
					
					break;
				case 5: 
					System.out.println("Lista de empleados en la Base de datos");
					for(int i=0; i < lista.size(); i++) {
						System.out.printf("\n [%d]" + lista.get(i).getNombre(), i);						
					}
					System.out.println("\nSelecion el indice del empleado a buscar!");
					lec = new Scanner(System.in);
					indice = lec.nextInt();
					
					Empleado empleadoEditar = lista.get(indice);
					System.out.println("Se encotro el empleado a editar: "+empleadoEditar);
					
					do {
						System.out.println("Menu Editar");
						System.out.println("1.- Editar nombre");
						System.out.println("2.- Editar app");
						System.out.println("3.- Regresar");
						
						lec = new Scanner(System.in);
						subMenu = lec.nextInt();
						switch(subMenu) {
						case 1:
							System.out.println("Ingrese el nuevo nombre");
							lec = new Scanner(System.in);
							nombre = lec.nextLine();
							
							empleadoEditar.setNombre(nombre);
							lista.set(indice, empleadoEditar);
							System.out.println("Nombre actualizado!");
							break;
						case 2:							
							System.out.println("Ingrese el nuevo app");
							lec = new Scanner(System.in);
							app = lec.nextLine();
							
							empleadoEditar.setApp(app);
							lista.set(indice, empleadoEditar);
							System.out.println("App actualizado!");
							
							break;
						case 3:
							System.out.println("Regresar al menu principal");
							break;
				
						}
						
					}while(menu < 3);					
					
					break;
				case 6: 
					System.out.println("Lista de empleados en la Base de datos");
					for(int i=0; i < lista.size(); i++) {
						System.out.printf("\n [%d]" + lista.get(i).getNombre(), i);						
					}
					System.out.println("\nSelecion el indice del empleado a eliminar!");
					lec = new Scanner(System.in);
					indice = lec.nextInt();
					
					lista.remove(indice);
					System.out.println("Se elimino con exito!");
					
					break;
				case 7:
					System.out.println("Cerrar session");
					break;
				
				}
			}

		} while (menu != 7);

	}

}
