package devstudio;

public abstract class Empleado {

    // Atributos protegidos
    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;

    // Constructor
    public Empleado(String idEmpleado, String nombre,
                    double tarifaHora, boolean disponible) {

        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.tarifaHora = tarifaHora;
        this.disponible = disponible;
    }

    // Calcular coste de una jornada
    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora;
    }

    // Métodos abstractos
    public abstract void mostrarFicha();

    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);

    // Getters y setters

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}

