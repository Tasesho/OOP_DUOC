# Material de estudio: Programación Orientada a Objetos en Java

Este repositorio reúne tres evaluaciones prácticas desarrolladas durante el semestre. El ejemplo de dominio —la administración de cursos de capacitación— se mantiene para que puedas seguir cómo una misma idea crece desde un programa de consola hasta una aplicación gráfica y, finalmente, una aplicación conectada a una base de datos relacional.

El material está pensado como apoyo para estudiantes de la carrera: puedes leer cada etapa en orden, ejecutar el código y comparar cómo cambia la organización cuando aparecen una interfaz gráfica o una capa de persistencia. Los proyectos son ejercicios académicos; las notas de cada README ayudan a entender tanto las ideas logradas como algunos detalles que conviene revisar al practicar.

## Recorrido recomendado

1. [prueba1 — conceptos fundamentales de POO](prueba1/README.md): clases, objetos, herencia, abstracción, interfaces y colecciones en una aplicación de consola.
2. [prueba2 — JavaFX, Maven y archivos JSON](prueba2/README.md): interfaz de escritorio, FXML, controladores y persistencia local con Gson.
3. [prueba3 — SQL, JDBC y DAO](prueba3/README.md): base de datos relacional, consultas parametrizadas y separación del acceso a datos.

## Estructura del repositorio

- `prueba1/`: primera evaluación. El proyecto Java está dentro de `EvParcial/`.
- `prueba2/`: aplicación JavaFX con Maven y archivos JSON.
- `prueba3/`: aplicación JavaFX con Maven, JDBC y scripts SQL para MySQL y Oracle.

Cada prueba tiene su propio código y configuración; no forman un único proyecto Maven. Abre y ejecuta cada carpeta de proyecto por separado. Java, Maven, JavaFX y el motor SQL exactos se describen en el README correspondiente.

## Cómo estudiar este material

Empieza por el modelo (`Curso`, `CursoLibre` y `CursoCertificado`) y pregúntate qué datos y comportamientos comparten los tipos de curso. Luego sigue el flujo desde el punto de entrada hasta la interfaz y el almacenamiento. Como ejercicio, intenta añadir un tercer tipo de curso: observa qué clases deben cambiar en cada etapa y qué partes podrían diseñarse para que cambiar el almacenamiento no obligue a reescribir la ventana.
