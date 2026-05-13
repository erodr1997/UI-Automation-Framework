# Documentación de Ejecución - Framework de Automatización Web

1. Objetivo del documento

Este documento describe qué ocurre cuando se ejecuta el comando principal del framework de automatización:

```bash
mvn clean test
```
---
2. Resumen del framework

Este proyecto es un framework de automatización web construido con **Java**, **Selenium WebDriver**, **Cucumber**, **TestNG**, **Maven** y **WebDriverManager**.

El objetivo del framework es automatizar escenarios funcionales de una aplicación web utilizando el enfoque **BDD** mediante archivos `.feature`, separando la lógica técnica en capas reutilizables como:

- Driver management
- Page Object Model
- Steps de Cucumber
- Hooks de ejecución
- Configuración externa
- Runner de pruebas


3. Comando principal de ejecución

El comando utilizado para ejecutar el framework es:

bash

mvn clean test


Este comando se ejecuta desde la raíz del proyecto:

Durante esta fase Maven realiza varias acciones:

1. Lee el archivo `pom.xml`.
2. Compila las clases de `src/main/java`.
3. Copia los recursos de `src/test/resources`.
4. Compila las clases de prueba en `src/test/java`.
5. Ejecuta el `TestRunner`.
6. Lanza Cucumber/TestNG.
7. Abre el navegador mediante Selenium.
8. Ejecuta el escenario definido en el archivo `.feature`.
9. Cierra el navegador desde los Hooks.
10. Genera el resultado final de la ejecución.

---

4. Resultado de la ejecución

El resultado obtenido fue exitoso:

text
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS


Esto significa que:

- Se ejecutó 1 prueba.
- No hubo fallos de aserción.
- No hubo errores técnicos.
- No se omitieron pruebas.
- El build terminó correctamente.



5. Apertura del navegador

```text
opening browser
```

Este mensaje proviene del código del framework, probablemente desde `DriverFactory` o algún Hook.

Indica que Selenium inicializó correctamente el navegador.

---

6. Estructura actual del framework

La estructura actual del proyecto es:

```text
pruebasauto/
│
├── .idea/
├── .mvn/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.ui.selenium/
│   │   │       ├── drivers/
│   │   │       │   └── DriverFactory.java
│   │   │       │
│   │   │       ├── pages/
│   │   │       │   ├── BasePage.java
│   │   │       │   └── HomePage.java
│   │   │       │
│   │   │       ├── utils/
│   │   │       │   └── ConfigReader.java
│   │   │       │
│   │   │       └── Main.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       │   └── com.ui.selenium/
│       │       ├── hooks/
│       │       │   └── Hooks.java
│       │       │
│       │       ├── runner/
│       │       │   └── TestRunner.java
│       │       │
│       │       └── steps/
│       │           └── LiverpoolSteps.java
│       │
│       └── resources/
│           ├── features/
│           │   └── liverpool.feature
│           │
│           └── config.properties
│
├── pom.xml
└── README.md
```


7. Flujo completo de ejecución del framework

El flujo técnico de ejecución es:

text
1. Usuario ejecuta mvn clean test
2. Maven limpia la carpeta target/
3. Maven compila src/main/java
4. Maven copia recursos de src/test/resources
5. Maven compila src/test/java
6. Surefire detecta TestNG
7. Se ejecuta TestRunner
8. TestRunner carga el archivo liverpool.feature
9. Cucumber identifica los escenarios
10. Cucumber enlaza los pasos con LiverpoolSteps
11. Hooks ejecuta el @Before
12. DriverFactory crea el navegador
13. Steps llaman métodos de HomePage
14. HomePage usa métodos comunes de BasePage
15. Selenium interactúa con la aplicación web
16. Hooks ejecuta el @After
17. Si falla, se toma screenshot
18. Se cierra el navegador
19. Maven muestra el resultado final


8. Stack tecnológico

Debe listar las herramientas principales:

```md
- Java 17
- Maven
- Selenium WebDriver
- Cucumber
- TestNG
- WebDriverManager
- Gherkin
```


9. Precondiciones

Debe indicar qué necesita tener instalado la persona que ejecutará el framework:

```md
- Java JDK 17 o superior
- Maven instalado y configurado en variables de entorno
- Google Chrome instalado
- IntelliJ IDEA o IDE compatible
- Acceso a internet para descarga automática de ChromeDriver
```

10. Conclusión

La ejecución realizada confirma que el framework está correctamente configurado a nivel base. Maven compila el código fuente, copia recursos, compila pruebas, ejecuta el runner y finaliza exitosamente.

La estructura actual ya sigue una separación adecuada para un framework profesional:

- `drivers` para creación del navegador.
- `pages` para Page Object Model.
- `utils` para utilidades.
- `hooks` para ciclo de vida de escenarios.
- `runner` para ejecución.
- `steps` para definición de pasos BDD.
- `features` para escenarios Gherkin.
- `config.properties` para configuración externa.

Con esta base, el framework puede crecer agregando más páginas, más escenarios, mejor evidencia, reportes HTML y ejecución controlada por tags.
