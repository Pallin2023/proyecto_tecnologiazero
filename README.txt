# Tecnología Zero — Sistema de Gestión Académica

Aplicación web para gestionar alumnos, cursos, matrículas y pagos.
Desarrollada con Java, Spring Boot y MySQL.

## Funcionalidades

- Creación del primer administrador.
- Inicio y cierre de sesión.
- Registro, búsqueda, edición y desactivación de alumnos.
- Registro y edición de cursos.
- Registro de matrículas con validación de cupos y duplicados.
- Conservación del precio pactado al registrar una matrícula.
- Registro de pagos y validación del saldo pendiente.
- Resumen de cantidades de alumnos, cursos, matrículas y pagos.
- Exportación de alumnos a Excel.

## Tecnologías

- Java 17.
- Spring Boot 3.5.6.
- Spring Data JPA y Hibernate.
- MySQL.
- Maven.
- HTML, CSS y JavaScript.

## Librerías de apoyo

- Google Guava:
  Preconditions para validar los datos de los alumnos.

- Apache Commons Lang:
  StringUtils para limpiar espacios y comprobar textos.

- Apache POI:
  Generación del reporte de alumnos en formato Excel (.xlsx).

- SLF4J y Logback:
  Registro de operaciones en la consola, como el alta de alumnos.

- Spring Security Crypto:
  Protección de contraseñas mediante BCrypt.

## Requisitos

- JDK 17.
- MySQL Server en funcionamiento.
- IntelliJ IDEA o un IDE compatible con Maven.
- Conexión a internet para descargar las dependencias iniciales.

## Configuración y ejecución

1. Abrir en IntelliJ IDEA la carpeta que contiene pom.xml.
2. Sincronizar el proyecto Maven.
3. Configurar la conexión a MySQL en:
   src/main/resources/application.properties

   Propiedades necesarias:
   spring.datasource.url
   spring.datasource.username
   spring.datasource.password

4. Verificar que MySQL esté iniciado.
5. Ejecutar:
   com.tecnologiazero.TecnologiaZeroApplication

6. Abrir en el navegador:
   http://localhost:8081

7. Si no existen usuarios, crear el primer administrador.
   Si ya existe una cuenta, iniciar sesión.

La configuración actual permite crear la base tecnologia_zero
si el usuario de MySQL tiene permisos, y actualizar las tablas
mediante Hibernate.

## Organización del código

Código principal: src/main/java/com/tecnologiazero/

- model: entidades persistentes.
- repository: acceso a la base de datos mediante Spring Data JPA.
- service: lógica de negocio y generación del Excel.
- controller: endpoints de la API REST.
- dto: datos recibidos en las solicitudes.
- config: configuración de contraseñas y filtro de acceso.

Interfaz web: src/main/resources/static/
Configuración: src/main/resources/application.properties

La aplicación separa presentación, controladores, lógica de
negocio y acceso a datos.

## Exportación a Excel

Con la sesión iniciada, acceder a:

http://localhost:8081/api/reportes/alumnos/excel

El sistema descarga alumnos.xlsx con los alumnos registrados.

## Precio pactado y pagos

Cada matrícula nueva guarda el costo del curso en costoPactado.
Los cambios posteriores al precio del curso no modifican
ese importe.

El saldo se calcula restando los pagos registrados al costo
pactado. Se rechazan montos negativos, cero y pagos superiores
al saldo.

Las matrículas que no tengan costo pactado requieren completar
el importe original antes de registrar nuevos pagos.

## Seguridad y limitaciones

- Las contraseñas se almacenan mediante hash BCrypt.
- El acceso a los módulos de la API requiere una sesión.
- La sesión tiene un tiempo máximo de inactividad de 30 minutos.
- El registro del administrador inicial se permite cuando
  todavía no existen usuarios.
- No publicar credenciales de MySQL en el repositorio.
- El sistema requiere validación adicional de concurrencia
  para operaciones simultáneas de cupos y pagos.

## Versión anterior

La carpeta src/tecnologiazero contiene la versión previa
de consola. No forma parte del código fuente compilado
por la configuración Maven actual de la aplicación web.