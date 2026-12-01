package devstudio;


import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {

    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre,
                               double tarifaHora, boolean disponible,
                               double plusEspecialidad) {

        super(idEmpleado, nombre, tarifaHora, disponible);

        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== DESARROLLADOR SENIOR ===");
        System.out.println("ID: " + idEmpleado);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tarifa por hora: " + tarifaHora);
        System.out.println("Plus de especialidad: " + plusEspecialidad);
        System.out.println("Proyectos asignados: " + listaProyectos.size());
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        if (proyecto != null && !listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public ArrayList<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }
}
