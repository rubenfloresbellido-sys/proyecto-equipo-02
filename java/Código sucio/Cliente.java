package Entorno;

import java.util.ArrayList;

public class Cliente {

	//Atributos
	private String dni;
	private String nombre;
	private double gastoTotal;
	private double descuento; // porcentaje guardado (0, 5, 10 o 15)
	private ArrayList<String> historial;

	//Constructor
	public Cliente(String dni, String nombre) {
		this.dni = dni;
		this.nombre = nombre;
		this.gastoTotal = 0;
		this.descuento = 0;
		this.historial = new ArrayList<String>();
	}

	//Getters
	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public double getGastoTotal() {
		return gastoTotal;
	}

	public double getDescuento() {
		return descuento;
	}

	public ArrayList<String> getHistorial() {
		return historial;
	}

	//Métodos

	// Guarda el ticket del pedido y suma el dinero gastado
	public void añadirPedido(String ticket, double importe) {
		historial.add(ticket);
		gastoTotal += importe;
	}

	// Según lo que ha pagado en este pedido, gana un descuento.
	// Si ya tenía uno mayor guardado, se queda con el mayor.
	public void guardarDescuento(double importePagado) {
		int nuevo = 0;

		if (importePagado >= 60) {
			nuevo = 15;
		} else if (importePagado >= 40) {
			nuevo = 10;
		} else if (importePagado >= 20) {
			nuevo = 5;
		}

		if (nuevo > descuento) { 
			descuento = nuevo;
		}
	}

	// Devuelve el descuento guardado y lo deja a 0 (ya se ha gastado)
	public double usarDescuento() {
		double usado = descuento;
		descuento = 0;
		return usado;
	}

	public String toString() {
		return "DNI: " + dni +
				"\nNombre: " + nombre +
				"\nGasto total: " + gastoTotal + " €" +
				"\nDescuento guardado: " + descuento + "%" +
				"\nPedidos realizados: " + historial.size();
	}
}