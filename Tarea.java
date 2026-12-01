package devstudio;


public class Tarea {

    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private Estado estado;
    private Empleado empleadoAsignado;

    public enum Estado {
        PENDIENTE,
        EN_PROCESO,
        FINALIZADA
    }

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = Estado.PENDIENTE;
        this.empleadoAsignado = null;
    }

    public void imputarHoras(int horas) {
        if (horas > 0) {
            horasReales += horas;

            if (horasReales >= horasEstimadas) {
                estado = Estado.FINALIZADA;
            } else {
                estado = Estado.EN_PROCESO;
            }
        }
    }

    public void asignarEmpleado(Empleado empleado) {
        this.empleadoAsignado = empleado;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null) {
            return 0;
        }

        return empleadoAsignado.calcularCosteJornada(horasReales);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public int getHorasReales() {
        return horasReales;
    }

    public Estado getEstado() {
        return estado;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}

