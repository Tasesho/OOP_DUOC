# Prueba 3 — SQL, JDBC y patrón DAO

La tercera etapa conserva el dominio de cursos y la interfaz JavaFX, pero cambia el almacenamiento: los registros pasan de archivos JSON a una base de datos relacional. La aplicación usa JDBC para conectarse, enviar consultas SQL y convertir filas de la base en objetos Java.

## Stack y herramientas

- **Java 21** y **JavaFX 21.0.5**: lenguaje y ventana de escritorio.
- **Maven**: dependencias y ejecución.
- **JDBC**: API de Java para conexiones y consultas SQL.
- **MySQL Connector/J 8.4.0**: controlador JDBC declarado en `pom.xml` para MySQL.
- **MySQL**: motor que coincide con la configuración actual de `ConexionBD`.
- **Oracle 19c o superior**: también existe un script SQL alternativo, pero para usar Oracle habría que configurar el controlador JDBC y la conexión correspondiente.
- **SQL**: definición de tablas, relaciones, restricciones y datos iniciales.

## Estructura de carpetas

- `pom.xml`: declara Java 21, JavaFX, el conector JDBC de MySQL y el plugin de ejecución JavaFX.
- `scripts/capacitacion_mysql.sql`: crea la base de datos `capacitacion`, las tablas y los tipos iniciales para MySQL.
- `scripts/capacitacion_oracle.sql`: versión del esquema para Oracle.
- `src/main/java/cl/duoc/capacitacion/Launcher.java` y `App.java`: inicio de la aplicación y carga de la vista.
- `src/main/java/cl/duoc/capacitacion/view/`: no existe como carpeta Java; la vista está bajo recursos, en `src/main/resources/cl/duoc/capacitacion/view/main-view.fxml`.
- `src/main/java/cl/duoc/capacitacion/model/`: `Curso`, `CursoLibre`, `CursoCertificado` e interfaz `ConDiploma`.
- `src/main/java/cl/duoc/capacitacion/controller/MainController.java`: formulario, tabla, validaciones y llamadas al DAO.
- `src/main/java/cl/duoc/capacitacion/dao/CursoDAO.java`: contrato de lectura, inserción, actualización y eliminación.
- `src/main/java/cl/duoc/capacitacion/dao/CursoDAOImpl.java`: implementación JDBC del contrato; contiene SQL parametrizado y el mapeo fila↔objeto.
- `src/main/java/cl/duoc/capacitacion/dao/PersistenciaException.java`: excepción de almacenamiento que traduce fallos de persistencia a mensajes entendibles por la aplicación.
- `src/main/java/cl/duoc/capacitacion/conexion/ConexionBD.java`: centraliza URL, usuario y clave y entrega conexiones.
- `src/main/resources/cl/duoc/capacitacion/view/main-view.fxml`: diseño de la ventana JavaFX.
- `.idea/`, `LEEME.txt` y `LEER_ANTES_REVISAR.md`: configuración del IDE y notas que acompañan la evaluación.

## Modelo relacional

El script crea dos tablas. `tipo_curso` es un catálogo con los tipos “Curso Certificado” y “Curso Libre”. `curso` guarda atributos comunes (ID, tipo, código, duración y cupo) y columnas opcionales para los datos específicos de cada subtipo. `id_tipo` referencia al catálogo mediante una clave foránea. El ID del curso se genera en la base de datos.

Las restricciones (`PRIMARY KEY`, `FOREIGN KEY`, `UNIQUE` y `CHECK`) ayudan a que la base rechace datos que no respeten ciertas reglas. Por ejemplo, la duración debe quedar entre 4 y 200 horas y el cupo debe ser mayor que cero. Como los campos específicos dependen del tipo, algunas columnas aceptan `NULL`.

**Atención al script MySQL:** comienza con `DROP DATABASE IF EXISTS capacitacion`; eso elimina una base de datos preexistente con ese nombre antes de crearla nuevamente. Ejecuta el script solo en una base de datos de práctica cuyos datos puedas reemplazar.

## Qué significa DAO

DAO viene de *Data Access Object* (objeto de acceso a datos). La idea es poner las operaciones de almacenamiento detrás de una interfaz. `CursoDAO` expresa qué puede hacer la aplicación —listar, insertar, actualizar y eliminar— sin obligar al controlador a conocer los detalles del SQL.

`CursoDAOImpl` cumple ese contrato con JDBC. Usa `PreparedStatement` y signos `?` para entregar los valores aparte del texto SQL, evitando construir consultas concatenando directamente los datos del formulario. Utiliza `try-with-resources` para cerrar conexiones y recursos JDBC aunque ocurra un error.

Cuando lee una fila, `mapearCurso` revisa `id_tipo` y crea un `CursoCertificado` o `CursoLibre`; después copia el ID generado en el objeto. Al insertar o actualizar, `cargarParametrosComunesYSubtipo` escribe los campos comunes y los particulares, dejando nulos los que no aplican al subtipo elegido.

## JDBC y conexión

`ConexionBD.getConnection()` llama a `DriverManager` y usa la URL, usuario y clave configurados en `ConexionBD`. En el estado actual, la URL apunta a `localhost:3306/capacitacion`, usuario `root` y clave vacía, configuración habitual de algunos laboratorios locales con MySQL. Para otra máquina o instalación, los valores deben coincidir con el servidor y el usuario reales. Evita publicar credenciales privadas en repositorios compartidos.

La base debe estar disponible y el script de su motor debe haberse ejecutado antes de usar operaciones CRUD. En IntelliJ, abre `prueba3` como proyecto Maven. Desde esa carpeta, `mvn javafx:run` ejecuta la aplicación. El README de la evaluación menciona `App` como clase Maven principal, mientras que también hay un `Launcher`; ambos forman parte del arranque, y el plugin actualmente declara `cl.duoc.capacitacion.App`.

## POO que conecta las capas

El modelo sigue usando encapsulamiento, abstracción, herencia, polimorfismo e interfaz. `Curso` es abstracta; las subclases implementan el costo y el tipo. `ConDiploma` expresa el comportamiento de diploma en el curso certificado.

Aquí aparece además una aplicación práctica de **programación contra una abstracción**: el controlador declara el campo como `CursoDAO` y lo instancia con `CursoDAOImpl`. De esa forma, el controlador pide operaciones a la interfaz. Una implementación alternativa podría cambiar el almacenamiento manteniendo el contrato, aunque necesitaría adaptar la configuración y el mapeo de datos.

## Ruta de estudio sugerida

Sigue esta secuencia: formulario (`MainController`) → interfaz (`CursoDAO`) → implementación (`CursoDAOImpl`) → conexión (`ConexionBD`) → tablas SQL. Después, recorre la lectura en sentido inverso: `ResultSet` → `mapearCurso` → objeto del modelo → fila de la tabla JavaFX.

Una buena práctica es añadir un nuevo atributo a un subtipo y rastrear todos los lugares afectados: constructor y validación del modelo, formulario, INSERT/UPDATE, lectura del `ResultSet` y columnas SQL. Este ejercicio enseña por qué separar responsabilidades reduce confusión, y también muestra que un cambio de modelo de datos puede requerir coordinación entre capas.

## Retroalimentación de la evaluación

La evaluación obtuvo **6,9**, equivalente a **98,8 % del total ponderado**, y fue aprobada. El feedback destacó que `CursoDAOImpl` implementa las cuatro operaciones del contrato, usa consultas parametrizadas y cierra recursos con `try-with-resources`. También valoró la reutilización de `cargarParametrosComunesYSubtipo`, el uso de `NULL` para atributos que no corresponden a cada subtipo, la recuperación de la clave generada y la comprobación de filas afectadas en actualización y eliminación.

### Cambios acotados y revisión de imports

La única décima descontada se relacionó con imports duplicados en `MainController`: al agregar la implementación se repitieron imports que ya estaban declarados. No impedía compilar, pero la instrucción era modificar solamente el punto marcado para asignar el DAO. Es una lección práctica sobre cambios pequeños: revisa el diff y las advertencias del IDE antes de entregar, y elimina imports duplicados o código accidental.

### Mensajes de error que también son parte del producto

La revisión encontró erratas en algunos mensajes, como “actuaizar”, “inbalido praa”, “sepudo” y “encontr”. Aunque describían la operación, esos textos se muestran a quien usa la ventana. Conviene releerlos y comprobar que indiquen con claridad qué falló. Es una forma sencilla de cuidar la experiencia y el acabado profesional de una aplicación.

### Distinguir `false` de `NULL` en JDBC

`ResultSet.getBoolean(...)` devuelve `false` tanto si la columna contiene falso como si contiene `NULL`. En este modelo, las columnas booleanas son nulas para los cursos libres, que no usan esos datos; por eso la ambigüedad no afecta al flujo esperado. En otros esquemas sí podría ocultar datos incompletos.

Para estudiar cómo distinguir ambos estados, revisa `ResultSet.wasNull()`: llama primero a `getBoolean("columna")` y consulta `wasNull()` inmediatamente después de esa lectura. Otra opción es leer la columna como objeto (`getObject`) y manejar explícitamente la posibilidad de que sea `null`. Así se puede representar por separado “no” (false) y “sin dato” (null).

El feedback también valoró el `LEEME` que explica cómo preparar la base y probar el escenario sin conexión. Documentar cómo reproducir tanto el camino normal como un fallo ayuda a otras personas a entender y verificar el proyecto.
