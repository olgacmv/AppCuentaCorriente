# AppCuentaCorriente

Software de un cajero automático que gestiona cuentas corrientes: permite crear cuentas, consultar sus datos, abonar dinero y realizar cargos respetando reglas de validación sobre el saldo, y registra los 10 últimos movimientos de cada cuenta.

> Proyecto académico desarrollado para las **Evaluaciones Sumativas 1, 2 y 3** del ramo **Programación Orientada a Objetos (IF103)**, Instituto Profesional San Sebastián.

## Tecnologías

| Herramienta | Versión |
|---|---|
| Java (JDK) | 21 o superior (probado con Eclipse Temurin 21 y JDK 27) |
| Maven | Gestor de construcción del proyecto |
| IntelliJ IDEA | IDE de desarrollo |

## Estructura del proyecto

```
AppCuentaCorriente
├── pom.xml                         → Configuración de Maven
└── src/main/java
    ├── app
    │   ├── Main.java               → Clase principal: ejecuta los casos de prueba e inicia el cajero
    │   ├── Cajero.java             → Gestiona el menú interactivo y las cuentas
    │   └── DemostracionErrores.java → Demostraciones de errores lógicos, sintácticos, captura genérica frente a específica y niveles de excepciones
    ├── cuentas
    │   ├── CuentaCorriente.java    → Clase que modela una cuenta corriente y su registro de movimientos
    │   ├── Transaccion.java        → Interfaz: contrato que toda transacción debe cumplir
    │   ├── Movimiento.java         → Clase abstracta: datos comunes de un movimiento (tipo, fecha, monto)
    │   ├── Abono.java              → Subclase de Movimiento: suma el monto al saldo
    │   ├── Cargo.java              → Subclase de Movimiento: descuenta el monto más una comisión
    │   ├── SaldoInsuficienteException.java → Excepción de negocio: el cargo supera el saldo
    │   └── CuentaNoEncontradaException.java → Excepción de negocio: la cuenta no existe
    └── excepciones
        ├── ExcepcionNegocio.java   → Clase abstracta base de las excepciones
        ├── DatoInvalidoException.java → Dato ingresado no válido
        ├── FechaInvalidaException.java → Fecha inexistente o con formato incorrecto
        ├── Validador.java          → Métodos reutilizables para validar textos, números y fechas
        └── package-info.java       → Documentación de la librería
```

El código se separa en packages según su responsabilidad:

- **`cuentas`**: contiene la lógica del negocio, es decir, qué es una cuenta y qué puede hacer. Incluye la jerarquía de movimientos (interfaz, clase abstracta y subclases).
- **`app`**: contiene `Main`, que ejecuta los casos de prueba, y `Cajero`, que gestiona la interacción por consola. Ambas clases utilizan `CuentaCorriente` desde el package `cuentas`.
- **`excepciones`**: librería reutilizable de excepciones y validaciones; no depende de `cuentas` ni de `app`, por lo que puede copiarse a otro proyecto.

## Jerarquía de movimientos

```
«interface» Transaccion
        ▲ implements
«abstract» Movimiento   (tipo, fecha, monto)
        ▲ extends
   ┌────┴────┐
 Abono     Cargo (+ comisión)
```

| Clase | Tipo | Responsabilidad |
|---|---|---|
| `Transaccion` | Interfaz | Define el método `aplicarA(saldo)`, que toda transacción debe implementar. |
| `Movimiento` | Clase abstracta | Guarda los datos comunes (tipo `ABONO`/`CARGO`, fecha y monto), los valida en su constructor `protected` y no permite modificarlos (atributos `private final`, sin setters). |
| `Abono` | Subclase | Llama a `super(...)` y su `aplicarA` suma el monto al saldo. |
| `Cargo` | Subclase | Agrega el atributo `comision`; usa `this(...)` y `super(...)`; su `aplicarA` rechaza el cargo si el saldo no cubre el monto y la comisión. |

## Manejo de excepciones

Jerarquía de excepciones:

```
RuntimeException
└── ExcepcionNegocio (abstracta)
    ├── DatoInvalidoException
    ├── FechaInvalidaException
    ├── SaldoInsuficienteException
    └── CuentaNoEncontradaException
```

| Nivel | Excepciones | Ejemplo |
|---|---|---|
| Sistema | `NullPointerException`, `ArithmeticException`, `ArrayIndexOutOfBoundsException` | Referencia nula, división por cero o índice fuera del arreglo. |
| Aplicación | `DatoInvalidoException`, `FechaInvalidaException` | Dato ingresado inválido o fecha inexistente/con formato incorrecto. |
| Negocio | `SaldoInsuficienteException`, `CuentaNoEncontradaException` | Cargo superior al saldo o número de cuenta inexistente. |

Las excepciones personalizadas son no verificadas porque extienden `RuntimeException`; el compilador no obliga a capturarlas ni declararlas. `DatoInvalidoException` conserva la causa original, como `NumberFormatException` al convertir un texto no numérico.

Las fechas se validan en modo estricto con el formato `DD/MM/YYYY`, por lo que una fecha inexistente como `31/02/2026` se rechaza.

El cajero usa `try/catch` con capturas específicas y `finally` para mostrar el saldo; no usa `catch (Exception e)`. La captura genérica solo aparece en `DemostracionErrores` con fines demostrativos.

El cajero valida cada dato apenas se ingresa: el titular solo acepta letras y espacios, la fecha no puede ser futura ni anterior al último movimiento, y en los cargos se avisa de inmediato si la cuenta no tiene saldo o si el monto no alcanza.

## Clase `CuentaCorriente`

| Elemento | Descripción |
|---|---|
| `titular` (String) | Nombre del dueño de la cuenta. Obligatorio; solo letras y espacios. |
| `saldo` (Integer) | Opcional: si no se indica, parte en 0. Un saldo negativo lanza `DatoInvalidoException`. |
| Constructores | Dos constructores sobrecargados: solo con titular, o con titular y saldo inicial. |
| Setters | Permiten actualizar el titular y el saldo aplicando las validaciones correspondientes. |
| Validaciones reutilizables | `esTitularValido` es público y estático. El titular es obligatorio; un saldo nulo se convierte en 0 y uno negativo lanza `DatoInvalidoException`. |
| `toString` | `toString()` sobrescrito devuelve una representación textual de la cuenta; `toString(String moneda)` sobrecargado muestra el titular, saldo y moneda. |
| `abonar` | Suma una cantidad positiva al saldo y registra un `Abono`. Acepta una fecha opcional. Un monto inválido lanza `DatoInvalidoException`. |
| `cargar` | Descuenta una cantidad positiva y registra un `Cargo`. Si el cargo supera el saldo, lanza `SaldoInsuficienteException` y el saldo no cambia. |
| `cargar` con comisión | Sobrecarga que descuenta una cantidad positiva más una comisión positiva. Registra un único `Cargo` con su comisión. Si monto más comisión supera el saldo, lanza `SaldoInsuficienteException`. |
| Registro de movimientos | Array privado `Movimiento[]` de largo fijo (`MAX_MOVIMIENTOS = 10`). Al llenarse, descarta el más antiguo y conserva los 10 últimos. Solo cambia a través de `abonar` y `cargar`. |
| `getMovimientos` | Devuelve una copia del registro, para que no pueda modificarse desde fuera. |
| `getMovimiento(numero)` | Devuelve un movimiento contado desde 1; fuera de rango lanza `DatoInvalidoException`. |
| `validarFechaMovimiento` | Rechaza fechas futuras y anteriores al último movimiento, para que el registro quede en orden cronológico. Lanza `FechaInvalidaException`. |
| `validarSaldoSuficiente` | Permite al cajero avisar antes de pedir más datos si el saldo no alcanza. `Cargo.aplicarA` mantiene la validación como respaldo. |
| `imprimirMovimientos` | Muestra los movimientos registrados, del más antiguo al más reciente. |
| `imprimirResumenMovimientos` | Cuenta y totaliza abonos y cargos usando `instanceof`, y suma las comisiones mediante casting a `Cargo`. |

## Conceptos de POO aplicados

| Concepto | Dónde se aplica |
|---|---|
| Abstracción | Cada clase tiene una responsabilidad: la cuenta administra el saldo y el registro; el movimiento describe una transacción; el cajero interactúa con el usuario. |
| Encapsulamiento | Atributos `private`; movimientos inmutables (`private final`, sin setters); registro accesible solo mediante una copia. |
| Modificadores | `public` para lo que usan otras clases, `private` para datos y métodos internos, `protected` en el constructor de `Movimiento`, `static final` en `MAX_MOVIMIENTOS`, `abstract` en `Movimiento`. |
| Herencia | `Abono` y `Cargo` extienden `Movimiento`. |
| `super` y `this` | `super(...)` llama al constructor de `Movimiento`; `super.toString()` reutiliza su texto; `this(...)` encadena los constructores de `Cargo` y `CuentaCorriente`. |
| Polimorfismo | `aplicarA` se comporta distinto en `Abono` y `Cargo`; `CuentaCorriente` lo invoca sobre cualquier `Movimiento` (`aplicarYRegistrar`). |
| Tipos de instancia y casting | `instanceof` clasifica cada movimiento; el casting a `Cargo` permite leer su comisión. |
| Interfaces | `Transaccion` define el contrato común de las transacciones. |
| Excepciones personalizadas | Jerarquía `ExcepcionNegocio`, `throw` en las validaciones, `try/catch/finally` en el cajero. |

## Cómo ejecutar

**Desde IntelliJ IDEA**

1. Abrir la carpeta del proyecto (archivo `pom.xml` → *Open as Project*).
2. Configurar un JDK 21 o superior en *File > Project Structure > Project > SDK*.
3. Abrir `src/main/java/app/Main.java` y ejecutar con el botón ▶ junto al método `main`.

**Desde la terminal** (con Maven instalado)

```bash
mvn compile
java -cp target/classes app.Main
```

## Avance del proyecto

### Evaluación 1

- [x] **Etapa 1**: estructura del proyecto, atributos y constructores con validación
- [x] **Etapa 2**: métodos setters, validaciones reutilizables y `toString`
- [x] **Etapa 3**: métodos abonar y cargar, y sobrecarga con comisión
- [x] **Etapa 4**: menú interactivo del cajero con Scanner y ArrayList, y Main organizado en métodos

**Ajustes finales**, detectados al revisar y probar el programa:

- [x] **Validación inmediata del titular**: el cajero rechaza un titular vacío apenas se ingresa, antes de pedir el saldo (`esTitularValido`).
- [x] **Sobrecarga de `toString`**: se agregó `toString(String moneda)` y se conservó `toString()` sobrescrito (caso de prueba 13).

### Evaluación 2

La versión entregada en la Evaluación 1 quedó marcada con la etiqueta de Git `eva1`.

- [x] **Etapa 1**: interfaz `Transaccion`, clase abstracta `Movimiento` y subclases `Abono` y `Cargo` (casos 14 a 18)
- [x] **Etapa 2**: registro de los 10 últimos movimientos en `CuentaCorriente`; `abonar` y `cargar` registran cada operación (casos 19 a 23)
- [x] **Etapa 3**: resumen por tipo de movimiento con `instanceof` y casting, y opción 6 "Ver últimos movimientos" en el cajero (caso 24)

### Evaluación 3

La versión entregada en la Evaluación 2 quedó marcada con la etiqueta de Git `eva2`.

- [x] **Etapa 1**: librería reutilizable `excepciones` (`ExcepcionNegocio`, `DatoInvalidoException`, `FechaInvalidaException` y `Validador`) (casos 25 a 32)
- [x] **Etapa 2**: excepciones de negocio en cuentas; `abonar` y `cargar` lanzan excepciones en lugar de ajustar el saldo (casos 33 a 37)
- [x] **Etapa 3**: cajero con `try/catch/finally`, lectura segura de números y fechas, y `CuentaNoEncontradaException` (caso 38)
- [x] **Etapa 4**: demostraciones de errores lógicos, sintácticos, captura genérica frente a específica y niveles de excepciones (casos 39 a 42)

**Ajustes por pruebas de usuario**, detectados al probar el cajero manualmente:

- [x] **Titular**: solo letras y espacios (`validarSoloLetras` en la librería).
- [x] **Fechas**: no se aceptan fechas futuras ni anteriores al último movimiento.
- [x] **Saldo**: en los cargos se avisa antes de pedir más datos si el saldo no alcanza (casos 43 a 46).

**Ajustes por retroalimentación del profesor**:

- [x] **Errores de tipos**: separados de los sintácticos en `DemostracionErrores`.
- [x] **Desbordamiento**: el abono usa `Math.addExact` y rechaza un saldo que supere el máximo (casos 47 y 48).

**Ajustes menores por pruebas manuales**:

- [x] **Números grandes**: mensaje específico cuando el número no cabe en un int.
- [x] **Titular**: los espacios repetidos se dejan en uno. Regla de negocio: solo letras (con tildes y ñ) y espacios.
- [x] **Fecha de apertura**: no se aceptan movimientos anteriores a la apertura de la cuenta.
- [x] **Avisos tempranos**: el abono que supera el saldo máximo se rechaza antes de pedir la fecha; el aviso de saldo 0 muestra el saldo actual (casos 49 a 52).

## Autores

- **Olga Mendez**
- **Gerson Osterlund**

Técnico en Programación y Análisis de Sistemas, Instituto Profesional San Sebastián