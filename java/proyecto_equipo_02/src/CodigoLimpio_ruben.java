

public class CodigoLimpio_ruben {
	//Atributos
	private int codigo;
	private String nombre;
	private int cantidad;
	private String categoria;
	private static double Iva;
	private double precioProducto;
	
	//Constructor vacío
	public CodigoLimpio_ruben() {
	this.codigo=0;
	this.nombre="";
	this.cantidad=0;
	this.categoria="";
	this.precioProducto=0;
	}
	
	//Constructor con codigo
	public CodigoLimpio_ruben(int codigo,String nombre, int cantidad, double precioProducto) {
		this.codigo=codigo;
		this.nombre=nombre;
		this.cantidad=cantidad;
		this.categoria = "";
		this.precioProducto=precioProducto;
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
	
	public String getCategoria() {
		return categoria;
	}
	
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrecioProducto() {
		return precioProducto;
	}

	public void setPrecioProducto(double precioProducto) {
		this.precioProducto = precioProducto;
	}
	
	public static double getIva() {
		return Iva;
	}

	public static void setIva(double Iva) {
		CodigoLimpio_ruben.Iva = Iva;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	//Método que vea si está disponible
	public Boolean ProductoDisponible () {
		if (cantidad<=0) {
			disponible=false;
		}else {
			disponible=true;
		}
		return (disponible);
	}

	public double calcularIVA  () {
		return (precioProducto*=IVA/100);
	}
	
	public String toString () {
		return codigo+" " + nombre+ 
				"\nPrecio: "+precioProducto+"€\n"
				+"Cantidad restante: "+cantidad+"\n";
	}
}

