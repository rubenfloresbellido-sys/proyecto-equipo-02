package Entorno;

public class Plato {

	//Atributos
	private int codigo;
	private String nombre;
	private int cantidad;
	private double precio;

	//Constructor vacío
	public Plato() {
		this.codigo = 0;
		this.nombre = "";
		this.cantidad = 0;
		this.precio = 0;
	}

	//Constructor completo
	public Plato(int codigo, String nombre, int cantidad, double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.precio = precio;
	}

	//Getters y setters
	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	//Métodos

	// Devuelve true si quedan unidades de este plato
	public boolean hayStock() {
		return cantidad > 0;
	}

	// Resta una unidad cuando alguien lo pide
	public void restarUnidad() {
		cantidad--;
	}

	public String toString() {
		return codigo + " " + nombre +
				"\nPrecio: " + precio + "€" +
				"\nCantidad restante: " + cantidad + "\n";
	}
}