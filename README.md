
# Proyecto DevStudio S.L.

## 1. Descripción del proyecto

El proyecto consiste en desarrollar una aplicación Java para gestionar los proyectos, empleados y tareas de una empresa. 

## 2. Objetivos

- Aplicar la herencia entre clases.
- Utilizar clases abstractas.
- Aplicar encapsulación.
- Utilizar polimorfismo.
- Gestionar empleados y proyectos.
- Controlar las tareas y sus costes.
- Crear diagramas UML.

## 3. Estructura del proyecto

El proyecto está organizado en los siguientes archivos:

- Empleado.java: clase abstracta principal.
- DesarrolladorJunior.java: representa a los desarrolladores Junior.
- DesarrolladorSenior.java: representa a los desarrolladores Senior.
- ProjectManager.java: representa a los responsables de proyectos.
- Tarea.java: gestiona las tareas.
- ProyectoSoftware.java: gestiona los proyectos.
- Main.java: ejecuta y prueba el programa.

## 4. Funcionamiento

La aplicación permite:

- Crear empleados.
- Crear proyectos Alfa y Beta.
- Asignar empleados a los proyectos.
- Impedir que un desarrollador Junior trabaje en dos proyectos a la vez.
- Registrar tareas y horas trabajadas.
- Calcular el coste de las tareas.
- Calcular el progreso de los proyectos.
- Generar informes.

## 5. Tecnologías utilizadas

- Lenguaje de programación: Java.
- Entorno de desarrollo: Visual Studio Code.
- Diagramas UML: Visual Paradigm.
- Compilador: JDK.

## 6. Ejecución del programa

Para compilar el proyecto:


javac -d out src/devstudio/*.java


Para ejecutar el programa:


java -cp out devstudio.Main


## 7. Pruebas realizadas

Se han creado dos proyectos:

- Proyecto Alfa.
- Proyecto Beta.

Se ha comprobado que un desarrollador Junior no puede ser asignado a dos proyectos simultáneamente.

También se han probado los cálculos de costes, el progreso y la generación de informes.

## 8. Conclusión

Con este proyecto se han aplicado los principales conceptos de programación orientada a objetos en Java, creando una aplicación para gestionar empleados, proyectos y tareas.
