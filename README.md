# AppCuentaCorriente

Software de un cajero automático que gestiona cuentas corrientes: permite crear cuentas, consultar sus datos, abonar dinero y realizar cargos, respetando reglas de validación sobre el saldo.

> Proyecto académico desarrollado para la **Evaluación Sumativa 1** del ramo **Programación Orientada a Objetos (IF103)**, Instituto Profesional San Sebastián.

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
        └── CuentaCorriente.java    → Clase que modela una cuenta corriente
```

El código se separa en dos packages según su responsabilidad:

- **`cuentas`**: contiene la lógica del negocio, es decir, qué es una cuenta y qué puede hacer.
- **`app`**: contiene `Main`, que ejecuta los casos de prueba, y `Cajero`, que gestiona la interacción por consola. Ambas clases utilizan `CuentaCorriente` desde el package `cuentas`.

## Clase `CuentaCorriente`

| Elemento | Descripción |
|---|---|
| `titular` (String) | Nombre del dueño de la cuenta. **Obligatorio**. |
| `saldo` (Integer) | Dinero disponible. **Opcional**: si no se indica o es negativo, parte en 0. |
| Constructores | Dos constructores sobrecargados: solo con titular, o con titular y saldo inicial. |
| Setters | Permiten actualizar el titular y el saldo aplicando las validaciones correspondientes. |
| Validaciones reutilizables | `esTitularValido` es público y estático; el cajero lo usa para validar el titular apenas se ingresa. Los métodos privados validan el titular obligatorio y reemplazan saldos nulos o negativos por 0. |
| `toString` | `toString()` sobrescrito devuelve una representación textual de la cuenta; `toString(String moneda)` sobrecargado muestra el titular, saldo y moneda. |
| `abonar` | Suma una cantidad positiva al saldo. |
| `cargar` | Descuenta una cantidad positiva; si supera el saldo, lo deja en 0. |
| `cargar` con comisión | Sobrecarga que descuenta una cantidad positiva más una comisión positiva. |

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

- [x] **Etapa 1**: estructura del proyecto, atributos y constructores con validación
- [x] **Etapa 2**: métodos setters, validaciones reutilizables y `toString`
- [x] **Etapa 3**: métodos abonar y cargar, y sobrecarga con comisión
- [x] **Etapa 4**: menú interactivo del cajero con Scanner y ArrayList, y Main organizado en métodos

**Ajustes finales**, detectados al revisar y probar el programa:

- [x] **Validación inmediata del titular**: el cajero rechaza un titular vacío apenas se ingresa, antes de pedir el saldo (`esTitularValido`).
- [x] **Sobrecarga de `toString`**: se agregó `toString(String moneda)` y se conservó `toString()` sobrescrito (caso de prueba 13).

## Autores

- **Olga Mendez**
- **Gerson Osterlund**

Técnico en Programación y Análisis de Sistemas, Instituto Profesional San Sebastián