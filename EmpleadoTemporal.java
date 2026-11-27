//Empleado temporal con fecha de inicio y fin
public class EmpleadoTemporal extends Empleado {
	private String fechaIngreso;
	private String fechaFin;
	
	//Guarda los datos base y las fechas
	public EmpleadoTemporal(String nombre, String apellido, String cedula, int cantidadHijos, String fechaIngreso, String fechaFin){
		super(nombre, apellido, cedula, cantidadHijos);
		this.fechaIngreso = fechaIngreso;
		this.fechaFin = fechaFin;
	}
	//calcula sueldo base temporal mas bono por hijos
	public double calcularSueldo(){
		return 18000 + (cantidadHijos* 1000);
	}
	
}
