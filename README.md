# Devsu Technical Test

Proyecto de automatizacion para prueba tecnica Devsu. Contiene una suite E2E para flujo de compra y una suite de API en estilo BDD.

## Objetivo

El repositorio resuelve dos ejercicios solicitados en una sola solucion:

- Automatizacion E2E de un flujo de compra.
- Automatizacion de APIs REST con Karate.

La solucion esta preparada para ejecutarse localmente, generar reportes y permitir configuracion por archivo `properties`, parametros Maven o variables de entorno.

## Stack tecnico

- Java 17
- Maven
- Selenium WebDriver
- Cucumber
- JUnit 4 con JUnit Platform/Vintage
- Karate DSL
- AssertJ
- WebDriverManager
- Page Object Model para la capa E2E

## Ejercicios seleccionados

### E2E: SauceDemo

Se selecciono la opcion de SauceDemo porque permite validar un flujo completo y estable:

- Autenticacion con usuario valido.
- Agregar dos productos al carrito.
- Visualizar el carrito.
- Completar formulario de compra.
- Finalizar compra.
- Validar confirmacion: `Thank you for your order!`

URL utilizada:

```text
https://www.saucedemo.com/
```

Credenciales:

```text
standard_user / secret_sauce
```

### API: PetStore opcion 3

Se selecciono PetStore opcion 3 porque permite demostrar un flujo CRUD completo de usuario con Karate:

- Crear usuario.
- Buscar usuario creado.
- Actualizar nombre de usuario y correo.
- Buscar usuario actualizado.
- Eliminar usuario.

URL base:

```text
https://petstore.swagger.io/v2
```

## Estructura del proyecto

```text
Devsu_technical_test
├── pom.xml
├── README.md
├── readme.txt
├── conclusiones.txt
└── src
    └── test
        ├── java
        │   └── com/technicaltest
        │       ├── config
        │       │   └── ConfigReader.java
        │       ├── drivers
        │       │   └── DriverFactory.java
        │       ├── hooks
        │       │   └── TestHooks.java
        │       ├── pages
        │       │   ├── BasePage.java
        │       │   ├── CartPage.java
        │       │   ├── CheckoutPage.java
        │       │   ├── InventoryPage.java
        │       │   └── LoginPage.java
        │       ├── runners
        │       │   ├── ApiRunner.java
        │       │   └── E2ERunner.java
        │       ├── steps
        │       │   └── PurchaseSteps.java
        │       └── utils
        │           ├── TestDataUtils.java
        │           └── WaitUtils.java
        └── resources
            ├── config
            │   └── test.properties
            ├── features
            │   ├── petstore_user_api.feature
            │   └── saucedemo_purchase.feature
            ├── karate-config.js
            └── logback-test.xml
```

## Precondiciones

Instalar:

- Java 17 o superior.
- Maven 3.8 o superior.
- Google Chrome para la ejecucion por defecto.

Opcional:

- Microsoft Edge, si se desea ejecutar con `-Dbrowser=edge`.
- Safari, si se desea ejecutar con `-Dbrowser=safari`.

Para Safari se debe habilitar WebDriver:

```bash
safaridriver --enable
```

## Configuracion

El archivo principal de configuracion es:

```text
src/test/resources/config/test.properties
```

Valores disponibles:

```properties
base.url=https://www.saucedemo.com/
api.base.url=https://petstore.swagger.io/v2
browser=chrome
headless=false
timeout.seconds=12
standard.user=standard_user
standard.password=secret_sauce
edge.driver.path=
```

## Navegadores soportados

El proyecto soporta:

- `chrome`
- `edge`
- `safari`
- `firefox`

Configuracion por defecto:

```properties
browser=chrome
headless=false
```

Safari no soporta modo headless, por lo que debe ejecutarse con:

```bash
mvn clean test -Dtest=E2ERunner -Dbrowser=safari -Dheadless=false
```

## Variables de sistema y entorno

La configuracion puede sobrescribirse por parametros Maven:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

Tambien puede sobrescribirse por variables de entorno:

```bash
BROWSER=chrome HEADLESS=true mvn clean test
```

Variables soportadas:

| Property | Variable de entorno | Descripcion |
| --- | --- | --- |
| `base.url` | `BASE_URL` | URL base de SauceDemo |
| `api.base.url` | `API_BASE_URL` | URL base de PetStore |
| `browser` | `BROWSER` | Navegador de ejecucion |
| `headless` | `HEADLESS` | Activa o desactiva headless |
| `timeout.seconds` | `TIMEOUT_SECONDS` | Timeout explicito en segundos |
| `standard.user` | `STANDARD_USER` | Usuario SauceDemo |
| `standard.password` | `STANDARD_PASSWORD` | Password SauceDemo |
| `edge.driver.path` | `EDGE_DRIVER_PATH` | Ruta local de `msedgedriver` |

## Ejecucion

Ejecutar suite completa:

```bash
mvn clean test
```

Ejecutar suite completa en Chrome headless:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

Ejecutar solo E2E:

```bash
mvn clean test -Dtest=E2ERunner
```

Ejecutar solo API:

```bash
mvn clean test -Dtest=ApiRunner
```

Ejecutar E2E en Chrome:

```bash
mvn clean test -Dtest=E2ERunner -Dbrowser=chrome -Dheadless=true
```

Ejecutar E2E en Edge:

```bash
mvn clean test -Dtest=E2ERunner -Dbrowser=edge -Dheadless=true
```

Si Edge no puede descargar `msedgedriver` por restricciones de red, descargar el driver manualmente y ejecutar:

```bash
mvn clean test -Dtest=E2ERunner -Dbrowser=edge -Dheadless=true -Dedge.driver.path=/ruta/local/msedgedriver
```

Ejecutar E2E en Safari:

```bash
mvn clean test -Dtest=E2ERunner -Dbrowser=safari -Dheadless=false
```

## Reportes

Al finalizar la ejecucion se generan reportes dentro de `target`.

Reportes Cucumber E2E:

```text
target/cucumber-report.html
target/e2e-report.html
target/e2e-report.json
```

Reportes Karate API:

```text
target/karate-reports/karate-summary.html
target/karate-reports/features.petstore_user_api.html
```

Reportes Surefire:

```text
target/surefire-reports
```

## Validaciones implementadas

E2E:

- Login exitoso.
- Agregado de dos productos al carrito.
- Acceso al carrito.
- Checkout con datos de comprador.
- Finalizacion de compra.
- Confirmacion final.

API:

- Status code de creacion de usuario.
- Consulta del usuario creado.
- Validacion de username y email.
- Actualizacion de username y email.
- Consulta del usuario actualizado.
- Eliminacion del usuario.

## Evidencias de ejecucion local

Comandos ejecutados durante la preparacion:

```bash
mvn clean test -Dheadless=true -Dbrowser=chrome
mvn test -Dtest=ApiRunner
mvn test -Dtest=E2ERunner -Dbrowser=safari -Dheadless=false
```

Resultados:

- Chrome headless: exitoso.
- API Karate: exitoso.
- Safari: exitoso.
- Edge: configurado, pero requiere `msedgedriver` disponible o descarga habilitada desde Microsoft.

## Notas tecnicas

- `ConfigReader` lee primero parametros `-D`, luego variables de entorno y finalmente `test.properties`.
- `DriverFactory` centraliza la creacion del navegador.
- `WaitUtils` centraliza esperas explicitas y acciones reutilizables.
- La capa E2E usa Page Object Model.
- La capa API usa Karate puro en archivo `.feature`.
- En fallos E2E, `TestHooks` adjunta screenshot al escenario Cucumber.

## Autor

Proyecto preparado para prueba tecnica Devsu.
