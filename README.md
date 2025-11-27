# POO_FinalProject_Julian_Parra
# Sistema de Alquiler de Películas

## 1. Información del Proyecto

**Curso:** Programación Orientada a Objetos (POO)  
**Proyecto:** Proyecto Final – Sistema de Alquiler de Películas  
**Lenguaje:** Java 17 / Java 21 (LTS)  
**Tipo de interfaz:** Consola (menú de texto)  
**Arquitectura:** Por capas (ui, domain, data)

---

## 2. Integrantes del Equipo

- **Estudiante :** JULIAN SANTIAGO PARRA – Código: 55307  
 

---

## 3. Descripción General del Sistema

Este proyecto implementa un **sistema de alquiler de películas** en Java utilizando los principios de **Programación Orientada a Objetos**.

El sistema permite administrar:

- Películas  
- Clientes  
- Alquileres (rentals)  
- Devoluciones  
- Resúmenes e informes de la tienda

La aplicación maneja todos los datos en memoria usando **ArrayList**, y guarda la información mediante **archivos serializados** que permiten guardar todo y cargarlo de una manera correcta.

---

## 4. Arquitectura del Proyecto

El proyecto está organizado por capas siguiendo las instrucciones:

- **src/**
  - **ui/** → Interfaz de usuario (menú de consola)
  - **domain/** → Clases del modelo y lógica del negocio
  - **data/** → Manejo de archivos y serialización


### 4.1 Paquete `ui`

Contiene la parte visual y de interacción:

- **`Menu`**
  - Presenta el menú en consola.
  - Recibe entradas del usuario mediante la clase `Console`.
  - Llama a los métodos de `Store`.
  - Al salir, guarda la tienda con `Serializer.saveStore()`.

- **`Console`**
  - Clase auxiliar obligatoria para interfaz por consola.
  - Métodos:
    - `writeLine(Object message)`
    - `readLine(String prompt)`

### 4.2 Paquete `domain`

Contiene las clases del **modelo** (entidades) y **lógica del negocio**:

- **`Store`**  
  - Representa la tienda completa.
  - Contiene:
    - Lista de películas  
    - Lista de clientes  
    - Lista de alquileres  
  - Funciones principales:
    - Registrar películas y clientes  
    - Buscar por ID  
    - Listar disponibles  
    - Alquilar una o varias películas  
    - Devolver una o todas las películas  
    - Calcular pagos  
    - Mostrar resúmenes  

- **`Movie`**  
  - Representa una película.
  - Atributos típicos:
    - id, título, género, tarifa diaria, clasificación, duración, fecha, disponibilidad
  - Incluye método `toString()` para impresión.

- **`Customer`**  
  - Representa un cliente.
  - Atributos:
    - id, nombre, teléfono, correo  

- **`Rental`**  
  - Representa un alquiler activo o histórico.
  - Atributos:
    - cliente, lista de películas, días alquilados, estado activo/inactivo
  - Permite:
    - Agregar películas  
    - Devolver una película  
    - Devolver todas  
    - Calcular totales  

### 4.3 Paquete `data`

- **`Serializer`**
  - Se encarga de **guardar** y **cargar** la tienda completa.
  - Usa el archivo serializado `store.dat`.
  - Métodos principales:
    - `saveStore(Store store)`
    - `loadStore()`
  - Si no existe archivo, crea una tienda nueva vacía.

---

## 5. Funcionalidades del Sistema

### Gestión de Películas
- Registrar película (con validación de datos)
- Buscar por ID
- Eliminar película
- Mostrar películas disponibles
- Listar todas las películas

### Gestión de Clientes
- Registrar cliente (con validación)
- Buscar por ID
- Listar clientes

### Gestión de Alquileres
- Alquilar una película
- Alquilar varias películas
- Validar disponibilidad
- Asociar películas al cliente
- Gestionar alquiler activo

###  Gestión de Devoluciones
- Devolver una película
- Devolver todas las películas de un cliente
- Calcular total a pagar

###  Reportes
- Listar todos los alquileres
- Mostrar resumen general:
  - total de películas
  - total de clientes
  - total de alquileres
  - impresión completa de cada entidad

---

## 6. Principios de POO Utilizados

### Abstracción
Modela entidades reales: Película, Cliente, Alquiler, Tienda.

### Encapsulamiento
Atributos privados y acceso controlado mediante getters/setters y métodos específicos.

### Polimorfismo
Uso principal en:
- `toString()` sobreescrito para imprimir objetos.
- Uso de referencias de métodos como `System.out::println`.

### Manejo de Colecciones
- Uso de `ArrayList<T>` para todas las listas de objetos.

###  Persistencia de Objetos
- Guardado y carga mediante serialización con `Serializer`.

---

## 7. Instrucciones para Ejecutar el Programa

### Desde Visual Studio Code
1. Abrir el proyecto en VS Code.
2. Asegurarse de que **src/** esté configurado como carpeta de código.
3. Ejecutar la clase que contiene el `main`, por ejemplo:

```java
public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu(null);
        menu.show();
    }
}
´´´ Esta clase permite llamar el main donde se encuentra la consola.

Todos 



