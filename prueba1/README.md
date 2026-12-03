# Prueba 1 — Fundamentos de POO en Java

Esta prueba es el punto de partida del repositorio. Modela cursos de capacitación, calcula su costo y permite registrarlos, buscarlos y listarlos desde un programa de consola. Su valor como material de estudio está en que las ideas de orientación a objetos aparecen sin una interfaz gráfica ni una base de datos que distraigan del modelo.

## Estructura

El proyecto está en `EvParcial/` y usa una estructura Java sencilla, sin Maven:

- `EvParcial/src/App.java`: punto de entrada (`main`). Construye cursos, los registra, realiza búsquedas, lista resultados y solicita el cálculo de costos.
- `EvParcial/src/model/Curso.java`: clase abstracta con los datos compartidos: código, duración en horas y cupo.
- `EvParcial/src/model/CursoLibre.java`: curso libre; añade el número de inscritos y su regla de costo.
- `EvParcial/src/model/CursoCertificado.java`: curso certificado; añade entidad certificadora, estado de evaluación y estado del diploma.
- `EvParcial/src/model/GestorCapacitacion.java`: mantiene cursos en una lista, los registra, busca por código y los imprime.
- `EvParcial/src/service/conDiploma.java`: interfaz que describe las operaciones asociadas al diploma.
- `EvParcial/bin/`: archivos `.class` compilados que ya vienen en el proyecto. El código fuente para estudiar y editar está en `src/`.
- `EvParcial/.vscode/` y `EvParcial/README.md`: configuración e indicaciones iniciales del entorno de Visual Studio Code.

No hay un `pom.xml`: el ejercicio usa Java estándar y puede abrirse como proyecto Java sencillo en VS Code o en IntelliJ IDEA con un JDK instalado.

## Conceptos de POO que puedes observar

### Clases, objetos y encapsulamiento

Una clase define los datos y acciones de un tipo de objeto. Por ejemplo, `Curso` describe qué comparten los cursos; `new CursoLibre(...)` crea un objeto concreto. Los atributos están declarados `private`, de modo que otras clases no los modifican directamente. Los getters y setters ofrecen acceso controlado. En varios setters hay validaciones que rechazan datos no aceptables lanzando `IllegalArgumentException`.

### Abstracción y herencia

`Curso` es `abstract`: representa lo común, pero no se instancia directamente. Declara `calcularCosto()` como método abstracto y deja a cada subtipo decidir cómo calcular su propio costo. `CursoLibre` y `CursoCertificado` extienden `Curso` y reutilizan código compartido mediante `super(...)`.

### Polimorfismo

`GestorCapacitacion` almacena elementos como `Curso`, aunque en la práctica cada uno sea un `CursoLibre` o un `CursoCertificado`. El método redefinido `toString()` permite imprimir cada objeto con su tipo concreto. La misma idea se aplica a `calcularCosto()`: cada clase calcula según sus propias reglas.

### Interfaces

`conDiploma` define un contrato: un objeto que lo implemente debe poder informar y cambiar el estado del diploma. `CursoCertificado implements conDiploma`, mientras que un curso libre no necesita ese comportamiento. Las interfaces permiten expresar capacidades sin convertirlas en propiedades obligatorias de todos los cursos.

### Colecciones y excepciones

El gestor utiliza `List<Curso>` con una `ArrayList` para reunir objetos de tipos derivados en una misma colección. La búsqueda compara códigos ignorando mayúsculas y minúsculas. Si los parámetros están vacíos o no se encuentra un curso, se lanza una excepción con un mensaje explicativo.

## Reglas de negocio del ejemplo

- Curso certificado: costo base de $85.000; si la evaluación final no está al día, agrega 20%.
- Curso libre: costo base de $45.000; con 20 inscritos o más, agrega 10%.
- La duración pretende estar entre 4 y 200 horas; el cupo debe ser mayor que cero.

Los métodos `calcularCosto()` imprimen el total en consola en vez de devolverlo. Esa elección sirve para seguir el flujo inicial; en un diseño que vaya a reutilizar el resultado en distintas pantallas, suele ser más flexible devolver el valor y dejar que la interfaz decida cómo mostrarlo.

## Cómo ejecutar

Abre `prueba1/EvParcial` como proyecto Java y ejecuta `App`. En una terminal, desde `EvParcial`, también puedes compilar y ejecutar así:

```bash
javac -d bin src/App.java src/model/*.java src/service/*.java
java -cp bin App
```

Necesitas un JDK. Esta prueba no usa JavaFX, Maven, JSON ni SQL.

## Detalles útiles para revisar mientras estudias

El setter `setDuracion` de `Curso` tiene la condición `duracion < 4 && duracion > 200`. Un número no puede cumplir ambas condiciones a la vez, por lo que no rechaza duraciones fuera del rango. Para validar “menor que 4 o mayor que 200” se necesita `||` (OR). Este es un buen ejemplo para practicar pruebas de límites.

Además, `ListaCursos` es `static`, así que la lista se comparte entre todas las instancias de `GestorCapacitacion`. Considera qué efecto tendría crear dos gestores y si quieres que sus registros estén separados. Los nombres Java acostumbran usar `UpperCamelCase` para clases e interfaces (`ConDiploma`, por ejemplo); aquí el nombre `conDiploma` empieza con minúscula, aunque el programa pueda compilar.

## Retroalimentación de la evaluación

En la revisión se valoraron los comentarios explicativos del código y la sobreescritura de métodos. También se señalaron tres oportunidades para ampliar el ejercicio. Esta retroalimentación pertenece a la evaluación original y complementa el código que se encuentra en la carpeta.

### Sobreescritura y sobrecarga son ideas distintas

El proyecto sí **sobreescribe** métodos: por ejemplo, las subclases proporcionan su propia versión de `calcularCosto()` y `Curso` redefine `toString()`. Sobreescribir significa implementar en una subclase un método heredado con la misma firma.

La evaluación observó que no se incluyó **sobrecarga**. Sobrecargar significa definir varios métodos con el mismo nombre, pero con distintos parámetros. Por ejemplo, `registrarCurso(Curso curso)` podría complementarse con una versión que reciba también una categoría o datos adicionales, siempre que esa diferencia tenga sentido para el dominio. No es necesario sobrecargar por cumplir una cuota: lo importante es entender cuándo dos formas de llamar una operación son útiles.

### Validar más de un tipo de situación

El código lanza excepciones cuando recibe ciertos parámetros inválidos, pero la revisión recomendó pensar también en condiciones como una lista vacía o elementos `null` dentro de ella. Son casos diferentes: una lista vacía no tiene elementos para imprimir; una lista con un elemento nulo sí tiene un elemento, pero no se le pueden invocar métodos. Conviene decidir qué comportamiento se espera en cada caso y validarlo antes de recorrer o usar la colección.

### Entrada del usuario por consola

La pauta esperaba validaciones de datos ingresados mediante `Scanner`, pero esta versión construye sus cursos directamente en `App` con valores escritos en el código. Como ejercicio, puedes incorporar un `Scanner`, pedir código, duración y cupo, convertir los valores numéricos y manejar entradas que no se puedan convertir. Así podrás practicar la diferencia entre validar objetos ya creados y validar datos que todavía están llegando desde una persona.

La revisión no indica una nota para esta prueba en el feedback compartido.
