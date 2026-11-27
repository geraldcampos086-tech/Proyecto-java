// Subclase para empleados permanentes con salario mensual fijo y bono por hijo
public class EmpleadoPermanente extends Empleado {
    private int antiguedad;

    // Constructor con los datos base y los propios del empleado permanente
    public EmpleadoPermanente(String nombre, String apellido, String cedula, int cantidadHijos, int antiguedad) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.antiguedad = antiguedad;
    }

    // Calcula el sueldo sumando al salario base el bono por la cantidad de hijos
    public double calcularSueldo() {
        return 20000 + (cantidadHijos * 1000) + (antiguedad * 1000);
    }
}