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

# INSTALL

## Classes and Inheritance

This guide explains how to set up, build, and run the project on your local machine.

---

## 1. Prerequisites

Before running the project, ensure the following tools are installed:

- **Java Development Kit (JDK)**  
  Version **8 or higher** is recommended.

- **Text Editor or IDE**
  - Text editors: Notepad++, VS Code, Sublime Text  
  - IDEs: IntelliJ IDEA, Eclipse, NetBeans

- **Terminal / Command Prompt**
  Used to compile and run Java programs.

---

## 2. Setup & Installation

### 2.1 Project Structure

Organize the project files inside a single directory.  
The project should contain at least the following Java files:

```bash
Vehicle.java
Car.java
Plane.java
Main.java
```

**Description**

| File | Purpose |
|-----|-----|
| `Vehicle.java` | Base class containing shared vehicle attributes |
| `Car.java` | Derived class representing cars |
| `Plane.java` | Derived class representing planes |
| `Main.java` | Entry point of the program containing `main()` |

---

## 3. Implementation Checklist

Verify that the classes follow the required specifications.

### 3.1 Vehicle Class
Must include the following attributes:

- `make`
- `model`
- `year`
- `weight`
- `needsMaintenance` *(default: false)*
- `tripsSinceMaintenance` *(default: 0)*

### 3.2 Car Class

Additional attributes:

- `isDriving`
- `horsepower`

Required behavior:

- `drive()` → starts driving  
- `stop()` → stops driving and **increments `tripsSinceMaintenance`**

### 3.3 Plane Class

Additional attributes:

- `isFlying`
- `wingspan`

Required behavior:

- `fly()` → **must be rejected** if `needsMaintenance` is `true`
- `land()` → stops flying and increments `tripsSinceMaintenance`

**Maintenance Logic**

- **Cars:** require maintenance after **100 trips**
- **Planes:** require maintenance after **80 trips**

---

## 4. Compilation

Open a terminal inside the project directory and run:

```bash
javac *.java
```
This compiles all Java source files.

---

## 5. Execution
Run the program using:
```java
java Main
```