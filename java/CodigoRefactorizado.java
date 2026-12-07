package Entorno;

public class CodigoRefactorizado {

	private int codigo;
	private String nombre;
	private int cantidad;
	private static double iva;
	private boolean disponible;
	private double precioProducto;

	public CodigoRefactorizado() {
		this.codigo = 0;
		this.nombre = "";
		this.cantidad = 0;
		this.precioProducto = 0.0;
		this.disponible = false;
	}

	public CodigoRefactorizado(int codigo, String nombre, int cantidad, double precioProducto) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.cantidad = Math.max(0, cantidad);
		this.precioProducto = precioProducto;
		this.disponible = this.cantidad > 0;
	}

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
		this.cantidad = Math.max(0, cantidad);
		this.disponible = this.cantidad > 0;
	}

	public static double getIva() {
		return iva;
	}

	public static void setIva(double iva) {
		CodigoRefactorizado.iva = iva;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public double getPrecioProducto() {
		return precioProducto;
	}

	public void setPrecioProducto(double precioProducto) {
		this.precioProducto = precioProducto;
	}

	public boolean productoDisponible() {
		disponible = cantidad > 0;
		return disponible;
	}

	public boolean reservarUnidad() {
		if (!productoDisponible()) {
			return false;
		}
		cantidad--;
		disponible = cantidad > 0;
		return true;
	}

	@Override
	public String toString() {
		return codigo + " " + nombre +
				"\nPrecio: " + precioProducto + " €\n" +
				"Cantidad restante: " + cantidad + "\n";
	}
}