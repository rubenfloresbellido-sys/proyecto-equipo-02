package Entorno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainRefactorizado {

	public static void main(String[] args) throws IOException {
		BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

		CodigoRefactorizado[] comidas = crearCarta();
		int[] cantidadesPedido = new int[comidas.length];
		int opcion = -1;

		System.out.println(menu(comidas));
		System.out.println("0 Terminar pedido\n");

		do {
			System.out.println("Elija el plato que vas a pedir:");
			opcion = leerEntero(entrada);

			if (opcion == 0) {
				System.out.println("Pedido finalizado\n");
			} else if (opcion >= 1 && opcion <= comidas.length) {
				int indice = opcion - 1;
				CodigoRefactorizado plato = comidas[indice];

				if (plato.reservarUnidad()) {
					cantidadesPedido[indice]++;
					System.out.println(plato.getNombre() + " añadido al pedido");
				} else {
					System.out.println("No quedan existencias");
				}
			} else if (opcion != Integer.MIN_VALUE) {
				System.out.println("Opción incorrecta");
			}
		} while (opcion != 0);

		System.out.println(generarCuenta(comidas, cantidadesPedido));
	}//fin main

	private static CodigoRefactorizado[] crearCarta() {
		return new CodigoRefactorizado[] {
			new CodigoRefactorizado(1,  "Patatas bravas",       10, 6.5),
			new CodigoRefactorizado(2,  "Croquetas",            15, 8.5),
			new CodigoRefactorizado(3,  "Paella",                5, 14.0),
			new CodigoRefactorizado(4,  "Solomillo",             7, 18.5),
			new CodigoRefactorizado(5,  "Flamenquín",           14, 12.0),
			new CodigoRefactorizado(6,  "Tarta de queso",        5, 7.0),
			new CodigoRefactorizado(7,  "Ensaladilla rusa",     12, 7.5),
			new CodigoRefactorizado(8,  "Gazpacho",              9, 5.5),
			new CodigoRefactorizado(9,  "Tortilla de patatas",   8, 9.0),
			new CodigoRefactorizado(10, "Calamares a la romana", 6, 11.5),
			new CodigoRefactorizado(11, "Carrillada",            6, 15.0),
			new CodigoRefactorizado(12, "Pincho moruno",        10, 8.0),
			new CodigoRefactorizado(13, "Agua mineral",         25, 1.5),
			new CodigoRefactorizado(14, "Coca-Cola",            20, 2.5),
			new CodigoRefactorizado(15, "Cerveza",              18, 2.2)
		};
	}

	private static int leerEntero(BufferedReader entrada) throws IOException {
		String linea = entrada.readLine();
		if (linea == null) {
			return 0;
		}
		try {
			return Integer.parseInt(linea.trim());
		} catch (NumberFormatException e) {
			System.out.println("Introduce un número válido.");
			return Integer.MIN_VALUE;
		}
	}

	public static String menu(CodigoRefactorizado[] comidas) {
		StringBuilder sb = new StringBuilder("==========MENÚ=========\n\n");
		for (CodigoRefactorizado comida : comidas) {
			sb.append(comida.toString()).append("\n");
		}
		return sb.toString();
	}

	public static String generarCuenta(CodigoRefactorizado[] comidas, int[] cantidadesPedido) {
		StringBuilder sb = new StringBuilder("==========CUENTA==========\n");
		double total = 0.0;

		for (int i = 0; i < comidas.length; i++) {
			if (cantidadesPedido[i] > 0) {
				double precioTotal = comidas[i].getPrecioProducto() * cantidadesPedido[i];
				sb.append(comidas[i].getNombre())
				  .append(" -- ")
				  .append(cantidadesPedido[i])
				  .append(" -- ")
				  .append(precioTotal)
				  .append(" €\n");
				total += precioTotal;
			}
		}

		sb.append("--------------------------\n");
		sb.append("TOTAL: ").append(total).append(" €");
		return sb.toString();
	}
}