# Sistema de Gestión de Inventarios

**Actividad formativa 4. Proyecto Final en Línea**
Ingeniería en Desarrollo de Software, Tercer Tetramestre
Universidad Ciudadana de Nuevo León

| | |
|---|---|
| **Asignatura** | Programación Orientada a Objetos |

---

## 1. Introducción

En esta actividad hice un sistema de gestión de inventarios en Java usando IntelliJ IDEA. El propósito de la actividad es practicar el **polimorfismo**, que es poder usar un mismo método con diferentes tipos de objetos y que cada uno responda a su manera. Para lograrlo tuve que usar una clase abstracta llamada `Producto`, dos interfaces y tres clases hijas (`Electronico`, `Alimento` y `Ropa`).

La clase abstracta es el molde que comparten todos los productos (con atributos y métodos comunes), y las interfaces son habilidades extra que solo algunos productos tienen.

## 2. Desarrollo

### 2.1 Identificar los tipos de productos

Antes de escribir código leí varias veces las instrucciones y pensé qué cosas tienen en común todos los productos de una tienda. Me di cuenta de que todos tienen un código, un nombre, un precio y una cantidad en existencia. Eso iba a ir en la clase padre.

Después pensé en qué cosas son diferentes entre los tipos de productos que me sugerían las instrucciones:

- **Electrónico:** tiene garantía en meses, paga IVA del 16% y se le puede aplicar descuento.
- **Alimento:** tiene fecha de caducidad, lo consideré sin IVA (como los alimentos básicos) y no se le aplica descuento, pero sí puede caducar.
- **Ropa:** tiene talla, paga IVA del 16% y se le puede aplicar descuento.

Con eso decidí crear dos interfaces: `Descontable` (para `Electronico` y `Ropa`) y `Perecedero` (para `Alimento`), porque son comportamientos que no comparten todos los productos.

### 2.2 Diagrama de clases

Con lo anterior hice el diagrama de clases en Lucidchart para ver cómo se relacionaban las clases. La flecha continua con punta vacía significa herencia (`extends`) y la flecha punteada significa que la clase implementa una interfaz (`implements`).

![Diagrama de clases del sistema de gestión de inventarios](diagrama_clases.png)

## 3. Creación del proyecto en IntelliJ IDEA

Estructura final del proyecto:

```
Sistema Inventario_act4/
└── src/
    ├── Main.java
    ├── Producto.java
    ├── Descontable.java
    ├── Perecedero.java
    ├── Electronico.java
    ├── Alimento.java
    └── Ropa.java
```

## 4. Clase abstracta `Producto`

Primero hice la clase `Producto` con la palabra `abstract`. Le puse los atributos comunes como `protected` para que las clases hijas puedan usarlos directamente. Declaré dos métodos abstractos (`calcularPrecioFinal` y `mostrarDetalles`), que no llevan cuerpo porque cada hija los va a implementar a su manera. También agregué un método normal, `calcularValorInventario`, que ya trae su código y que las hijas heredan.

## 5. Interfaces

Creé las dos interfaces. Solo declaran el método, sin código, y las clases que las implementen están obligadas a escribirlo.

| Interfaz | Método | La implementan |
|---|---|---|
| `Descontable` | `void aplicarDescuento(double porcentaje)` | `Electronico`, `Ropa` |
| `Perecedero` | `boolean estaCaducado()` | `Alimento` |

## 6. Subclases

Creé las tres clases hijas con `extends Producto`. En cada constructor usé `super(...)` para mandarle al padre los atributos comunes. Cada una implementa `calcularPrecioFinal` y `mostrarDetalles` con su propia forma de hacerlo, y además las interfaces que le tocan con `implements`.

| Clase | Atributo propio | IVA | Interfaz |
|---|---|---|---|
| `Electronico` | `garantiaMeses` | 16% | `Descontable` |
| `Alimento` | `fechaCaducidad` | Sin IVA | `Perecedero` |
| `Ropa` | `talla` | 16% | `Descontable` |

## 7. Programa principal (`Main`)

En la clase `Main` creé un `ArrayList` de tipo `Producto` (la clase padre) y le agregué objetos de las tres subclases. Para el polimorfismo recorro la lista con un `for` y llamo a `p.mostrarDetalles()`: Java ejecuta la versión que le corresponde a cada objeto aunque la variable sea de tipo `Producto`. Lo mismo pasa con `calcularValorInventario()`, que usa `calcularPrecioFinal()` de cada hija.

También usé `instanceof` para revisar qué interfaz implementa cada objeto: el descuento solo se aplica a los que son `Descontable` y la revisión de caducidad solo a los `Perecedero`.

## 8. Ejecución del sistema

Salida del programa en la consola de IntelliJ IDEA:

```
===== INVENTARIO COMPLETO =====
[ELECTRÓNICO] E001 - Laptop
   Precio final: $13920.00 | Existencia: 5 | Garantía: 12 meses
[ELECTRÓNICO] E002 - Audífonos
   Precio final: $928.00 | Existencia: 20 | Garantía: 6 meses
[ALIMENTO] A001 - Leche entera 1L
   Precio final: $28.50 | Existencia: 40 | Caduca: 2026-12-08
[ALIMENTO] A002 - Yogurt natural
   Precio final: $15.00 | Existencia: 25 | Caduca: 2026-11-26 (¡CADUCADO!)
[ROPA] R001 - Playera deportiva
   Precio final: $290.00 | Existencia: 30 | Talla: M
[ROPA] R002 - Chamarra
   Precio final: $1044.00 | Existencia: 10 | Talla: L

===== VALOR DEL INVENTARIO POR PRODUCTO =====
Laptop: $69600.00
Audífonos: $18560.00
Leche entera 1L: $1140.00
Yogurt natural: $375.00
Playera deportiva: $8700.00
Chamarra: $10440.00
VALOR TOTAL DEL INVENTARIO: $108815.00

===== APLICANDO 10% DE DESCUENTO =====
Descuento aplicado a: Laptop -> nuevo precio final $12528.00
Descuento aplicado a: Audífonos -> nuevo precio final $835.20
Descuento aplicado a: Playera deportiva -> nuevo precio final $261.00
Descuento aplicado a: Chamarra -> nuevo precio final $939.60

===== REVISIÓN DE CADUCIDAD =====
Leche entera 1L -> En buen estado
Yogurt natural -> CADUCADO

Process finished with exit code 0
```

> Las fechas de caducidad se calculan a partir del día en que se ejecuta el programa, por lo que pueden variar.