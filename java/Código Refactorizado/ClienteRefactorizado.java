package Entorno;

public class ClienteRefactorizado {

	//Atributos
	private String dni;
	private String nombre;
	private double gastoTotal;
	private double descuento;            // porcentaje guardado (0, 5, 10 o 15)
	private String historialPedidos[];   // tickets de todos sus pedidos
	private int numPedidos;              // cuántos pedidos lleva

	//Constructor
	public ClienteRefactorizado(String dni, String nombre) {
		this.dni = dni;
		this.nombre = nombre;
		this.gastoTotal = 0;
		this.descuento = 0;
		this.historialPedidos = new String[50];
		this.numPedidos = 0;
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

	public int getNumPedidos() {
		return numPedidos;
	}

	// Devuelve el ticket del pedido número i (empezando en 0)
	public String getPedido(int i) {
		return historialPedidos[i];
	}

	//Métodos

	// Guarda el ticket del pedido y suma lo gastado
	public void añadirPedido(String ticket, double importe) {
		if (numPedidos < historialPedidos.length) {
			historialPedidos[numPedidos] = ticket;
			numPedidos++;
		}
		gastoTotal += importe;
	}

	// Según lo pagado en el pedido, gana un descuento.
	// Si ya tenía uno mayor guardado, se queda con el mayor.
	public void guardarDescuento(double importePagado) {
		int ganado = calcularDescuentoGanado(importePagado);

		if (ganado > descuento) {
			descuento = ganado;
		}
	}

	// Devuelve el descuento guardado y lo deja a 0 (ya se ha gastado)
	public double usarDescuento() {
		double usado = descuento;
		descuento = 0;
		return usado;
	}

	// Tabla de descuentos: aquí se cambian los importes y porcentajes
	private int calcularDescuentoGanado(double importe) {
		if (importe >= 60) {
			return 15;
		} else if (importe >= 40) {
			return 10;
		} else if (importe >= 20) {
			return 5;
		}
		return 0;
	}

	public String toString() {
		return "DNI: " + dni +
				"\nNombre: " + nombre +
				"\nGasto total: " + gastoTotal + " €" +
				"\nDescuento guardado: " + descuento + "%" +
				"\nPedidos realizados: " + numPedidos;
	}
}