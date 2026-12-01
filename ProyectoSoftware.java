package devstudio;


import java.util.ArrayList;

public class ProyectoSoftware {

    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente,
                            double presupuestoMaximo,
                            ProjectManager managerResponsable) {

        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;

        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();

        if (managerResponsable != null) {
            managerResponsable.agregarProyectoLiderado(this);
        }
    }

    public void agregarEmpleado(Empleado empleado) {

        if (empleado == null) {
            System.out.println("No se puede añadir un empleado nulo.");
            return;
        }

        if (equipoTrabajo.contains(empleado)) {
            System.out.println("El empleado ya está en este proyecto.");
            return;
        }

        int proyectosActuales = 0;

        if (empleado instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) empleado;

            if (junior.getProyectoAsignado() != null) {
                proyectosActuales = 1;
            }
        } else if (empleado instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) empleado;
            proyectosActuales = senior.getListaProyectos().size();
        } else {
            proyectosActuales = 0;
        }

        if (!empleado.puedeAsignarseAProyecto(proyectosActuales)) {
            System.out.println("No se puede asignar a "
                    + empleado.getNombre()
                    + " al proyecto " + nombreProyecto);
            return;
        }

        equipoTrabajo.add(empleado);

        if (empleado instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) empleado;
            junior.setProyectoAsignado(this);
        }

        if (empleado instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) empleado;
            senior.agregarProyecto(this);
        }

        System.out.println(empleado.getNombre()
                + " asignado al proyecto " + nombreProyecto);
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null && !listaTareas.contains(tarea)) {
            listaTareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double costeTotal = 0;

        for (Tarea tarea : listaTareas) {
            costeTotal += tarea.calcularCosteTarea();
        }

        return costeTotal;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) {
            return 0;
        }

        int tareasFinalizadas = 0;

        for (Tarea tarea : listaTareas) {
            if (tarea.getEstado() == Tarea.Estado.FINALIZADA) {
                tareasFinalizadas++;
            }
        }

        return (double) tareasFinalizadas / listaTareas.size() * 100;
    }

    public void generarInforme() {
        System.out.println("\n================================");
        System.out.println("INFORME DEL PROYECTO");
        System.out.println("================================");

        System.out.println("Proyecto: " + nombreProyecto);
        System.out.println("Cliente: " + cliente);
        System.out.println("Presupuesto máximo: " + presupuestoMaximo);

        if (managerResponsable != null) {
            System.out.println("Manager: "
                    + managerResponsable.getNombre());
        }

        System.out.println("Empleados del equipo: "
                + equipoTrabajo.size());

        System.out.println("Número de tareas: " + listaTareas.size());

        System.out.println("Coste total: " + calcularCosteTotal());

        System.out.println("Progreso: "
                + calcularProgreso() + "%");

        System.out.println("================================");
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public ProjectManager getManagerResponsable() {
        return managerResponsable;
    }

    public ArrayList<Empleado> getEquipoTrabajo() {
        return equipoTrabajo;
    }

    public ArrayList<Tarea> getListaTareas() {
        return listaTareas;
    }
}
