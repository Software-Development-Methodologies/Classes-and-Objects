<p align="center">
  <img src="https://www.especial.gr/wp-content/uploads/2019/03/panepisthmio-dut-attikhs.png" alt="University of West Attica" width="150"/>
</p>

<p align="center">
  <strong>UNIVERSITY OF WEST ATTICA</strong><br/>
  SCHOOL OF ENGINEERING<br/>
  DEPARTMENT OF COMPUTER ENGINEERING AND INFORMATICS
</p>

<p align="center">
  <a href="https://www.uniwa.gr" target="_blank">University of West Attica</a> ·
  <a href="https://ice.uniwa.gr" target="_blank">Department of Computer Engineering and Informatics</a>
</p>

<hr/>

<p align="center">
  <strong>Software Development Methodologies</strong>
</p>

<h1 align="center" style="letter-spacing: 1px;">
  Classes and Inheritance
</h1>

<p align="center">
  <strong>Vasileios Evangelos Athanasiou</strong><br/>
  Student ID: 19390005
</p>

<p align="center">
  <a href="https://github.com/Ath21" target="_blank">GitHub</a> ·
  <a href="https://www.linkedin.com/in/vasilis-athanasiou-7036b53a4/" target="_blank">LinkedIn</a>
</p>

<hr/>

<p align="center">
  <strong>Supervision</strong>
</p>

<p align="center">
  Supervisor: Georgios Prezerakos, Professor
</p>
<p align="center">
  <a href="https://ice.uniwa.gr/en/emd_person/george-prezerakos/" target="_blank">UNIWA Profile</a> ·
  <a href="https://www.linkedin.com/in/georgenprezerakos/" target="_blank">LinkedIn</a>
</p>

<p align="center">
  Co-supervisor: Angelos Georgoulas, Assistant Professor<br>
</p>

<p align="center">
  <a href=https://scholar.google.com/citations?user=Djium2IAAAAJ&hl=en" target="_blank">Scholar</a> ·
  <a href="https://www.linkedin.com/in/aggelos-georgoulas/?originalSubdomain=uk" target="_blank">LinkedIn</a>
</p>

</hr>

---

<p align="center">
  Athens, March 2023
</p>

---

<p align="center">
  <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR5rJ614LiMqo-133W40U15AYfQjsA-3VCV4w&s" width="250"/>
</p>

---

# README

## Classes and Inheritance

This project implements **Exercise 1: Classes and Objects**, based on the specifications from the **Department of Computer Engineering and Information Technology at the University of West Attica**.

The goal is to design a **Java class hierarchy** that models different types of vehicles while practicing key **Object-Oriented Programming (OOP)** concepts.

---

## Table of Contents

| Section | Folder/File | Description |
|------:|-------------|-------------|
| 1 | `INSTALL.md` | Installation and execution instructions |
| 2 | `README.md` | Project overview and usage information |
| 3 | `assign/` | Assignment description documents |
| 3.1 | `assign/SDM Exercise 1 (Classes & Inheritance).pdf` | Assignment description (English) |
| 3.2 | `assign/ΜΑΕ Ασκήση 1 (Classes & Inheritance).pdf` | Assignment description (Greek) |
| 4 | `src/` | Java source code implementing classes and inheritance |
| 4.1 | `src/Vehicle.java` | Base `Vehicle` class definition |
| 4.2 | `src/Car.java` | `Car` class inheriting from `Vehicle` |
| 4.3 | `src/Plane.java` | `Plane` class inheriting from `Vehicle` |
| 4.4 | `src/VehicleTest.java` | Test program demonstrating the functionality of the classes |

---

## 1. Project Overview

The exercise demonstrates how to build a structured class hierarchy using:

- Inheritance
- Encapsulation
- Method overriding
- State management through class attributes

The system includes a base **Vehicle** class and two specialized classes:

- **Car**
- **Plane**

---

## 2. Key Learning Objectives

- Implement **inheritance** using a base `Vehicle` class and derived classes (`Car`, `Plane`)
- Manage **class attributes and constructors**
- Apply **method overriding**, especially the `toString()` method
- Handle **state transitions**, such as maintenance tracking based on usage

---

## 3. Class Structure

### 3.1 Vehicle Class (Base Class)

The **Vehicle** class contains attributes common to all vehicles.

#### 3.1.1 Attributes

- `make`
- `model`
- `year`
- `weight`
- `needsMaintenance` *(boolean, default = false)*
- `tripsSinceMaintenance` *(int, default = 0)*

#### 3.1.2 Methods

**repair()**

```java
public void repair() {
    tripsSinceMaintenance = 0;
    needsMaintenance = false;
}
```
Resets the maintenance state of the vehicle.

### 3.2 Car Class (Derived Class)
The Car class extends Vehicle.

#### 3.2.1 Additional Attributes
- `isDriving` (boolean)
- `horsepower` (int)

#### 3.2.2 Methods
- `drive()`
  - Sets `isDriving = true`
- `stop()`
  - Sets `isDriving = false`
  - Increments `tripsSinceMaintenance`

**Maintenance rule**:
```java
If tripsSinceMaintenance > 100
→ needsMaintenance = true
```

### 3.3 Plane Class (Derived Class)
The Plane class also extends Vehicle.

#### 3.3.1 Additional Attributes
- `isFlying` (boolean)
- `wingspan` (float)

#### 3.3.2 Methods
- `fly()`
  - Allowed only when `needsMaintenance == false`
  - Otherwise prints a warning message and prevents takeoff
- `land()`
  - Sets `isFlying = false`
  - Increments tripsSinceMaintenance

**Maintenance rule**:
```java
If tripsSinceMaintenance > 80
→ needsMaintenance = true
```