# AppCuentaCorriente

Software de un cajero automático que gestiona cuentas corrientes: permite crear cuentas, consultar sus datos, abonar dinero y realizar cargos respetando reglas de validación sobre el saldo, y registra los 10 últimos movimientos de cada cuenta.

> Proyecto académico desarrollado para las **Evaluaciones Sumativas 1 y 2** del ramo **Programación Orientada a Objetos (IF103)**, Instituto Profesional San Sebastián.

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
    │   └── Cajero.java             → Gestiona el menú interactivo y las cuentas
    └── cuentas
        ├── CuentaCorriente.java    → Clase que modela una cuenta corriente y su registro de movimientos
        ├── Transaccion.java        → Interfaz: contrato que toda transacción debe cumplir
        ├── Movimiento.java         → Clase abstracta: datos comunes de un movimiento (tipo, fecha, monto)
        ├── Abono.java              → Subclase de Movimiento: suma el monto al saldo
        └── Cargo.java              → Subclase de Movimiento: descuenta el monto más una comisión
```

El código se separa en dos packages según su responsabilidad:

- **`cuentas`**: contiene la lógica del negocio, es decir, qué es una cuenta y qué puede hacer. Incluye la jerarquía de movimientos (interfaz, clase abstracta y subclases).
- **`app`**: contiene `Main`, que ejecuta los casos de prueba, y `Cajero`, que gestiona la interacción por consola. Ambas clases utilizan `CuentaCorriente` desde el package `cuentas`.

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
| `Cargo` | Subclase | Agrega el atributo `comision`; usa `this(...)` y `super(...)`; su `aplicarA` resta monto y comisión sin dejar el saldo negativo. |

## Clase `CuentaCorriente`

| Elemento | Descripción |
|---|---|
| `titular` (String) | Nombre del dueño de la cuenta. **Obligatorio**. |
| `saldo` (Integer) | Dinero disponible. **Opcional**: si no se indica o es negativo, parte en 0. |
| Constructores | Dos constructores sobrecargados: solo con titular, o con titular y saldo inicial. |
| Setters | Permiten actualizar el titular y el saldo aplicando las validaciones correspondientes. |
| Validaciones reutilizables | `esTitularValido` es público y estático; el cajero lo usa para validar el titular apenas se ingresa. Los métodos privados validan el titular obligatorio y reemplazan saldos nulos o negativos por 0. |
| `toString` | `toString()` sobrescrito devuelve una representación textual de la cuenta; `toString(String moneda)` sobrecargado muestra el titular, saldo y moneda. |
| `abonar` | Suma una cantidad positiva al saldo y registra un `Abono`. |
| `cargar` | Descuenta una cantidad positiva; si supera el saldo, lo deja en 0. Registra un `Cargo`. |
| `cargar` con comisión | Sobrecarga que descuenta una cantidad positiva más una comisión positiva. Registra un único `Cargo` con su comisión. |
| Registro de movimientos | Array privado `Movimiento[]` de largo fijo (`MAX_MOVIMIENTOS = 10`). Al llenarse, descarta el más antiguo y conserva los 10 últimos. Solo cambia a través de `abonar` y `cargar`. |
| `getMovimientos` | Devuelve una copia del registro, para que no pueda modificarse desde fuera. |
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

## Autores

- **Olga Mendez**
- **Gerson Osterlund**

Técnico en Programación y Análisis de Sistemas, Instituto Profesional San Sebastián