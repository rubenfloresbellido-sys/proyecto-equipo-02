package Entorno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
	
		BufferedReader entrada = new BufferedReader (new InputStreamReader (System.in));
		
		CodigoLimpio comidas [] = new CodigoLimpio [15];
		int cantidadesPedido[]= new int[100];
		
		int opcion=0;
		
		comidas [0]  = new CodigoLimpio (1,  "Patatas bravas",       10, 6.5);
		comidas [1]  = new CodigoLimpio (2,  "Croquetas",            15, 8.5);
		comidas [2]  = new CodigoLimpio (3,  "Paella",               5, 14.0);
		comidas [3]  = new CodigoLimpio (4,  "Solomillo",            7, 18.5);
		comidas [4]  = new CodigoLimpio (5,  "Flamenquín",          14, 12.0);
		comidas [5]  = new CodigoLimpio (6,  "Tarta de queso",        5, 7.0);
		comidas [6]  = new CodigoLimpio (7,  "Ensaladilla rusa",     12, 7.5);
		comidas [7]  = new CodigoLimpio (8,  "Gazpacho",              9, 5.5);
		comidas [8]  = new CodigoLimpio (9,  "Tortilla de patatas",   8, 9.0);
		comidas [9]  = new CodigoLimpio (10, "Calamares a la romana",6, 11.5);
		comidas [10] = new CodigoLimpio (11, "Carrillada",           6, 15.0);
		comidas [11] = new CodigoLimpio (12, "Pincho moruno",        10, 8.0);
		comidas [12] = new CodigoLimpio (13, "Agua mineral",         25, 1.5);
		comidas [13] = new CodigoLimpio (14, "Coca-Cola",            20, 2.5);
		comidas [14] = new CodigoLimpio (15, "Cerveza",              18, 2.2);
		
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
		
		System.out.println("==========CUENTA==========");
		
		for (int i = 0; i<comidas.length; i++) {
			if (cantidadesPedido[i]>0) {
				double precioTotal = comidas[i].getPrecioProducto()* cantidadesPedido[i];
			
			System.out.println(comidas[i].getNombre()+" -- "+ cantidadesPedido[i]+ " -- "+precioTotal + " €");
			total+= precioTotal;
			}
		}
		
		System.out.println("--------------------------");
		System.out.println("TOTAL: "+total+" €");
		
	}//fin main

	public static String menu (CodigoLimpio[] comidas) {
		String resultado = "==========MENÚ=========\n\n";
				
		for (int i = 0; i< comidas.length; i++) {
			resultado+= comidas[i].toString()+"\n";
		}
		return resultado;
	}//fin método
	
	
}//fin class