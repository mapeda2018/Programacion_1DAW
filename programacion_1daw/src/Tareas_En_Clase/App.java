package Tareas_En_Clase;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class App {

	// {objeto:cantidad}
	private static final Map<String, Integer> inventario = new HashMap<>();
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		init();
		programa();
	}

	private static void init() {
		// Carga de datos iniciales
		inventario.put("camisetas", 50);
		inventario.put("pantalones", 30);
		inventario.put("zapatos", 15);
		inventario.put("gorras", 25);
	}

	private static void programa() {
		int opcion = 0;

		do {
			System.out.println("MENÚ DE INVENTARIO");
			System.out.println("1. Registrar producto");
			System.out.println("2. Consultar un producto");
			System.out.println("3. Modificar existencias");
			System.out.println("4. Mostrar inventario completo");
			System.out.println("5. Salir");
			System.out.print("Elige una opción (1-5): ");

			if (scanner.hasNextInt()) {
				opcion = scanner.nextInt();
				scanner.nextLine();
			} else {
				System.out.println("Error: Introduce un número válido.\n");
				scanner.nextLine();
				opcion = 0; // evita repetir la opción anterior
				continue;
			}

			switch (opcion) {
			case 1 -> registrarProducto();
			case 2 -> consultarProducto();
			case 3 -> modificarExistencias();
			case 4 -> mostrarInventario();
			case 5 -> System.out.println("Saliendo de la aplicación.");
			default -> System.out.println("Opción no válida. Introduce un número entre 1 y 5.\n");
			}

		} while (opcion != 5);
		scanner.close();
	}

	// Normaliza el nombre igual en todos los métodos: sin espacios y en minúsculas
	private static String leerNombre(String mensaje) {
		System.out.print(mensaje);
		return scanner.nextLine().trim().toLowerCase();
	}

	public static void registrarProducto() {
		String nombre = leerNombre("Introduce el nombre del producto: ");

		System.out.print("Introduce la cantidad: ");

		if (scanner.hasNextInt()) {
			int cantidad = scanner.nextInt();
			scanner.nextLine();
			if (nombre.isEmpty() || cantidad < 0) {
				System.out.println("Error: Datos incorrectos.\n");
				return;
			}
			// Si el producto no existe parte de 0 y suma la cantidad
			inventario.put(nombre, inventario.getOrDefault(nombre, 0) + cantidad);
			System.out.println("Operación realizada correctamente.\n");
		} else {
			System.out.println("Cantidad inválida.\n");
			scanner.nextLine();
		}
	}

	public static void consultarProducto() {
		String nombre = leerNombre("Introduce el nombre del producto a consultar: ");
		if (inventario.containsKey(nombre)) {
			System.out.println(nombre + ": " + inventario.get(nombre) + "\n");
		} else {
			System.out.println("El producto no existe.\n");
		}
	}

	public static void modificarExistencias() {
		String nombre = leerNombre("Introduce el nombre del producto a modificar: ");

		if (!inventario.containsKey(nombre)) {
			System.out.println("Error: El producto no existe.\n");
			return;
		}
		System.out.println("¿Qué deseas hacer?");
		System.out.println("1. Añadir cantidad");
		System.out.println("2. Quitar cantidad");
		System.out.print("Elige una opción (1-2): ");

		if (!scanner.hasNextInt()) {
			System.out.println("Opción inválida.\n");
			scanner.nextLine();
			return;
		}
		int opcionMod = scanner.nextInt();
		scanner.nextLine();
		if (opcionMod != 1 && opcionMod != 2) {
			System.out.println("Error: Opción no válida.\n");
			return;
		}

		System.out.print("Introduce el número de unidades: ");
		if (!scanner.hasNextInt()) {
			System.out.println("Cantidad inválida.\n");
			scanner.nextLine();
			return;
		}
		int cantidad = scanner.nextInt();
		scanner.nextLine();
		if (cantidad < 0) {
			System.out.println("Error: La cantidad no puede ser negativa.\n");
			return;
		}

		int cantidadActual = inventario.get(nombre);
		int nuevaCantidad = (opcionMod == 1) ? cantidadActual + cantidad : cantidadActual - cantidad;

		if (nuevaCantidad >= 0) {
			inventario.put(nombre, nuevaCantidad);
			System.out.println("Actualizado. " + nombre + ": " + nuevaCantidad + "\n");
		} else {
			System.out.println("Error: La operación deja existencias en negativo.\n");
		}
	}

	public static void mostrarInventario() {
		System.out.println("\n--- INVENTARIO ---");
		if (inventario.isEmpty()) {
			System.out.println("El inventario está vacío.");
		} else {
			for (var entry : inventario.entrySet()) {
				System.out.println(entry.getKey() + ": " + entry.getValue());
			}
		}
		System.out.println("---------------------\n");
	}
}