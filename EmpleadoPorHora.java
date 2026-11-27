//Empleados que cobra por horas trabajadas
public class EmpleadoPorHora extends Empleado {
	private int horasTrabajadas;
	
	//Guarda los datos base y las horas trabajadas
	public EmpleadoPorHora(String nombre, String apellido, String cedula, int cantidadHijos, int horasTrabajadas){
		super(nombre, apellido, cedula, cantidadHijos);
		this.horasTrabajadas = horasTrabajadas;
		
	}
	//Multiplica horas trabajadas por el valor de la hora
	public double calcularSueldo() {
		return horasTrabajadas * 100;
	}
	
}
