proyecto-equipo-02/
├── README.md 
├── web/
│ ├── PresentacionProyecto.html <-- Página web sencilla explicando el programa
│ └── Styles.css <-- Hoja de estilos para dar color y diseño a la web
└── java/
 ├── CodigoOriginal.java <-- Ejercicio real traído de Programación (sin modificar)
 └── CodigoLimpio.java <-- El mismo código, pero ya limpio, mejorado y comentado

El programa realizado simula el funcionamiento de un restaurante,
pudiendo realizar las acciones básicas como pedir pagar etc, y teniendo
una carta de platos con su precio.

##Integrantes del equipo:
- Daniel Carreño Rodríguez - Refactorización java, pruebas y doumentación.
- Rubén Flores Bellido - Reactorización java y líder de Git.
- Abel Cadenas Rodríguez - Deasarrollo Web, pruebas y documentación.

##Mejoras realizadas en el código.

Lo primero que hicimos fue poner nombres más claros. La clase Main pasó a llamarse AppRestaurante, Restaurante ahora es Plato y Cliente es ClienteRefactorizado. También cambiamos algunos métodos, como ProductoDisponible() por hayStock().

Después dividimos el main, donde antes estaba casi todo, en métodos más pequeños como crearCuenta(), iniciarSesion(), hacerPedido() o mostrarTodosLosPedidos(). Así el código se lee y se corrige mucho mejor.

El cambio más importante fue quitar código repetido. Antes había un switch con un caso casi igual para cada uno de los 15 platos, y ahora usamos el número que elige el cliente para localizar el plato en el array, por lo que un solo bloque sirve para todos.

Además, cada clase se ocupa de lo suyo: Plato controla su propio stock y ClienteRefactorizado calcula el descuento en un método aparte.

Por último, quitamos atributos innecesarios, cambiamos los ArrayList por arrays (con un límite de 50 clientes y 50 pedidos guardados por cliente) y mejoramos algunos mensajes. El funcionamiento principal del programa sigue siendo el mismo.


## Evidencia del trabajo en equipo.

commit 384d9b7802d3e06ee09be70c7d9c73f54f41a01a (HEAD -> main, origin/main)
Merge: 3438e39 0e75fdb
Author: Rubén Flores Bellido <rubenfloresbellido@gmail.com>
Date:   Thu Dec 10 14:10:39 2026 +0100

    Conserva version local

commit 3438e39a3b981c8e5e9936beff49af2be6b65e25
Author: Rubén Flores Bellido <rubenfloresbellido@gmail.com>
Date:   Thu Dec 10 13:58:44 2026 +0100

    10/12

commit 0e75fdb848cf5c51d07284346bdb28dc41e73dd3
Author: abel <hgoodg102@gmail.com>
Date:   Thu Dec 10 13:00:50 2026 +0100

    (12/10)

commit cf092499f1e76a4b3f6ce253a69f683415b33277
Author: abel <hgoodg102@gmail.com>
Date:   Thu Dec 10 10:25:32 2026 +0100

:

## Mejoras realizadas en el código (Antes y Después)

(**ANTES**)

package Entorno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
	
		BufferedReader entrada = new BufferedReader (new InputStreamReader (System.in));
		
		Restaurante comidas [] = new Restaurante [15];
		
		// Lista donde se guardan todas las cuentas
		ArrayList<Cliente> clientes = new ArrayList<Cliente>();
		
		int principal=-1;
		
		comidas [0]  = new Restaurante (1,  "Patatas bravas",       10, 6.5);
		comidas [1]  = new Restaurante (2,  "Croquetas",            15, 8.5);
		comidas [2]  = new Restaurante (3,  "Paella",               5, 14.0);
		comidas [3]  = new Restaurante (4,  "Solomillo",            7, 18.5);
		comidas [4]  = new Restaurante (5,  "Flamenquín",          14, 12.0);
		comidas [5]  = new Restaurante (6,  "Tarta de queso",        5, 7.0);
		comidas [7]  = new Restaurante (8,  "Gazpacho",              9, 5.5);
		comidas [6]  = new Restaurante (7,  "Ensaladilla rusa",     12, 7.5);
		comidas [8]  = new Restaurante (9,  "Tortilla de patatas",   8, 9.0);
		comidas [9]  = new Restaurante (10, "Calamares a la romana",6, 11.5);
		comidas [10] = new Restaurante (11, "Carrillada",           6, 15.0);
		comidas [11] = new Restaurante (12, "Pincho moruno",        10, 8.0);
		comidas [12] = new Restaurante (13, "Agua mineral",         25, 1.5);
		comidas [13] = new Restaurante (14, "Coca-Cola",            20, 2.5);
		comidas [14] = new Restaurante (15, "Cerveza",              18, 2.2);
		
		// ================= MENÚ PRINCIPAL =================
		do {
			System.out.println("========== BIENVENIDO ==========");
			System.out.println("1 Crear cuenta");
			System.out.println("2 Iniciar sesión");
			System.out.println("3 Ver todos los pedidos");
			System.out.println("0 Salir");
			
			principal = Integer.parseInt(entrada.readLine());
			
			Cliente clienteActual = null; // si sigue en null, nadie ha entrado
			
			if (principal == 1) {
				// ----- REGISTRO -----
				System.out.println("Introduce tu DNI (8 números y 1 letra):");
				String dni = entrada.readLine().toUpperCase();
				
				if (dni.length() != 9) {
					System.out.println("DNI no válido");
				} else {
					boolean existe = false;
					for (int i = 0; i < clientes.size(); i++) {
						if (clientes.get(i).getDni().equals(dni)) {
							existe = true;
						}
					}
					
					if (existe) {
						System.out.println("Ya existe una cuenta con ese DNI, inicia sesión");
					} else {
						System.out.println("Introduce tu nombre:");
						String nombre = entrada.readLine();
						clienteActual = new Cliente(dni, nombre);
						clientes.add(clienteActual);
						System.out.println("Cuenta creada correctamente");
					}
				}
				
			} else if (principal == 2) {
				// ----- INICIAR SESIÓN -----
				System.out.println("Introduce tu DNI:");
				String dni = entrada.readLine().toUpperCase();
				
				for (int i = 0; i < clientes.size(); i++) {
					if (clientes.get(i).getDni().equals(dni)) {
						clienteActual = clientes.get(i);
					}
				}
				
				if (clienteActual == null) {
					System.out.println("No existe ninguna cuenta con ese DNI");
				}
				
			} else if (principal == 3) {
				// ----- LISTADO DE TODOS LOS PEDIDOS -----
				System.out.println("========== TODOS LOS PEDIDOS ==========");
				double recaudado = 0;
				
				if (clientes.size() == 0) {
					System.out.println("Todavía no hay clientes");
				}
				
				for (int i = 0; i < clientes.size(); i++) {
					Cliente c = clientes.get(i);
					System.out.println(c.toString());
					
					for (int j = 0; j < c.getHistorial().size(); j++) {
						System.out.println("--- Pedido " + (j + 1) + " ---");
						System.out.println(c.getHistorial().get(j));
					}
					
					System.out.println("=======================================");
					recaudado += c.getGastoTotal();
				}
				
				System.out.println("TOTAL RECAUDADO: " + recaudado + " €");
				System.out.println("");
				
			} else if (principal != 0) {
				System.out.println("Opción incorrecta");
			}
			
			// ================= PEDIDO (solo si hay cliente dentro) =================
			if (clienteActual != null) {
				
				int cantidadesPedido[]= new int[100]; // pedido nuevo, empieza vacío
				int opcion=0;
				
				System.out.println("Hola " + clienteActual.getNombre());
				if (clienteActual.getDescuento() > 0) {
					System.out.println("Tienes un descuento guardado del " + clienteActual.getDescuento() + "%");
				}
				System.out.println("");
				
				System.out.println(menu(comidas));
				System.out.println("0 Terminar pedido");
				System.out.println(" ");
				
				do {	
					System.out.println("Elija el plato que vas a pedir:");
					
					opcion=Integer.parseInt(entrada.readLine());
					
					switch (opcion) {
					case 1:
						if (comidas[0].ProductoDisponible()) {
							cantidadesPedido[0]++;
							comidas[0].setCantidad(comidas[0].getCantidad() - 1);
							System.out.println("Patatas bravas añadidas al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 2:
						if (comidas[1].ProductoDisponible()) {
							cantidadesPedido[1]++;
							comidas[1].setCantidad(comidas[1].getCantidad() - 1);
							System.out.println("Croquetas añadidas al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 3:
						if (comidas[2].ProductoDisponible()) {
							cantidadesPedido[2]++;
							comidas[2].setCantidad(comidas[2].getCantidad() - 1);
							System.out.println("Paella añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 4:
						if (comidas[3].ProductoDisponible()) {
							cantidadesPedido[3]++;
							comidas[3].setCantidad(comidas[3].getCantidad() - 1);
							System.out.println("Solomillo añadido al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 5:
						if (comidas[4].ProductoDisponible()) {
							cantidadesPedido[4]++;
							comidas[4].setCantidad(comidas[4].getCantidad() - 1);
							System.out.println("Flamenquín añadido al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 6:
						if (comidas[5].ProductoDisponible()) {
							cantidadesPedido[5]++;
							comidas[5].setCantidad(comidas[5].getCantidad() - 1);
							System.out.println("Tarta de queso añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 7:
						if (comidas[6].ProductoDisponible()) {
							cantidadesPedido[6]++;
							comidas[6].setCantidad(comidas[6].getCantidad() - 1);
							System.out.println("Ensaladilla rusa añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 8:
						if (comidas[7].ProductoDisponible()) {
							cantidadesPedido[7]++;
							comidas[7].setCantidad(comidas[7].getCantidad() - 1);
							System.out.println("Gazpacho añadido al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 9:
						if (comidas[8].ProductoDisponible()) {
							cantidadesPedido[8]++;
							comidas[8].setCantidad(comidas[8].getCantidad() - 1);
							System.out.println("Tortilla de patatas añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 10:
						if (comidas[9].ProductoDisponible()) {
							cantidadesPedido[9]++;
							comidas[9].setCantidad(comidas[9].getCantidad() - 1);
							System.out.println("Calamares a la romana añadidos al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 11:
						if (comidas[10].ProductoDisponible()) {
							cantidadesPedido[10]++;
							comidas[10].setCantidad(comidas[10].getCantidad() - 1);
							System.out.println("Carrillada añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 12:
						if (comidas[11].ProductoDisponible()) {
							cantidadesPedido[11]++;
							comidas[11].setCantidad(comidas[11].getCantidad() - 1);
							System.out.println("Pincho moruno añadido al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 13:
						if (comidas[12].ProductoDisponible()) {
							cantidadesPedido[12]++;
							comidas[12].setCantidad(comidas[12].getCantidad() - 1);
							System.out.println("Agua mineral añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 14:
						if (comidas[13].ProductoDisponible()) {
							cantidadesPedido[13]++;
							comidas[13].setCantidad(comidas[13].getCantidad() - 1);
							System.out.println("Refresco de cola añadido al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 15:
						if (comidas[14].ProductoDisponible()) {
							cantidadesPedido[14]++;
							comidas[14].setCantidad(comidas[14].getCantidad() - 1);
							System.out.println("Cerveza añadida al pedido");
						} else {
							System.out.println("No quedan existencias");
						}
						break;

					case 0:
						System.out.println("Pedido finalizado");
						System.out.println("");
						break;

					default:
						System.out.println("Opción incorrecta");
						break;
						}
					
					}while (opcion !=0);
				
				double total=0;
				String ticket = ""; // aquí se va guardando el texto del pedido
				
				System.out.println("==========CUENTA==========");
				
				for (int i = 0; i<comidas.length; i++) {
					if (cantidadesPedido[i]>0) {
						double precioTotal = comidas[i].getPrecioProducto()* cantidadesPedido[i];
					
					System.out.println(comidas[i].getNombre()+" -- "+ cantidadesPedido[i]+ " -- "+precioTotal + " €");
					ticket += comidas[i].getNombre()+" -- "+ cantidadesPedido[i]+ " -- "+precioTotal + " €\n";
					total+= precioTotal;
					}
				}
				
				// ----- DESCUENTO -----
				if (total > 0 && clienteActual.getDescuento() > 0) {
					System.out.println("Tienes un descuento guardado del " + clienteActual.getDescuento() + "%");
					System.out.println("¿Quieres usarlo ahora? (1 = Sí, 2 = No)");
					int usar = Integer.parseInt(entrada.readLine());
					
					if (usar == 1) {
						double porcentaje = clienteActual.usarDescuento();
						double ahorro = total * porcentaje / 100;
						total = total - ahorro;
						total = Math.round(total * 100) / 100.0;
						System.out.println("Descuento aplicado: -" + Math.round(ahorro * 100) / 100.0 + " €");
						ticket += "Descuento aplicado (" + porcentaje + "%)\n";
					}
				}
				
				System.out.println("--------------------------");
				System.out.println("TOTAL: "+total+" €");
				System.out.println("");
				
				// ----- GUARDAR EL PEDIDO EN LA CUENTA -----
				if (total > 0) {
					ticket += "TOTAL: " + total + " €";
					
					double descuentoAntes = clienteActual.getDescuento();
					
					clienteActual.añadirPedido(ticket, total);
					clienteActual.guardarDescuento(total);
					
					if (clienteActual.getDescuento() > descuentoAntes) {
						System.out.println("¡Has ganado un descuento del " + clienteActual.getDescuento() + "% para tu próximo pedido!");
						System.out.println("");
					}
				}
			}//fin if clienteActual
			
		} while (principal != 0);
		
	}//fin main

	public static String menu (Restaurante[] comidas) {
		String resultado = "==========MENÚ=========\n\n";
				
		for (int i = 0; i< comidas.length; i++) {
			resultado+= comidas[i].toString()+"\n";
		}
		return resultado;
	}//fin método
	
	
}//fin class


**(DESPUÉS)**

package Entorno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AppRestaurante {

	//Datos compartidos por todos los métodos
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	static Plato carta[] = new Plato[15];
	static ClienteRefactorizado clientes[] = new ClienteRefactorizado[50];
	static int numClientes = 0;

	public static void main(String[] args) throws IOException {

		cargarCarta();

		int opcion;

		do {
			mostrarMenuPrincipal();
			opcion = leerNumero();

			ClienteRefactorizado clienteActual = null; // si sigue en null, nadie ha entrado

			switch (opcion) {
			case 1:
				clienteActual = crearCuenta();
				break;
			case 2:
				clienteActual = iniciarSesion();
				break;
			case 3:
				mostrarTodosLosPedidos();
				break;
			case 0:
				System.out.println("¡Hasta pronto!");
				break;
			default:
				System.out.println("Opción incorrecta\n");
				break;
			}

			if (clienteActual != null) {
				hacerPedido(clienteActual);
			}

		} while (opcion != 0);

	}//fin main

	// ================= CARTA Y MENÚS =================

	public static void cargarCarta() {
		carta[0]  = new Plato(1,  "Patatas bravas",        10, 6.5);
		carta[1]  = new Plato(2,  "Croquetas",             15, 8.5);
		carta[2]  = new Plato(3,  "Paella",                5,  14.0);
		carta[3]  = new Plato(4,  "Solomillo",             7,  18.5);
		carta[4]  = new Plato(5,  "Flamenquín",            14, 12.0);
		carta[5]  = new Plato(6,  "Tarta de queso",        5,  7.0);
		carta[6]  = new Plato(7,  "Ensaladilla rusa",      12, 7.5);
		carta[7]  = new Plato(8,  "Gazpacho",              9,  5.5);
		carta[8]  = new Plato(9,  "Tortilla de patatas",   8,  9.0);
		carta[9]  = new Plato(10, "Calamares a la romana", 6,  11.5);
		carta[10] = new Plato(11, "Carrillada",            6,  15.0);
		carta[11] = new Plato(12, "Pincho moruno",         10, 8.0);
		carta[12] = new Plato(13, "Agua mineral",          25, 1.5);
		carta[13] = new Plato(14, "Coca-Cola",             20, 2.5);
		carta[14] = new Plato(15, "Cerveza",               18, 2.2);
	}

	public static void mostrarMenuPrincipal() {
		System.out.println("========== BIENVENIDO ==========");
		System.out.println("1 Crear cuenta");
		System.out.println("2 Iniciar sesión");
		System.out.println("3 Ver todos los pedidos");
		System.out.println("0 Salir");
	}

	public static String menu() {
		String resultado = "==========MENÚ=========\n\n";

		for (int i = 0; i < carta.length; i++) {
			resultado += carta[i].toString() + "\n";
		}
		return resultado;
	}

	// ================= CUENTAS =================

	public static ClienteRefactorizado crearCuenta() throws IOException {
		System.out.println("Introduce tu DNI (8 números y 1 letra):");
		String dni = entrada.readLine().toUpperCase();

		if (dni.length() != 9) {
			System.out.println("DNI no válido\n");
			return null;
		}

		if (buscarCliente(dni) != null) {
			System.out.println("Ya existe una cuenta con ese DNI, inicia sesión\n");
			return null;
		}

		if (numClientes == clientes.length) {
			System.out.println("No caben más clientes\n");
			return null;
		}

		System.out.println("Introduce tu nombre:");
		String nombre = entrada.readLine();

		ClienteRefactorizado nuevo = new ClienteRefactorizado (dni, nombre);
		clientes[numClientes] = nuevo;
		numClientes++;

		System.out.println("Cuenta creada correctamente\n");
		return nuevo;
	}

	public static ClienteRefactorizado iniciarSesion() throws IOException {
		System.out.println("Introduce tu DNI:");
		String dni = entrada.readLine().toUpperCase();

		ClienteRefactorizado encontrado = buscarCliente(dni);

		if (encontrado == null) {
			System.out.println("No existe ninguna cuenta con ese DNI\n");
		}
		return encontrado;
	}

	// Devuelve el cliente con ese DNI, o null si no existe
	public static ClienteRefactorizado buscarCliente(String dni) {
		for (int i = 0; i < numClientes; i++) {
			if (clientes[i].getDni().equals(dni)) {
				return clientes[i];
			}
		}
		return null;
	}

	// ================= PEDIDO =================

	public static void hacerPedido(ClienteRefactorizado cliente) throws IOException {
		int cantidades[] = new int[carta.length]; // pedido nuevo, empieza vacío

		System.out.println("Hola " + cliente.getNombre());
		if (cliente.getDescuento() > 0) {
			System.out.println("Tienes un descuento guardado del " + cliente.getDescuento() + "%");
		}
		System.out.println("");

		System.out.println(menu());
		System.out.println("0 Terminar pedido\n");

		tomarPedido(cantidades);

		double total = calcularTotal(cantidades);

		if (total == 0) {
			System.out.println("No has pedido nada\n");
			return;
		}

		String ticket = crearTicket(cantidades);

		System.out.println("==========CUENTA==========");
		System.out.print(ticket);

		// Descuento (solo si tiene uno guardado)
		double ahorro = preguntarDescuento(cliente, total);
		if (ahorro > 0) {
			total = redondear(total - ahorro);
			String lineaDescuento = "Descuento aplicado -- -" + ahorro + " €\n";
			System.out.print(lineaDescuento);
			ticket += lineaDescuento;
		}

		String pie = "--------------------------\nTOTAL: " + total + " €\n";
		System.out.println(pie);
		ticket += pie;

		// Guardar el pedido en la cuenta y ver si gana descuento nuevo
		double descuentoAntes = cliente.getDescuento();
		cliente.añadirPedido(ticket, total);
		cliente.guardarDescuento(total);

		if (cliente.getDescuento() > descuentoAntes) {
			System.out.println("¡Has ganado un descuento del " + cliente.getDescuento() + "% para tu próximo pedido!\n");
		}
	}

	// Pide platos hasta que el cliente escribe 0
	public static void tomarPedido(int cantidades[]) throws IOException {
		int opcion;

		do {
			System.out.println("Elija el plato que vas a pedir:");
			opcion = leerNumero();

			if (opcion >= 1 && opcion <= carta.length) {
				Plato plato = carta[opcion - 1];

				if (plato.hayStock()) {
					cantidades[opcion - 1]++;
					plato.restarUnidad();
					System.out.println("Añadido al pedido: " + plato.getNombre());
				} else {
					System.out.println("No quedan existencias");
				}
			} else if (opcion == 0) {
				System.out.println("Pedido finalizado\n");
			} else {
				System.out.println("Opción incorrecta");
			}

		} while (opcion != 0);
	}

	public static double calcularTotal(int cantidades[]) {
		double total = 0;

		for (int i = 0; i < carta.length; i++) {
			total += carta[i].getPrecio() * cantidades[i];
		}
		return redondear(total);
	}

	// Texto con una línea por cada plato pedido
	public static String crearTicket(int cantidades[]) {
		String ticket = "";

		for (int i = 0; i < carta.length; i++) {
			if (cantidades[i] > 0) {
				double precioTotal = redondear(carta[i].getPrecio() * cantidades[i]);
				ticket += carta[i].getNombre() + " -- " + cantidades[i] + " -- " + precioTotal + " €\n";
			}
		}
		return ticket;
	}

	// Si tiene descuento guardado le pregunta si quiere usarlo.
	// Devuelve cuánto dinero se ahorra (0 si no lo usa).
	public static double preguntarDescuento(ClienteRefactorizado cliente, double total) throws IOException {
		if (cliente.getDescuento() == 0) {
			return 0;
		}

		System.out.println("Tienes un descuento guardado del " + cliente.getDescuento() + "%");
		System.out.println("¿Quieres usarlo ahora? (1 = Sí, 2 = No)");

		if (leerNumero() == 1) {
			double porcentaje = cliente.usarDescuento();
			return redondear(total * porcentaje / 100);
		}
		return 0;
	}

	// ================= LISTADO DE PEDIDOS =================

	public static void mostrarTodosLosPedidos() {
		System.out.println("========== TODOS LOS PEDIDOS ==========\n");

		double recaudado = 0;

		if (numClientes == 0) {
			System.out.println("Todavía no hay clientes\n");
		}

		for (int i = 0; i < numClientes; i++) {
			ClienteRefactorizado c = clientes[i];

			System.out.println(c.toString());
			System.out.println("");

			for (int j = 0; j < c.getNumPedidos(); j++) {
				System.out.println("--- Pedido " + (j + 1) + " ---");
				System.out.println(c.getPedido(j));
			}

			System.out.println("=======================================\n");
			recaudado += c.getGastoTotal();
		}

		System.out.println("TOTAL RECAUDADO: " + redondear(recaudado) + " €\n");
	}

	// ================= MÉTODOS AUXILIARES =================

	public static int leerNumero() throws IOException {
		return Integer.parseInt(entrada.readLine());
	}

	// Deja el número con 2 decimales
	public static double redondear(double numero) {
		return Math.round(numero * 100) / 100.0;
	}

}//fin class
