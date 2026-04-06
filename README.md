# 🚀 Reto Técnico: Automatización Web & API con Serenity BDD

Este proyecto contiene una suite de pruebas automatizadas que cubren escenarios de interfaz de usuario (Web) y servicios REST (API), utilizando un enfoque de **Desarrollo Orientado al Comportamiento (BDD)**.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 17
* **Framework de Automatización:** Serenity BDD
* **Gestor de Pruebas:** JUnit 5 / Cucumber
* **Patrón de Diseño:** Screenplay Pattern
* **Herramienta de Construcción:** Gradle
* **Reportes:** Serenity Reports (Vivid Reports)

---

## 📋 Escenarios de Prueba

La suite está organizada en dos grandes bloques:

1.  **Automatización Web (Selenium):** * Validación de flujos en la plataforma de compras (Login, agregar productos, checkout).
2.  **Automatización API (RestAssured):** * Consumo de servicios en `reqres.in` (GET, POST, PUT, DELETE) con validación de esquemas y códigos de estado.

---

## ⚙️ Configuración del Entorno

Antes de ejecutar las pruebas, asegúrate de tener instalado:

1.  **Java JDK 17** o superior.
2.  **Gradle** (opcional, se incluye el `gradlew` wrapper).
3.  **Google Chrome** (actualizado).

### Instalación de dependencias
Clona el repositorio y ejecuta el siguiente comando para descargar las librerías necesarias:
```bash
./gradlew build -x test

##  Ejecución de Pruebas

Para ejecutar la suite completa y generar el reporte agregado de Serenity, utiliza el siguiente comando en la terminal:

```bash
./gradlew clean test aggregate


### Revisión de Reportes

Una vez finalizada la ejecución, Serenity genera un reporte detallado e interactivo que permite auditar cada paso del proceso de automatización.

1.  **Dirígete a la carpeta:** `target/site/serenity/`
2.  **Busca el archivo:** `index.html`
3.  **Acceso:** Ábrelo en tu navegador preferido (Chrome, Edge o Firefox).

El reporte ofrece una visión clara de los éxitos, fallos y tiempos de ejecución, incluyendo evidencias visuales para las pruebas Web y logs detallados para las pruebas de API.

