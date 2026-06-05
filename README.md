# UD5 · Gestión de Empresa con BBDD en Java

Aplicación de consola en Java para gestionar los datos de una empresa conectándose a una base de datos MySQL/MariaDB. Desarrollada siguiendo el patrón de arquitectura **MVC** (Model - View - Controller).

## ¿Qué hace?

Permite consultar la información almacenada en la base de datos a través de un menú interactivo:

- Ver listado de clientes
- Ver listado de productos
- Ver listado de pedidos
- Calcular el precio medio de los productos

## Arquitectura — Patrón MVC

```
src/
├── model/          # Clases que representan las tablas (getters, setters, toString)
├── dao/            # Data Access Objects: conexión y consultas a la BBDD
├── controller/     # Lógica: obtiene datos del DAO y los pasa a la View
├── view/           # Interfaz de consola: solo interactúa con el usuario
└── Main.java       # Punto de entrada: arranca la aplicación
```

**Model** — Clases que mapean las tablas de la base de datos con sus atributos, getters, setters y un `toString` personalizado.

**DAO (Data Access Object)** — Gestiona la comunicación con la base de datos. Incluye manejo de errores con mensajes personalizados.

**Controller** — Coordina el flujo: obtiene los datos a través del DAO y los entrega a la View.

**View** — Interfaz de consola. No tiene acceso directo al DAO ni al Model; solo muestra información y recoge input del usuario.

**Main** — Punto de inicio. Lanza la aplicación llamando al menú a través del Controller.

## Tecnologías

- Java
- MySQL / MariaDB
- JDBC

## Aprendizajes clave

- Implementación del patrón MVC en una aplicación Java de consola
- Conexión a base de datos con JDBC
- Separación de responsabilidades entre capas
- Gestión de errores con mensajes personalizados en la capa DAO
