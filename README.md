# DOSW Lab 2 – Reto 3

# El Reino de los Vehículos

**Implementación del Patrón Abstract Factory en Java**

---

# 👨‍💻 Autores

**Cristian Gonzalez**
**Rafael Moreno**

# Introducción

En el desarrollo de software, cuando se requiere crear familias de objetos relacionados sin especificar sus clases concretas, es recomendable utilizar el patrón de diseño Abstract Factory.

En este laboratorio se desarrolló un sistema para la concesionaria **El Reino de los Vehículos**, la cual vende vehículos terrestres, acuáticos y aéreos en diferentes categorías como Económico, Lujo y Usado.

El sistema permite al usuario seleccionar múltiples vehículos, generarlos dinámicamente y calcular el total de la compra utilizando Streams.

---

# Categoría del Patrón de Diseño

**Creacional**

Los patrones creacionales permiten crear objetos sin especificar sus clases concretas.

---

# Patrón Utilizado

**Abstract Factory**

---

# Justificación

Se utilizó Abstract Factory porque el sistema requiere crear familias de objetos relacionados:

Familias:

* Vehículos terrestres
* Vehículos acuáticos
* Vehículos aéreos

Este patrón permite crear objetos sin depender de clases concretas.

Esto hace el sistema:

* Escalable
* Flexible
* Mantenible

---

# Cómo se Aplicó el Patrón

Se implementaron:

## Producto Abstracto

Vehiculo.java

Define las características comunes.

---

## Productos Concretos

* Auto.java
* Moto.java
* Avioneta.java
* Helicoptero.java
* Lancha.java

---

## Abstract Factory

VehiculoFactory.java

Define el método:

```java
crearVehiculo()
```

---

## Concrete Factory

* FactoryTierra.java
* FactoryAereo.java
* FactoryAcuatico.java

Estas crean los vehículos.

---

# Principios SOLID Aplicados

---

## S — Single Responsibility

Cada clase tiene una única responsabilidad.

Ejemplo:

Auto → define Auto

FactoryTierra → crea vehículos terrestres

---

## O — Open Closed

El sistema está abierto a extensión.

Se pueden agregar nuevos vehículos sin modificar código existente.

---

## L — Liskov Substitution

Auto, Moto, etc pueden usarse como Vehiculo.

---

## I — Interface Segregation

VehiculoFactory define solo lo necesario.

---

## D — Dependency Inversion

Main depende de VehiculoFactory, no de clases concretas.

---

# Estructura del Proyecto

```
│
|
├── src
    ├──Reto3
        ├──.java

├── gitignore
|
├── Reto3.png
|
└── README.md
```