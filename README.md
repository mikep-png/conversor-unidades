# Conversor de Temperatura

Aplicación web para convertir valores entre cinco unidades de temperatura (Celsius, Fahrenheit, Kelvin, Rankine y Réaumur), desarrollada con **Java 17, Spring Boot 3 y Vaadin 24**, aplicando los cuatro pilares de la Programación Orientada a Objetos.

## 1. Integrantes y distribución del trabajo

El desarrollo se organizó en tres etapas consecutivas. Cada integrante recibió el proyecto actualizado del anterior, desarrolló sus archivos asignados y realizó su propio commit en GitHub.

| Integrante | Responsabilidad | Archivos principales |
|---|---|---|
| Miguel Posada | Modelo, jerarquía de clases y fórmulas de conversión | Unidad.java, Convertible.java, UnidadTemperatura.java, Celsius.java, Fahrenheit.java, Kelvin.java, Rankine.java, Reaumur.java |
| Luis Enrique Vergara | Servicio, lógica de negocio e historial | RegistroConversion.java, ConversorService.java |
| Maria Isabel Correa | Interfaz gráfica, validaciones visuales e integración | ConversorView.java, Application.java |

### Etapas de desarrollo

1. **Primera etapa – Miguel Posada:** implementación del modelo de temperatura, interfaces, clase abstracta, unidades concretas y reglas de conversión.
2. **Segunda etapa – Luis Enrique Vergara:** implementación del servicio, administración del historial y generación de equivalencias.
3. **Tercera etapa – Maria Isabel Correa:** desarrollo de la interfaz Vaadin e integración de todos los componentes.

Cada integrante realizó un commit independiente para registrar su participación en el desarrollo del proyecto.

## 2. Descripción del proyecto

El usuario ingresa un valor, selecciona una unidad de origen y una de destino. La aplicación permite:

- Convertir temperaturas entre las cinco unidades disponibles.
- Mostrar el resultado de la conversión.
- Consultar una tabla de equivalencias en todas las unidades.
- Guardar un historial de conversiones durante la sesión.
- Intercambiar las unidades de origen y destino.
- Limpiar el historial.
- Validar los datos ingresados y mostrar mensajes de error.

## 3. Tecnologías utilizadas

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje de programación |
| Spring Boot | 3.3.5 | Inyección de dependencias y ejecución |
| Vaadin | 24.5.5 | Desarrollo de la interfaz web |
| Maven | 3.8+ | Gestión de dependencias y compilación |

Dependencias principales:

- vaadin-spring-boot-starter
- spring-boot-devtools
- spring-boot-starter-test

## 4. Estructura del proyecto

```text
conversor-temperatura/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/example/conversor/
        │   ├── Application.java
        │   ├── model/
        │   │   ├── Unidad.java
        │   │   ├── Convertible.java
        │   │   ├── UnidadTemperatura.java
        │   │   ├── Celsius.java
        │   │   ├── Fahrenheit.java
        │   │   ├── Kelvin.java
        │   │   ├── Rankine.java
        │   │   ├── Reaumur.java
        │   │   └── RegistroConversion.java
        │   ├── service/
        │   │   └── ConversorService.java
        │   └── view/
        │       └── ConversorView.java
        └── resources/
            └── application.properties
```

## 5. Arquitectura por capas

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Modelo | model | Representación de unidades, fórmulas y reglas de conversión |
| Servicio | service | Administración de conversiones, equivalencias e historial |
| Vista | view | Interfaz gráfica, interacción y presentación de resultados |

La aplicación utiliza una arquitectura organizada por responsabilidades. La vista se comunica con el servicio y este utiliza las clases del modelo.

## 6. Algoritmo de conversión

Se utiliza Celsius como unidad base para evitar implementar una fórmula diferente para cada combinación de unidades.

El proceso funciona de la siguiente manera:

```text
Unidad de origen
       |
       v
     aBase()
       |
       v
    Celsius
       |
       v
   desdeBase()
       |
       v
Unidad de destino
```

Cada unidad implementa dos operaciones:

- `aBase()`: convierte su valor a Celsius.
- `desdeBase()`: convierte un valor Celsius a su unidad correspondiente.

| Unidad | Conversión a Celsius | Conversión desde Celsius |
|---|---|---|
| Celsius | c | c |
| Fahrenheit | (f - 32) × 5/9 | c × 9/5 + 32 |
| Kelvin | k - 273.15 | c + 273.15 |
| Rankine | (r - 491.67) × 5/9 | c × 9/5 + 491.67 |
| Réaumur | re × 5/4 | c × 4/5 |

Este diseño permite agregar nuevas unidades sin modificar las fórmulas de las unidades existentes.

## 7. Aplicación de los cuatro pilares de POO

### 7.1 Abstracción

Se utilizan las interfaces `Unidad` y `Convertible`, junto con la clase abstracta `UnidadTemperatura`, para definir las características y operaciones que deben tener las unidades.

### 7.2 Herencia

Las clases `Celsius`, `Fahrenheit`, `Kelvin`, `Rankine` y `Reaumur` heredan de `UnidadTemperatura`.

### 7.3 Polimorfismo

Las conversiones trabajan con el tipo general `UnidadTemperatura`, permitiendo utilizar diferentes unidades sin depender directamente de sus clases concretas.

### 7.4 Encapsulamiento

Los atributos se mantienen privados, se utilizan getters para consultar información y los registros de conversión son inmutables.

## 8. Servicio y lógica de negocio

La clase `ConversorService` centraliza las operaciones de la aplicación.

Sus principales métodos son:

| Método | Función |
|---|---|
| `convertir()` | Realiza una conversión y la registra |
| `convertirATodas()` | Calcula las equivalencias de todas las unidades |
| `getUnidades()` | Consulta las unidades disponibles |
| `getHistorial()` | Consulta el historial de conversiones |
| `limpiarHistorial()` | Elimina los registros de la sesión |

El historial se administra por sesión utilizando `@VaadinSessionScope`.

## 9. Interfaz gráfica con Vaadin

La interfaz se desarrolla completamente en Java mediante Vaadin.

| Componente | Función |
|---|---|
| `NumberField` | Ingreso de temperatura |
| `ComboBox` | Selección de unidades |
| `Button` | Acciones de conversión e intercambio |
| `Grid` | Tablas de equivalencias e historial |
| `Notification` | Mensajes de error |
| `VerticalLayout` | Organización vertical |
| `HorizontalLayout` | Organización horizontal |
| `H1` y `H2` | Títulos y resultados |

La vista recibe `ConversorService` mediante inyección de dependencias de Spring.

## 10. Validaciones y manejo de errores

La aplicación contempla las siguientes validaciones:

- El valor ingresado debe ser numérico.
- Las unidades de origen y destino son obligatorias.
- No se permiten unidades inexistentes.
- No se aceptan temperaturas inferiores al cero absoluto.
- Los errores se muestran mediante notificaciones.

El cero absoluto corresponde a -273.15 °C o 0 K.

La validación se realiza en el modelo, evitando duplicar reglas de negocio en la interfaz.

## 11. Control de versiones y commits

El proyecto se desarrolló mediante Git y GitHub, utilizando la rama principal `main`.

La secuencia de trabajo fue:

| Orden | Integrante | Commit |
|---|---|---|
| 1 | Miguel Posada | feat(model): implementar unidades y conversion de temperatura |
| 2 | Luis Enrique Vergara | feat(service): implementar servicio e historial de conversiones |
| 3 | Maria Isabel Correa | feat(view): implementar interfaz Vaadin del conversor |

Cada integrante recibe los cambios anteriores mediante `git pull origin main` y publica sus propios cambios mediante `git push origin main`.

## 12. Ejecución del proyecto

### Requisitos

- JDK 17.
- Maven 3.8 o superior.
- Conexión a Internet para descargar dependencias y recursos iniciales de Vaadin.

### Comandos

Compilar e instalar dependencias:

```bash
mvn clean install
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

Abrir en el navegador:

http://localhost:8080

La primera ejecución puede tardar más debido a la preparación de los recursos del frontend de Vaadin.

## 13. Posibles mejoras

- Implementar pruebas unitarias para las cinco unidades.
- Agregar conversión automática al modificar el valor.
- Incorporar nuevas unidades de temperatura.
- Ampliar el sistema para convertir otras magnitudes físicas.
- Implementar persistencia del historial en una base de datos.

---

**Proyecto académico – Programación Orientada a Objetos**

Desarrollado por Miguel Posada, Luis Enrique Vergara y Maria Isabel Correa.

**Tecnologías:** Java 17, Spring Boot 3, Vaadin 24 y Maven.

## 14 🎥 Video de presentación

En el siguiente enlace se encuentra el video de presentación y demostración del proyecto Conversor de Temperatura:

[Ver video de presentación en YouTube](https://youtu.be/Lt7sml9q2CI)
