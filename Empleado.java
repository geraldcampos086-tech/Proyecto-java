//Clase con los datos del empleado
public class Empleado{
	protected String nombre;
	protected String apellido;
	protected String cedula;
	protected int cantidadHijos;
	
    //Constructor para iniciar los datos basicos del empleado
	public Empleado(String nombre, String apellido, String cedula, int cantidadHijos){
		this.nombre = nombre;
		this.apellido = apellido;
		this.cedula = cedula;
		this.cantidadHijos = cantidadHijos;
	}
	// Metodos para obtener cada dato del empleado
	public String getnombre(){
		return nombre;
	}
	public String getapellido(){
		return apellido;
	}
	public String getcedula(){
		return cedula;
	}
	public int getcantidadHijos(){
		return cantidadHijos;
	}
	// Metodo base para que cada tipo de empleado pueda calcular su sueldo
	public double calcularSueldo(){
		return 0.0;
	}
}