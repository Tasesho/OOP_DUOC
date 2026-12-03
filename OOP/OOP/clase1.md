# clase1
## Programación Orientada a Objetos en Java

> [!NOTE]
> **Conceptos clave**
> 
> *   Programación Orientada a Objetos (POO)
> *   Clase
> *   Objeto
> *   Atributos
> *   Métodos
> *   Constructores
> *   `this`
> *   Encapsulamiento
> *   Modificadores de acceso
> *   Herencia
> *   Polimorfismo
> *   Abstracción
> *   Diagramas de clases

* * *

## 1\. ¿Qué es la POO?

La **Programación Orientada a Objetos (POO)** es un paradigma de programación que organiza un programa utilizando **objetos**.

Estos objetos representan elementos del mundo real o conceptos abstractos y contienen:

*   **Datos** → atributos
*   **Comportamientos** → métodos

> La POO busca representar entidades del problema mediante objetos que contienen tanto sus datos como las operaciones que pueden realizar.

### Ejemplo

Un sistema universitario podría representar a un estudiante mediante un objeto:

```
Estudiante estudiante = new Estudiante();
```

Este objeto podría tener:

```
Atributos:
- nombre
- rut
- edad
- carrera

Métodos:
- estudiar()
- asistirClase()
- mostrarInformacion()
```

* * *

## 2\. Clase vs. Objeto

Uno de los conceptos fundamentales de la POO es distinguir entre **clase** y **objeto**.

## Clase

Una **clase** es una plantilla o molde que define las características y comportamientos que tendrán sus objetos.

Por ejemplo:

```
public class Persona {

    String nombre;
    int edad;

    void saludar() {
        System.out.println("Hola");
    }
}
```

La clase `Persona` define:

*   Un atributo `nombre`
*   Un atributo `edad`
*   Un método `saludar()`

Sin embargo, la clase por sí sola no representa una persona específica.

* * *

## Objeto

Un **objeto** es una instancia concreta de una clase.

```
Persona persona1 = new Persona();
Persona persona2 = new Persona();
```

Aquí tenemos **dos objetos diferentes** creados a partir de la misma clase.

```
              CLASE
             Persona
                │
        ┌───────┴───────┐
        ▼               ▼
     Objeto 1         Objeto 2
    persona1         persona2
```

Cada objeto puede tener sus propios valores:

```
persona1.nombre = "Juan";
persona1.edad = 20;

persona2.nombre = "María";
persona2.edad = 22;
```

> La clase es el molde; el objeto es una instancia creada a partir de ese molde.

* * *

## 3\. Atributos

Los **atributos** representan las características o propiedades que posee un objeto.

En Java, normalmente se declaran como variables dentro de una clase.

```
public class Persona {

    String nombre;
    int edad;
    double altura;

}
```

En este caso:

<figure class="table"><table><thead><tr><th>Atributo</th><th>Tipo</th></tr></thead><tbody><tr><td><code>nombre</code></td><td><code>String</code></td></tr><tr><td><code>edad</code></td><td><code>int</code></td></tr><tr><td><code>altura</code></td><td><code>double</code></td></tr></tbody></table></figure>

Cada objeto puede tener valores diferentes para sus atributos.

```
Persona persona1 = new Persona();
Persona persona2 = new Persona();

persona1.nombre = "Juan";
persona2.nombre = "Pedro";
```

Aunque ambos objetos pertenecen a la misma clase, **cada uno mantiene su propio estado**.

* * *

## 4\. Métodos en POO

Los **métodos** representan los comportamientos o acciones que puede realizar un objeto.

```
public class Persona {

    String nombre;

    void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
}
```

El método:

```
saludar()
```

representa un comportamiento de la clase `Persona`.

Podemos ejecutarlo:

```
Persona persona = new Persona();

persona.nombre = "Juan";
persona.saludar();
```

Resultado:

```
Hola, soy Juan
```

* * *

## Métodos con parámetros

Los métodos pueden recibir información:

```
void saludarPersona(String nombre) {
    System.out.println("Hola " + nombre);
}
```

Uso:

```
saludarPersona("Juan");
```

* * *

## Métodos con retorno

También pueden devolver un valor:

```
int sumar(int a, int b) {
    return a + b;
}
```

Uso:

```
int resultado = sumar(10, 20);
```

En este caso:

```
10 + 20 = 30
```

> Los métodos permiten definir qué puede hacer un objeto.

* * *

## 5\. Constructores

Un **constructor** es un método especial utilizado para **inicializar un objeto cuando este es creado**.

Tiene algunas características particulares:

*   Tiene el mismo nombre que la clase.
*   No posee tipo de retorno.
*   Se ejecuta al utilizar `new`.

### Ejemplo

```
public class Persona {

    String nombre;
    int edad;

    Persona() {
        nombre = "Sin nombre";
        edad = 0;
    }
}
```

Al crear el objeto:

```
Persona persona = new Persona();
```

El constructor se ejecuta automáticamente.

* * *

## 6\. Constructor vacío

Un **constructor vacío** es un constructor que no recibe parámetros.

```
Persona() {
}
```

También puede utilizarse para establecer valores iniciales:

```
Persona() {
    nombre = "Desconocido";
    edad = 0;
}
```

### Constructor con parámetros

También podemos recibir información al crear el objeto:

```
Persona(String nombre, int edad) {
    this.nombre = nombre;
    this.edad = edad;
}
```

Entonces:

```
Persona persona = new Persona("Juan", 20);
```

> **Importante**
> 
> Si no declaramos ningún constructor, Java proporciona automáticamente un **constructor por defecto sin parámetros**.
> 
> Sin embargo, si declaramos nuestro propio constructor, Java **ya no genera automáticamente** ese constructor sin parámetros.

* * *

## 7\. \`this\` en Java

La palabra clave `**this**` hace referencia al **objeto actual**.

Es especialmente útil cuando un parámetro tiene el mismo nombre que un atributo.

```
public class Persona {

    String nombre;
    int edad;

    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
}
```

Aquí existen dos variables llamadas `nombre`:

```
this.nombre
     ↑
atributo del objeto

nombre
     ↑
parámetro del constructor
```

Por lo tanto:

```
this.nombre = nombre;
```

significa:

> "Asigna el valor del parámetro `nombre` al atributo `nombre` del objeto actual."

> `this` hace referencia a la instancia actual del objeto.

* * *

## 8\. Encapsulamiento

El **encapsulamiento** consiste en proteger el estado interno de un objeto, controlando cómo se accede y modifica.

Una práctica común es:

1.  Declarar los atributos como `private`.
2.  Proporcionar métodos públicos para acceder o modificar esos atributos.

```
public class Persona {

    private String nombre;
    private int edad;

}
```

Ahora los atributos no pueden ser modificados directamente desde fuera de la clase.

En lugar de:

```
persona.edad = -50;
```

podemos controlar el acceso mediante métodos:

```
public void setEdad(int edad) {

    if (edad >= 0) {
        this.edad = edad;
    }

}
```

Y obtener el valor mediante:

```
public int getEdad() {
    return edad;
}
```

> El encapsulamiento permite controlar cómo se accede y modifica el estado interno de un objeto.

* * *

## 9\. Modificadores de Acceso

Los modificadores de acceso determinan **quién puede acceder** a una clase, atributo o método.

<figure class="table"><table><thead><tr><th>Modificador</th><th style="text-align:center;">Misma clase</th><th style="text-align:center;">Mismo paquete</th><th style="text-align:center;">Subclase</th><th style="text-align:center;">Cualquier clase</th></tr></thead><tbody><tr><td><code>private</code></td><td style="text-align:center;">Sí</td><td style="text-align:center;">No</td><td style="text-align:center;">No</td><td style="text-align:center;">No</td></tr><tr><td><em>(sin modificador)</em></td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí*</td><td style="text-align:center;">No</td></tr><tr><td><code>protected</code></td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td><td style="text-align:center;">No*</td></tr><tr><td><code>public</code></td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td><td style="text-align:center;">Sí</td></tr></tbody></table></figure>

> **Idea clave**
> 
> `private` → acceso restringido `public` → acceso desde cualquier lugar permitido `protected` → acceso relacionado con herencia y paquete sin modificador → acceso dentro del mismo paquete

### Ejemplo

```
public class Persona {

    private String nombre;

    public void saludar() {
        System.out.println("Hola");
    }

}
```

* * *

## 10\. Herencia en Java

La **herencia** permite crear una clase nueva a partir de otra clase existente.

La clase nueva puede reutilizar atributos y métodos de la clase original.

En Java se utiliza la palabra clave:

```
extends
```

### Ejemplo

```
public class Animal {

    void comer() {
        System.out.println("El animal está comiendo");
    }

}
```

Podemos crear:

```
public class Perro extends Animal {

    void ladrar() {
        System.out.println("Guau");
    }

}
```

Ahora `Perro` posee su propio método:

```
ladrar()
```

pero también puede utilizar:

```
comer()
```

porque lo heredó de `Animal`.

```
        Animal
           │
        extends
           │
           ▼
         Perro
```

> La herencia permite reutilizar y especializar código existente.

* * *

## 11\. Polimorfismo

El **polimorfismo** significa literalmente "muchas formas".

En POO permite que una misma referencia pueda representar objetos de diferentes clases relacionadas mediante herencia.

### Ejemplo

```
Animal animal;

animal = new Perro();
```

Aunque la variable es de tipo `Animal`, el objeto real es un `Perro`.

Esto permite trabajar con diferentes tipos de objetos mediante una interfaz común.

* * *

## Sobrescritura de métodos

Una clase hija puede modificar el comportamiento heredado utilizando `@Override`.

```
public class Animal {

    void hacerSonido() {
        System.out.println("Sonido");
    }

}
```

```
public class Perro extends Animal {

    @Override
    void hacerSonido() {
        System.out.println("Guau");
    }

}
```

Entonces:

```
Animal animal = new Perro();

animal.hacerSonido();
```

Resultado:

```
Guau
```

> El método que se ejecuta depende del tipo real del objeto.

* * *

## 12\. Abstracción

La **abstracción** consiste en representar únicamente los aspectos relevantes de un objeto, ocultando los detalles innecesarios de implementación.

Por ejemplo, al utilizar:

```
auto.encender();
```

no necesitamos saber exactamente cómo funciona internamente el motor para utilizar el método.

```
Usuario
   │
   │ encender()
   ▼
┌───────────────┐
│     AUTO      │
├───────────────┤
│ Motor         │
│ Combustión    │
│ Batería       │
│ Sensores      │
│ ...           │
└───────────────┘
       ↑
       │
  detalles
  internos
  ocultos
```

> La abstracción permite utilizar una funcionalidad sin necesidad de conocer todos sus detalles internos.

* * *

## 13\. Diagramas de Clases

Los **diagramas de clases** permiten representar visualmente la estructura de un sistema orientado a objetos.

Una clase suele representarse mediante tres secciones:

```
┌──────────────────────────┐
│        PERSONA           │
├──────────────────────────┤
│ - nombre : String        │
│ - edad : int             │
├──────────────────────────┤
│ + getNombre() : String   │
│ + setNombre() : void     │
│ + saludar() : void       │
└──────────────────────────┘
```

### Convención de visibilidad

<figure class="table"><table><thead><tr><th>Símbolo</th><th>Modificador</th></tr></thead><tbody><tr><td><code>+</code></td><td><code>public</code></td></tr><tr><td><code>-</code></td><td><code>private</code></td></tr><tr><td><code>#</code></td><td><code>protected</code></td></tr><tr><td><code>~</code></td><td>package/default</td></tr></tbody></table></figure>

* * *

## Encapsulamiento en un diagrama de clases

Por ejemplo:

```
┌────────────────────────────┐
│          PERSONA           │
├────────────────────────────┤
│ - nombre : String          │
│ - edad : int               │
├────────────────────────────┤
│ + getNombre() : String     │
│ + setNombre() : void       │
│ + getEdad() : int          │
│ + setEdad() : void         │
└────────────────────────────┘
```

Los atributos aparecen como:

```
-
```

porque son `private`.

Mientras que los métodos de acceso aparecen como:

```
+
```

porque son `public`.

> El diagrama de clases permite visualizar la estructura y el nivel de acceso de los componentes de una clase.

* * *

## 14\. Conclusiones — POO

La Programación Orientada a Objetos permite organizar un programa mediante **clases y objetos**.

Los conceptos fundamentales estudiados son:

```
Clase
  │
  ├── Atributos
  ├── Métodos
  └── Constructores
          │
          ▼
       Objetos
```

Y sus principales principios:

<figure class="table"><table><thead><tr><th>Concepto</th><th>Idea</th></tr></thead><tbody><tr><td><strong>Encapsulamiento</strong></td><td>Proteger y controlar el acceso al estado</td></tr><tr><td><strong>Herencia</strong></td><td>Reutilizar y especializar clases</td></tr><tr><td><strong>Polimorfismo</strong></td><td>Permitir múltiples formas de comportamiento</td></tr><tr><td><strong>Abstracción</strong></td><td>Ocultar detalles innecesarios</td></tr></tbody></table></figure>

> La POO busca modelar un problema mediante objetos que poseen estado y comportamiento.

* * *

## Siguiente Tema

## Tipos de Datos y Operadores en Java

> [!NOTE]
> **Contenido de la siguiente parte de la clase**
> 
> *   Tipos de datos
> *   Tipos primitivos vs. tipos de referencia
> *   Operadores aritméticos
> *   Operadores de comparación
> *   Operadores lógicos
> *   Precedencia de operadores
> *   Elegir el operador correcto
> *   Ejemplos combinados
> *   Errores comunes
> *   Buenas prácticas en Java
> *   Conclusión

* * *

## 15\. Tipos de Datos en Java

Un **tipo de dato** determina qué clase de valor puede almacenar una variable y qué operaciones pueden realizarse sobre ese valor.

En Java existen dos grandes categorías:

```
Tipos de datos
│
├── Primitivos
│
└── Referencia
```

* * *

## 16\. Tipos Primitivos vs. Tipos de Referencia

## Tipos Primitivos

Java posee **8 tipos de datos primitivos**:

<figure class="table"><table><thead><tr><th>Tipo</th><th>Descripción</th><th>Ejemplo</th></tr></thead><tbody><tr><td><code>byte</code></td><td>Entero pequeño</td><td><code>byte edad = 20;</code></td></tr><tr><td><code>short</code></td><td>Entero corto</td><td><code>short numero = 1000;</code></td></tr><tr><td><code>int</code></td><td>Entero</td><td><code>int edad = 20;</code></td></tr><tr><td><code>long</code></td><td>Entero largo</td><td><code>long poblacion = 8000000L;</code></td></tr><tr><td><code>float</code></td><td>Decimal de precisión simple</td><td><code>float precio = 10.5f;</code></td></tr><tr><td><code>double</code></td><td>Decimal de precisión doble</td><td><code>double precio = 10.5;</code></td></tr><tr><td><code>char</code></td><td>Un carácter</td><td><code>char letra = 'A';</code></td></tr><tr><td><code>boolean</code></td><td>Verdadero o falso</td><td><code>boolean activo = true;</code></td></tr></tbody></table></figure>

> Los tipos primitivos representan valores básicos directamente.

* * *

## Tipos de Referencia

Los tipos de referencia almacenan una **referencia a un objeto**.

Algunos ejemplos:

*   `String`
*   Arrays
*   Clases
*   Interfaces
*   Objetos
*   `Integer`
*   `Double`
*   `Boolean`

Ejemplo:

```
String nombre = "Benjamin";

Persona persona = new Persona();
```

En este caso:

```
nombre
  │
  ▼
"Benjamin"

persona
  │
  ▼
┌─────────────┐
│   Persona   │
└─────────────┘
```

> **Diferencia fundamental**
> 
> **Primitivo:** representa un valor básico.
> 
> **Referencia:** representa una referencia hacia un objeto.

* * *

## 17\. Operadores Aritméticos

Los operadores aritméticos permiten realizar operaciones matemáticas.

<figure class="table"><table><thead><tr><th>Operador</th><th>Operación</th><th>Ejemplo</th></tr></thead><tbody><tr><td><code>+</code></td><td>Suma</td><td><code>a + b</code></td></tr><tr><td><code>-</code></td><td>Resta</td><td><code>a - b</code></td></tr><tr><td><code>*</code></td><td>Multiplicación</td><td><code>a * b</code></td></tr><tr><td><code>/</code></td><td>División</td><td><code>a / b</code></td></tr><tr><td><code>%</code></td><td>Módulo / resto</td><td><code>a % b</code></td></tr></tbody></table></figure>

### Ejemplo

```
int a = 10;
int b = 3;

int suma = a + b;
int resta = a - b;
int multiplicacion = a * b;
int division = a / b;
int resto = a % b;
```

En el caso de:

```
10 % 3
```

el resultado es:

```
1
```

porque `10 / 3` deja un resto de `1`.

* * *

## 18\. Operadores de Comparación

Permiten comparar valores y producen un resultado `boolean`.

<figure class="table"><table><thead><tr><th>Operador</th><th>Significado</th></tr></thead><tbody><tr><td><code>==</code></td><td>Igual a</td></tr><tr><td><code>!=</code></td><td>Diferente de</td></tr><tr><td><code>&gt;</code></td><td>Mayor que</td></tr><tr><td><code>&lt;</code></td><td>Menor que</td></tr><tr><td><code>&gt;=</code></td><td>Mayor o igual</td></tr><tr><td><code>&lt;=</code></td><td>Menor o igual</td></tr></tbody></table></figure>

Ejemplo:

```
int edad = 20;

edad >= 18
```

Resultado:

```
true
```

> Los operadores de comparación producen valores booleanos: `true` o `false`.

* * *

## 19\. Operadores Lógicos

Los operadores lógicos permiten combinar expresiones booleanas.

<figure class="table"><table><thead><tr><th>Operador</th><th>Significado</th><th>&nbsp;</th><th>&nbsp;</th></tr></thead><tbody><tr><td><code>&amp;&amp;</code></td><td>AND</td><td>&nbsp;</td><td>&nbsp;</td></tr><tr><td>`</td><td>&nbsp;</td><td>`</td><td>OR</td></tr><tr><td><code>!</code></td><td>NOT</td><td>&nbsp;</td><td>&nbsp;</td></tr></tbody></table></figure>

### AND — `&&`

Ambas condiciones deben ser verdaderas.

```
edad >= 18 && tieneLicencia
```

### OR — `||`

Al menos una condición debe ser verdadera.

```
esEstudiante || esTrabajador
```

### NOT — `!`

Invierte el resultado lógico.

```
!activo
```

Si:

```
activo = true
```

entonces:

```
!activo = false
```

* * *

## 20\. Precedencia de Operadores

Cuando una expresión contiene varios operadores, Java debe determinar **en qué orden ejecutarlos**.

Ejemplo:

```
int resultado = 10 + 5 * 2;
```

La multiplicación tiene mayor precedencia que la suma:

```
10 + (5 * 2)

10 + 10

20
```

No se interpreta como:

```
(10 + 5) * 2
```

* * *

## Uso de paréntesis

Los paréntesis permiten establecer explícitamente el orden:

```
int resultado = (10 + 5) * 2;
```

Resultado:

```
30
```

> Cuando exista riesgo de confusión, utilizar paréntesis mejora la claridad del código.

* * *

## 21\. Elegir el Operador Correcto

Es importante utilizar el operador adecuado según lo que se desea realizar.

### ¿Quiero calcular?

Utilizar operadores aritméticos:

```
+
-
*
/
%
```

### ¿Quiero comparar?

Utilizar:

```
==
!=
>
<
>=
<=
```

### ¿Quiero combinar condiciones?

Utilizar:

```
&&
||
!
```

### Ejemplo

```
int edad = 20;
boolean estudiante = true;

edad >= 18 && estudiante
```

La expresión pregunta:

> "¿La persona tiene al menos 18 años **y además** es estudiante?"

* * *

## 22\. Ejemplos Combinados

Los operadores pueden utilizarse conjuntamente.

```
int edad = 20;
double promedio = 5.8;
boolean matriculado = true;

boolean puedeIngresar =
        edad >= 18 &&
        promedio >= 4.0 &&
        matriculado;
```

Aquí se combinan:

*   Comparaciones
*   Operadores lógicos
*   Variables de diferentes tipos

La expresión será `true` solamente si **todas las condiciones son verdaderas**.

* * *

## Otro ejemplo

```
int edad = 17;
boolean permiso = true;

boolean puedeConducir =
        edad >= 18 || permiso;
```

Como se utiliza `||`, basta con que una de las condiciones sea verdadera.

* * *

## 23\. Errores Comunes

## Confundir `=` con `==`

```
edad = 18;
```

`=` significa **asignación**.

Mientras que:

```
edad == 18
```

significa **comparación**.

> `=` asigna. `==` compara.

* * *

## Confundir `&&` con `||`

```
condicion1 && condicion2
```

requiere que ambas sean verdaderas.

Mientras que:

```
condicion1 || condicion2
```

requiere que al menos una sea verdadera.

* * *

## Comparar `String` utilizando `==`

Un error frecuente es:

```
String nombre = "Juan";

if (nombre == "Juan") {
}
```

Para comparar el contenido de cadenas se debe utilizar normalmente:

```
if (nombre.equals("Juan")) {
}
```

> Para comparar el contenido de objetos `String`, utiliza `.equals()` en lugar de `==`.

* * *

## División entre enteros

```
int resultado = 5 / 2;
```

El resultado será:

```
2
```

y no:

```
2.5
```

porque ambos operandos son enteros.

Para obtener un resultado decimal:

```
double resultado = 5.0 / 2;
```

Resultado:

```
2.5
```

* * *

## 24\. Buenas Prácticas en Java

Al escribir código Java es recomendable:

*   Utilizar nombres de variables descriptivos.
*   Mantener una indentación consistente.
*   Utilizar `private` para proteger atributos cuando corresponda.
*   Utilizar `this` para evitar ambigüedades.
*   Evitar expresiones excesivamente complejas.
*   Utilizar paréntesis cuando mejoren la claridad.
*   Evitar código duplicado.
*   Mantener métodos pequeños y con responsabilidades claras.
*   Utilizar convenciones de nombres de Java.

### Convención de nombres

Las clases utilizan **PascalCase**:

```
public class CuentaBancaria {
}
```

Las variables y métodos utilizan **camelCase**:

```
String nombreCompleto;

void mostrarInformacion() {
}
```

Las constantes suelen escribirse en **MAYÚSCULAS\_CON\_GUIONES\_BAJOS**:

```
static final double PI = 3.14159;
```

> El código debe estar escrito para que otras personas puedan entenderlo fácilmente, no solamente para que funcione.

* * *

## 25\. Conclusión — Tipos de Datos y Operadores

Java proporciona diferentes tipos de datos para representar información y diferentes operadores para trabajar con ella.

Los conceptos principales son:

```
Tipos de datos
│
├── Primitivos
│
└── Referencia

Operadores
│
├── Aritméticos
├── Comparación
└── Lógicos
```

Es fundamental comprender:

*   Qué tipo de dato estamos utilizando.
*   Qué operador necesitamos.
*   Cómo funciona la precedencia.
*   Cómo combinar operadores.
*   Qué errores son comunes.
*   Cómo escribir expresiones claras.

> Comprender los tipos de datos y operadores es fundamental para poder construir correctamente la lógica de cualquier programa Java.

* * *

## Resumen General de la Clase

<figure class="table"><table><thead><tr><th>Tema</th><th>Concepto fundamental</th></tr></thead><tbody><tr><td><strong>POO</strong></td><td>Organiza programas mediante objetos</td></tr><tr><td><strong>Clase</strong></td><td>Molde para crear objetos</td></tr><tr><td><strong>Objeto</strong></td><td>Instancia de una clase</td></tr><tr><td><strong>Atributo</strong></td><td>Estado o característica</td></tr><tr><td><strong>Método</strong></td><td>Comportamiento</td></tr><tr><td><strong>Constructor</strong></td><td>Inicializa objetos</td></tr><tr><td><code><strong>this</strong></code></td><td>Referencia al objeto actual</td></tr><tr><td><strong>Encapsulamiento</strong></td><td>Protege el estado interno</td></tr><tr><td><strong>Herencia</strong></td><td>Permite reutilizar y especializar clases</td></tr><tr><td><strong>Polimorfismo</strong></td><td>Una referencia puede representar diferentes objetos</td></tr><tr><td><strong>Abstracción</strong></td><td>Oculta detalles innecesarios</td></tr><tr><td><strong>Tipo primitivo</strong></td><td>Representa valores básicos</td></tr><tr><td><strong>Tipo referencia</strong></td><td>Hace referencia a objetos</td></tr><tr><td><strong>Operador aritmético</strong></td><td>Realiza cálculos</td></tr><tr><td><strong>Operador de comparación</strong></td><td>Compara valores</td></tr><tr><td><strong>Operador lógico</strong></td><td>Combina condiciones</td></tr><tr><td><strong>Precedencia</strong></td><td>Determina el orden de evaluación</td></tr></tbody></table></figure>

> **Mapa mental de la clase**
> 
> **POO**
> 
> → Clases → Objetos → Atributos → Métodos → Constructores → Encapsulamiento → Herencia → Polimorfismo → Abstracción
> 
> **Java**
> 
> → Tipos de datos → Operadores → Expresiones → Lógica → Buenas prácticas