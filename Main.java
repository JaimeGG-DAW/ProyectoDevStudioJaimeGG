package devstudio;

public class Main {

    public static void main(String[] args) {

        // 1. Crear empleados
        ProjectManager manager = new ProjectManager(
                "PM01", "Carlos", 30.0, true, 10.0);

        DesarrolladorSenior senior = new DesarrolladorSenior(
                "DS01", "Laura", 25.0, true, 5.0);

        DesarrolladorJunior junior1 = new DesarrolladorJunior(
                "DJ01", "Pedro", 15.0, true, senior);

        DesarrolladorJunior junior2 = new DesarrolladorJunior(
                "DJ02", "Ana", 16.0, true, senior);

        // 2. Crear los proyectos
        ProyectoSoftware proyectoAlfa = new ProyectoSoftware(
                "Proyecto Alfa", "Cliente A", 10000.0, manager);

        ProyectoSoftware proyectoBeta = new ProyectoSoftware(
                "Proyecto Beta", "Cliente B", 15000.0, manager);

        // 3. Asignar empleados a los proyectos
        proyectoAlfa.agregarEmpleado(manager);
        proyectoAlfa.agregarEmpleado(senior);
        proyectoAlfa.agregarEmpleado(junior1);

        System.out.println("\nIntentando asignar el mismo Junior al proyecto Beta:");

        proyectoBeta.agregarEmpleado(manager);
        proyectoBeta.agregarEmpleado(senior);
        proyectoBeta.agregarEmpleado(junior1);

        // 4. Asignar tareas al proyecto Alfa
        Tarea tarea1 = new Tarea(
                "T01", "Diseño de la aplicación", 10);

        Tarea tarea2 = new Tarea(
                "T02", "Programación de la aplicación", 20);

        tarea1.asignarEmpleado(senior);
        tarea2.asignarEmpleado(junior1);

        tarea1.imputarHoras(10);
        tarea2.imputarHoras(8);

        proyectoAlfa.agregarTarea(tarea1);
        proyectoAlfa.agregarTarea(tarea2);

        // 5. Asignar una tarea al proyecto Beta
        Tarea tarea3 = new Tarea(
                "T03", "Pruebas del programa", 15);

        tarea3.asignarEmpleado(senior);
        tarea3.imputarHoras(5);

        proyectoBeta.agregarTarea(tarea3);

        // 6. Mostrar las fichas de los empleados
        junior2.mostrarFicha();

        // 7. Mostrar los informes
        proyectoAlfa.generarInforme();
        proyectoBeta.generarInforme();
    }
}

