package Entorno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class CodigoOriginal {
		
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