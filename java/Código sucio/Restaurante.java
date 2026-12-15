package Entorno;

public class Restaurante {

	//Atributos
		private int codigo;
		private String nombre;
		private int cantidad;
		private static double Iva;
		private boolean disponible=false;
		private double precioProducto;
		
		//Constructor vacío
		public Restaurante() {
		this.codigo=0;
		this.nombre="";
		this.cantidad=0;
		this.precioProducto=0;
		}
		
		//Constructor completo
		public Restaurante(int codigo,String nombre, int cantidad, double precioProducto) {
			this.codigo=codigo;
			this.nombre=nombre;
			this.cantidad=cantidad;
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
			Restaurante.Iva = Iva;
		}

		public int getCantidad() {
			return cantidad;
		}

		public void setCantidad(int cantidad) {
			this.cantidad = cantidad;
		}
		
		public boolean isDisponible() {
			return disponible;
		}

		public void setDisponible(boolean disponible) {
			this.disponible = disponible;
		}
		
		
		//Métodos
		public Boolean ProductoDisponible () {
			if (cantidad<=0) {
				disponible=false;
			}else {
				disponible=true;
			}
			return (disponible);
		}
	
		public String toString () {
			return codigo+" " + nombre+ 
					"\nPrecio: "+precioProducto+"€\n"
					+"Cantidad restante: "+cantidad+"\n";
		}
	}//fin class