# 📋 Gestión de Tareas - API REST (Spring Boot)

## 🚀 Descripción
API REST desarrollada con Spring Boot para la gestión de tareas tipo To-Do List.  
Permite crear, listar, actualizar y eliminar tareas aplicando buenas prácticas, validaciones y reglas de negocio.

---

## 🛠️ Tecnologías utilizadas
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Bean Validation (@Valid)
- Maven

---

## 🌐 URL base
http://localhost:8081

---

## 🧩 Entidad Tarea

- id (Long)
- titulo (String)
- descripcion (String)
- estado (PENDIENTE, EN_PROCESO, COMPLETADA)
- fechaCreacion (LocalDate)

---

## 📦 Endpoints del API

### 🔹 CRUD completo

- GET /tareas → Listar todas las tareas
- GET /tareas/{id} → Obtener tarea por ID
- POST /tareas → Crear una nueva tarea
- PUT /tareas/{id} → Actualizar una tarea existente
- DELETE /tareas/{id} → Eliminar una tarea

---

## ▶️ Cómo ejecutar el proyecto

1. Clonar el repositorio
2. Abrir el proyecto en IntelliJ IDEA o VS Code
3. Ejecutar el siguiente comando:

```bash
./mvnw spring-boot:run
