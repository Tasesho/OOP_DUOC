# Prueba 2 — JavaFX, Maven y persistencia JSON

Esta etapa convierte el ejemplo de cursos en una aplicación de escritorio. La ventana contiene un formulario para elegir el tipo de curso, ingresar sus datos y ver los registros en una tabla. Los datos se guardan en archivos JSON locales mediante Gson, así que pueden volver a cargarse cuando se inicia de nuevo la aplicación.

## Stack y herramientas

- **Java 21**: lenguaje y plataforma declarados por el proyecto.
- **JavaFX 21.0.6**: controles y componentes gráficos.
- **FXML**: formato XML para describir la vista.
- **Maven**: descarga dependencias y configura la ejecución.
- **Gson 2.10.1**: convierte objetos Java a JSON y JSON a objetos.
- **IntelliJ IDEA**: el repositorio incluye configuración del proyecto en `.idea/`; también puede importarse como proyecto Maven en otros IDE compatibles.
- **JSON en archivos**: almacenamiento local, no servidor de base de datos.

## Estructura de carpetas

- `pom.xml`: identidad del proyecto, versión de Java, dependencias JavaFX/Gson y plugin para ejecutar JavaFX.
- `src/main/java/cl/duoc/capacitacion/Launcher.java`: método `main` que inicia JavaFX. Es el `mainClass` configurado en Maven.
- `src/main/java/cl/duoc/capacitacion/App.java`: carga `main-view.fxml`, construye la escena y muestra la ventana.
- `src/main/java/cl/duoc/capacitacion/controller/MainController.java`: recibe eventos de la vista, valida formularios, crea los objetos del modelo y coordina los repositorios y la tabla.
- `src/main/java/cl/duoc/capacitacion/model/`: clases `Curso`, `CursoLibre`, `CursoCertificado` y la interfaz `ConDiploma`.
- `src/main/java/cl/duoc/capacitacion/dao/CursoDAO.java`: contrato genérico con operaciones para obtener y guardar listas.
- `src/main/java/cl/duoc/capacitacion/repository/`: implementaciones para leer y guardar cada tipo de curso con Gson.
- `src/main/java/cl/duoc/capacitacion/app/MainApp.java`: clase vacía presente en el proyecto; no participa en el arranque configurado.
- `src/main/resources/cl/duoc/capacitacion/view/main-view.fxml`: formulario, tabla, botones y vínculo con `MainController`.
- `src/main/resources/json/cursos_certificados.json` y `cursos_libres.json`: datos JSON de ejemplo/persistencia, separados por tipo.
- `.idea/`: metadatos de configuración de IntelliJ IDEA.
- `LEER_ANTES_REVISAR.md`: notas del proyecto que acompañan el código.

## Cómo se conectan FXML y Java

FXML describe qué controles aparecen y cómo se organizan, como una receta de la pantalla. El atributo `fx:controller` indica qué clase Java controla esa vista. Identificadores como `fx:id="txtCodigo"` se enlazan con campos anotados `@FXML` en `MainController`. A su vez, `onAction="#onRegistrarAction"` indica qué método ejecutar al hacer clic.

Al iniciar, `App` localiza el recurso mediante su ruta dentro de `src/main/resources` y `FXMLLoader` construye los controles. Luego JavaFX invoca `initialize()` en el controlador para preparar opciones, columnas y datos iniciales. Si un nombre `fx:id` o un método de evento no coincide con el controlador, la carga puede fallar; por eso conviene revisar ambos lados juntos al cambiar la vista.

## Maven e IntelliJ IDEA

`pom.xml` es el archivo que Maven lee para saber cómo compilar el proyecto y qué bibliotecas necesita. Las dependencias `javafx-controls` y `javafx-fxml` habilitan la interfaz; Gson habilita el manejo de JSON. El plugin `javafx-maven-plugin` configura la clase de inicio.

En IntelliJ IDEA, abre la carpeta `prueba2` o su `pom.xml`, acepta la importación Maven y espera que se resuelvan las dependencias. Desde la terminal, situado en `prueba2`, puedes iniciar con:

```bash
mvn javafx:run
```

También puedes ejecutar `Launcher` desde el IDE. Se requiere un JDK compatible (Java 21) y Maven, instalado o integrado en el IDE.

## JSON como persistencia

JSON es un formato de texto para representar datos estructurados. Por ejemplo, una lista de objetos se puede guardar como un arreglo con campos como código, duración y cupo. Los repositorios usan Gson para serializar listas al guardar y reconstruirlas al leer. `TypeToken` ayuda a indicarle a Java el tipo completo `List<CursoLibre>` o `List<CursoCertificado>`, que se pierde parcialmente por el borrado de tipos genéricos en tiempo de ejecución.

Los archivos se guardan en `src/main/resources/json/` usando rutas relativas al directorio de trabajo. Por eso, la ubicación desde donde se inicia la aplicación importa. A diferencia de una base de datos, un archivo JSON no ofrece consultas, usuarios, bloqueo concurrente ni integridad relacional: es una alternativa sencilla y visible para aprender persistencia.

## Conceptos de POO presentes

- **Encapsulamiento**: atributos privados, getters/setters y validaciones del modelo.
- **Abstracción**: `Curso` define campos comunes y métodos abstractos como `calcularCosto()` y `getTipo()`.
- **Herencia**: los dos tipos concretos reutilizan el estado de `Curso`.
- **Polimorfismo**: la tabla mantiene objetos bajo el tipo base `Curso` y solicita el tipo y costo a cada objeto concreto.
- **Interfaces**: `ConDiploma` establece una capacidad propia de los cursos certificados.
- **Genéricos**: `CursoDAO<T>` expresa operaciones de almacenamiento que trabajan con un tipo de curso.
- **Separación de responsabilidades**: el modelo representa reglas y datos, el controlador coordina la pantalla, y los repositorios manejan archivos.

## Flujo para orientarse en el código

`Launcher` → `App` → FXML y `MainController` → modelo → repositorio → archivo JSON. Para seguir el registro, busca `onRegistrarAction`; para el inicio y la lectura de registros, mira `initialize()` y `cargarDatosGuardados()`.

Como ejercicio de mejora, compara cómo el controlador reporta errores de validación y cómo los repositorios reaccionan ante errores de lectura/escritura. En los repositorios actuales, algunas excepciones de E/S se convierten en listas vacías o se ignoran; manejar y mostrar esos errores ayudaría a distinguir “archivo sin registros” de “no se pudo leer el archivo”.

## Retroalimentación de la evaluación

La evaluación obtuvo **5,9**, equivalente a **85,2 % del total ponderado**. El feedback destacó la interfaz completa, el comportamiento dinámico del formulario, las validaciones, la tabla observable y la separación general entre controlador, modelo y persistencia. Las observaciones siguientes son especialmente útiles para comprender qué cambia cuando una aplicación sale del entorno de desarrollo.

### Ubicación de los datos: recurso versus archivo de trabajo

Los repositorios actuales usan rutas bajo `src/main/resources/json/`. La evaluación pedía guardar los archivos JSON en la raíz del proyecto. La diferencia importa: `resources` está pensada principalmente para archivos que acompañan a la aplicación como recursos, mientras que los datos creados por el usuario deberían guardarse en una ubicación de trabajo adecuada. Al empaquetar la aplicación, la carpeta del código fuente puede no existir o no ser escribible. Por eso, una ruta que funciona al ejecutar desde el IDE no siempre sirve para una aplicación distribuida.

### No ocultar fallos de persistencia

El feedback señaló que los errores de escritura se silenciaban —incluido el comentario informal “lero lero candelero”—, así que el controlador podía informar éxito aunque el archivo no se hubiera actualizado. La capa de persistencia debe comunicar el fallo, por ejemplo propagando una excepción o devolviendo un resultado que permita distinguir éxito y error. El controlador puede entonces mostrar un mensaje claro y evitar que la interfaz aparente un estado distinto al guardado en disco. La misma pregunta guía sirve para lectura: ¿cómo se distingue un archivo sin registros de un archivo ilegible?

### DAO y Repository

Aunque las clases se llaman `Repository`, el feedback observó que realizan directamente la lectura y escritura de archivos, por lo que en esta solución se parecen más a DAOs. En la distinción explicada por la pauta, el **DAO** encapsula los detalles del almacenamiento; el **Repository** representa y administra una colección de objetos del dominio y puede apoyarse en un DAO para persistirla. El controlador, por su parte, debería coordinar la interfaz sin tener que construir y repartir listas por subtipo para guardar. Separar esas responsabilidades reduce el acoplamiento y hace más sencillo cambiar el mecanismo de persistencia.

Como ejercicio, podrías mover los datos generados a una ubicación externa, hacer que los errores de E/S lleguen al controlador y decidir qué clase mantiene la colección en memoria. Luego prueba tanto el flujo exitoso como los casos de archivo ausente, JSON inválido y error de escritura.
