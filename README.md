# Backend IGMAS · API de cotización y control de obra

Backend REST del sistema **IGMAS Ingeniería**, desarrollado con Spring Boot para administrar obras, cotizaciones, presupuestos, ejecución y gastos reales.

Este proyecto funciona como capa intermedia entre el frontend web y la base de datos MySQL:

```
Frontend HTML/CSS/JavaScript → API Spring Boot → MySQL
```

## Repositorios relacionados

- **Frontend:** [Front_IGMAS](https://github.com/Johanbadillo/Front_IGMAS)

- **Base de datos:** [BaseDeDatos_IGMAS](https://github.com/Johanbadillo/BaseDeDatos_IGMAS.git)

## Funcionalidades

La API permite:

- Crear, consultar, actualizar y eliminar obras.

- Crear y administrar cotizaciones.

- Registrar los detalles presupuestados de una cotización.

- Consultar el resumen financiero de una cotización.

- Administrar el catálogo de precios, rubros y unidades.

- Configurar tipos de proyecto y porcentajes de utilidad.

- Configurar parámetros como administración, imprevistos e IVA.

- Registrar consumos de combustible por diámetro de perforación.

- Registrar la ejecución real de una obra.

- Registrar gastos reales por rubro.

- Consultar el historial de precios.

- Consultar los registros de auditoría.

- Calcular presupuesto, costos directos, AIU, IVA, sobrecostos, utilidad real y rendimiento.

## Tecnologías

- Java 17.

- Spring Boot 4.2.0.

- Spring Web MVC.

- Spring Data JPA.

- Hibernate.

- Spring Boot Validation.

- MySQL Connector/J.

- Lombok.

- SpringDoc OpenAPI y Swagger UI.

- Maven Wrapper.

## Requisitos

- Java 17 o superior.

- MySQL 8.0 o una versión compatible.

- Git, si se va a clonar el repositorio.

- Base de datos creada con el script del repositorio [BaseDeDatos_IGMAS](https://github.com/Johanbadillo/BaseDeDatos_IGMAS.git).

## Configuración de la base de datos

La configuración actual se encuentra en:

```
src/main/resources/application.properties
```

Configuración esperada por el proyecto:

```
spring.application.name=cotizador_obra_igmas
spring.datasource.url=jdbc:mysql://localhost:3306/cotizador_obra
spring.datasource.username=root
spring.datasource.password=CAMBIAR_CONTRASENA
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
server.address=0.0.0.0
server.port=8080
```

Antes de iniciar la aplicación:

1. Inicia MySQL.

1. Crea la base de datos o ejecuta el script del repositorio de base de datos.

1. Confirma que el nombre de la base sea `cotizador_obra` o actualiza `spring.datasource.url`.

1. Cambia el usuario y la contraseña por las credenciales de tu instalación.

1. Mantén `spring.jpa.hibernate.ddl-auto=none`, porque la estructura, vistas y triggers son administrados por el script SQL.

No publiques contraseñas reales en el repositorio. Para un entorno de producción se recomienda utilizar variables de entorno o un archivo de configuración externo.

## Instalación y ejecución

### Clonar el proyecto

```bash
git clone https://github.com/Johanbadillo/Backend_IGMAS.git
cd Backend_IGMAS
```

En caso de que el proyecto se encuentre dentro de una subcarpeta, entra a la carpeta que contiene `pom.xml`.



La API queda disponible por defecto en:

```
http://localhost:8080
```

Como el servidor está configurado con `server.address=0.0.0.0`, también puede recibir conexiones desde otros dispositivos autorizados por la red.

## Documentación Swagger

El proyecto incluye SpringDoc OpenAPI. Con el backend iniciado, se puede consultar:

- Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

- Especificación OpenAPI: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

Swagger permite revisar y probar los endpoints disponibles sin construir manualmente cada petición.

## API REST

Todas las rutas utilizan el prefijo `/api`.

### Obras

| Método | Ruta | Descripción |
| --- | --- | --- |
| `POST` | `/api/obra` | Crea una obra. |
| `GET` | `/api/obra` | Lista todas las obras. |
| `GET` | `/api/obra/{id}` | Consulta una obra por ID. |
| `PUT` | `/api/obra/{id}` | Actualiza una obra. |
| `DELETE` | `/api/obra/{id}` | Elimina una obra. |

### Cotizaciones

| Método | Ruta | Descripción |
| --- | --- | --- |
| `POST` | `/api/cotizacion` | Crea una cotización. |
| `GET` | `/api/cotizacion` | Lista las cotizaciones. |
| `GET` | `/api/cotizacion/{id}` | Consulta una cotización por ID. |
| `GET` | `/api/cotizacion/{id}/resumen` | Obtiene el resumen financiero y operativo. |
| `PUT` | `/api/cotizacion/{id}` | Actualiza una cotización. |
| `DELETE` | `/api/cotizacion/{id}` | Elimina una cotización. |

### Detalles de cotización

| Método | Ruta | Descripción |
| --- | --- | --- |
| `POST` | `/api/detalle-cotizacion` | Agrega un detalle a una cotización. |
| `GET` | `/api/detalle-cotizacion` | Lista los detalles. |
| `GET` | `/api/detalle-cotizacion/{id}` | Consulta un detalle por ID. |
| `PUT` | `/api/detalle-cotizacion/{id}` | Actualiza un detalle. |
| `DELETE` | `/api/detalle-cotizacion/{id}` | Elimina un detalle. |

### Gastos reales y ejecución

| Método | Ruta | Descripción |
| --- | --- | --- |
| `POST` | `/api/gasto-real` | Registra un gasto real. |
| `GET` | `/api/gasto-real` | Lista los gastos reales. |
| `GET` | `/api/gasto-real/{id}` | Consulta un gasto por ID. |
| `PUT` | `/api/gasto-real/{id}` | Actualiza un gasto real. |
| `DELETE` | `/api/gasto-real/{id}` | Elimina un gasto real. |
| `POST` | `/api/ejecucion-obra` | Registra metros y días reales. |
| `GET` | `/api/ejecucion-obra` | Lista ejecuciones. |
| `GET` | `/api/ejecucion-obra/{id}` | Consulta una ejecución por ID. |
| `PUT` | `/api/ejecucion-obra/{id}` | Actualiza una ejecución. |
| `DELETE` | `/api/ejecucion-obra/{id}` | Elimina una ejecución. |

### Catálogos y parámetros

Los siguientes recursos tienen operaciones `POST`, `GET`, `GET /{id}`, `PUT /{id}` y `DELETE /{id}`:

| Recurso | Ruta |
| --- | --- |
| Catálogo de precios | `/api/catalogo-precio` |
| Consumo de combustible | `/api/consumo-combustible` |
| Parámetros | `/api/parametro` |
| Rubros | `/api/rubro` |
| Tipos de proyecto | `/api/tipo-proyecto` |
| Unidades | `/api/unidad` |

### Auditoría e historial de precios

Estos recursos son de consulta y tienen `GET` y `GET /{id}`:

| Recurso | Ruta |
| --- | --- |
| Auditoría | `/api/auditoria` |
| Historial de precios | `/api/historial-precio` |

## Ejemplo de petición

Ejemplo genérico para crear una obra. Los identificadores relacionados deben existir previamente en la base de datos:

```bash
curl -X POST http://localhost:8080/api/obra \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Perforación de anclajes - Talud",
    "idTipoProyecto": 1,
    "idConsumoCombustible": 1,
    "metrosPlaneados": 120,
    "diasPlaneados": 6,
    "estado": "COTIZANDO"
  }'
```

Para consultar una obra:

```bash
curl http://localhost:8080/api/obra/1
```

Para consultar el resumen de una cotización:

```bash
curl http://localhost:8080/api/cotizacion/1/resumen
```

Los nombres exactos de los campos requeridos para cada recurso están definidos en los DTO de solicitud ubicados en:

```
src/main/java/com/igmas/demo/dto/request
```

## Cálculos del resumen financiero

El endpoint `/api/cotizacion/{id}/resumen` integra los datos de la cotización, los detalles, los parámetros del sistema, los gastos reales y la ejecución de la obra.

Incluye, entre otros valores:

- Costos directos.

- Administración.

- Imprevistos.

- Utilidad.

- IVA.

- Total de la cotización.

- Gasto real.

- Sobrecosto.

- Utilidad real.

- Metros y días planeados.

- Metros y días reales.

- Rendimiento planeado.

- Rendimiento real.

- Diferencia de rendimiento.

- Resumen por rubro y semáforo financiero.

Los tipos de cálculo de los detalles son:

- `NORMAL`: cantidad por precio unitario.

- `DESGASTE`: cantidad dividida por vida útil en metros y multiplicada por el precio.

- `COMBUSTIBLE`: cantidad de metros por galones por metro y por precio del combustible.

El semáforo financiero utiliza estas reglas:

- `VERDE`: desviación menor o igual a 0 %.

- `AMARILLO`: desviación mayor a 0 % y menor o igual a 10 %.

- `ROJO`: desviación superior al 10 %.

## CORS

El backend permite peticiones desde los puertos utilizados normalmente por Live Server:

```
http://127.0.0.1:5500
http://localhost:5500
http://127.0.0.1:5501
http://localhost:5501
http://127.0.0.1:5502
http://localhost:5502
```

También permite los métodos `GET`, `POST`, `PUT`, `DELETE`, `PATCH` y `OPTIONS`, además de cualquier encabezado.

La configuración se encuentra en:

```
src/main/java/com/igmas/demo/config/CorsConfig.java
```

Si el frontend se ejecuta en otro puerto, agrega su origen en `CorsConfig` y reinicia el backend.

## Arquitectura del proyecto

```
src/
├── main/
│   ├── java/com/igmas/demo/
│   │   ├── config/             # Configuración CORS
│   │   ├── controller/         # Endpoints REST
│   │   ├── dto/
│   │   │   ├── request/        # Objetos de entrada y validación
│   │   │   └── response/       # Objetos de salida de la API
│   │   ├── enums/              # Estados, operaciones y tipos de cálculo
│   │   ├── mapper/             # Conversión entre DTO y modelos
│   │   ├── model/              # Entidades JPA
│   │   ├── repository/         # Acceso a MySQL y consultas SQL
│   │   └── service/            # Reglas de negocio
│   └── resources/
│       └── application.properties
└── test/                       # Pruebas del proyecto
```

La aplicación se inicia desde:

```
src/main/java/com/igmas/demo/DemoApplication.java
```

## Orden recomendado para ejecutar el sistema completo

1. Crear la base de datos usando el repositorio [BaseDeDatos_IGMAS](https://github.com/Johanbadillo/BaseDeDatos_IGMAS.git).

1. Configurar las credenciales de MySQL en `application.properties`.

1. Iniciar este backend en el puerto `8080`.

1. Confirmar que Swagger UI cargue correctamente.

1. Iniciar el frontend con Live Server.

1. Abrir el `index.html` del frontend y verificar que el Dashboard cargue la información.

## Solución de problemas frecuentes

### Error de conexión con MySQL

Verifica que:

- MySQL esté iniciado.

- La base de datos exista.

- El puerto de MySQL sea el esperado, normalmente `3306`.

- El usuario y la contraseña estén correctamente configurados.

- Las tablas, vistas y triggers del script SQL hayan sido creados.

### Error CORS desde el frontend

Verifica que el frontend esté abierto desde uno de los orígenes permitidos en `CorsConfig.java`. Si Live Server seleccionó otro puerto, agrégalo a `allowedOrigins` y reinicia el backend.

### Error al calcular el resumen

Verifica que:

- La cotización exista.

- La obra relacionada tenga tipo de proyecto y consumo de combustible.

- Los parámetros `ADMINISTRACION`, `IMPREVISTOS` e `IVA` existan.

- La base de datos tenga las vistas financieras requeridas.

- Los detalles de cotización tengan catálogo y tipo de cálculo válidos.

### Error de validación `400`

Revisa el cuerpo JSON enviado y las restricciones del DTO correspondiente. Los DTO de entrada utilizan `jakarta.validation` para validar los datos antes de enviarlos al servicio.

## Notas de seguridad

- No compartas credenciales reales de MySQL.

- No habilites CORS para cualquier origen en un entorno de producción sin una justificación.

- Antes de publicar el servicio, configura autenticación, autorización, HTTPS y manejo centralizado de errores.

- La configuración incluida está orientada al entorno local de desarrollo y demostración.
