//Subclase para empleados temporales que cobran por dias trabajados
public class EmpleadoTemporal extends Empleado {
	private String fechaIngreso;
	private String fechaFin;
	
	//Constructor con los datos base y los propios del empleado temporal
	public EmpleadoTemporal(String nombre, String apellido, String cedula, int cantidadHijos, String fechaIngreso, String fechaFin){
		super(nombre, apellido, cedula, cantidadHijos);
		this.fechaIngreso = fechaIngreso;
		this.fechaFin = fechaFin;
	}
	//calcula el sueldo multiplicando dias trabajados por pago por dia
	public double calcularSueldo(){
		return 18000 + (cantidadHijos* 1000);
	}
	
}