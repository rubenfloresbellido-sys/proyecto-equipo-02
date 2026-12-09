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