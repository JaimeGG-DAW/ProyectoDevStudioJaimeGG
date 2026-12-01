package devstudio;

public class DesarrolladorJunior extends Empleado {

    // Atributos propios
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    // Constructor
    public DesarrolladorJunior(String idEmpleado, String nombre,
                               double tarifaHora, boolean disponible,
                               DesarrolladorSenior tutorAsignado) {

        super(idEmpleado, nombre, tarifaHora, disponible);

        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    // Mostrar ficha del desarrollador Junior
    @Override
    public void mostrarFicha() {

        System.out.println("=== DESARROLLADOR JUNIOR ===");
        System.out.println("ID: " + idEmpleado);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tarifa por hora: " + tarifaHora);
        System.out.println("Disponible: " + disponible);

        if (tutorAsignado != null) {
            System.out.println("Tutor: " + tutorAsignado.getNombre());
        } else {
            System.out.println("Tutor: Sin asignar");
        }

        if (proyectoAsignado != null) {
            System.out.println("Proyecto: " +
                    proyectoAsignado.getNombreProyecto());
        } else {
            System.out.println("Proyecto: Sin asignar");
        }
    }

    // Comprobar si puede asignarse a un proyecto
    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {

        return proyectosActuales == 0 && proyectoAsignado == null;
    }

    // Getter del tutor
    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }

    // Setter del tutor
    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    // Getter del proyecto
    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    // Setter del proyecto con comprobación
    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) {

        if (proyectoAsignado != null
                && this.proyectoAsignado != null
                && this.proyectoAsignado != proyectoAsignado) {

            throw new IllegalStateException(
                    "ERROR: El desarrollador Junior ya tiene un proyecto asignado."
            );
        }

        this.proyectoAsignado = proyectoAsignado;
    }
}
