//subclase para empleados que cobran por horas trabajadas
public class EmpleadoPorHora extends Empleado {
	private int horasTrabajadas;
	
	//Constructor que recibe lps datos base y los propios por hora
	public EmpleadoPorHora(String nombre, String apellido, String cedula, int cantidadHijos, int horasTrabajadas){
		super(nombre, apellido, cedula, cantidadHijos);
		this.horasTrabajadas = horasTrabajadas;
		
	}
	//Calcula el sueldo multiplicando horas por el valor de la hora
	public double calcularSueldo() {
		return horasTrabajadas * 100;
	}
	
}