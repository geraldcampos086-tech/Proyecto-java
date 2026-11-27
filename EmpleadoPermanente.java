// Empleado permanente con antigüedad y bono por hijos
public class EmpleadoPermanente extends Empleado {
    private int antiguedad;

    // Guarda los datos base y la antigüedad 
    public EmpleadoPermanente(String nombre, String apellido, String cedula, int cantidadHijos, int antiguedad) {
        super(nombre, apellido, cedula, cantidadHijos);
        this.antiguedad = antiguedad;
    }

    // Calcula sueldo base mas bono por hijos y antigüedad 
    public double calcularSueldo() {
        return 20000 + (cantidadHijos * 1000) + (antiguedad * 1000);
    }
}
