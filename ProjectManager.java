package devstudio;


import java.util.ArrayList;

public class ProjectManager extends Empleado {

    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre,
                          double tarifaHora, boolean disponible,
                          double plusGestion) {

        super(idEmpleado, nombre, tarifaHora, disponible);

        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public void mostrarFicha() {
        System.out.println("=== PROJECT MANAGER ===");
        System.out.println("ID: " + idEmpleado);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tarifa por hora: " + tarifaHora);
        System.out.println("Plus de gestión: " + plusGestion);
        System.out.println("Proyectos liderados: "
                + listaProyectosLiderados.size());
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    public void aprobarPresupuesto() {
        System.out.println("Presupuesto aprobado para los proyectos.");
    }

    public void evaluarRiesgoProyecto() {
        System.out.println("Evaluando riesgos del proyecto.");
    }

    public void agregarProyectoLiderado(ProyectoSoftware proyecto) {
        if (proyecto != null
                && !listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion;
    }

    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }
}

