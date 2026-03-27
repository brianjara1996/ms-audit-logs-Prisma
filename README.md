<div align="center">
    <img alt="Spring Boot Logo" width="250" height="auto" src="https://d1dq91zatgtr9n.cloudfront.net/logos/logo-spring.svg" />
</div>

<div align="center">

# ms-security-audit

</div>

<div align="center">
    <img alt="Java" src="https://img.shields.io/badge/Java-v21-red?style=for-the-badge&logo=java" />
    <img alt="Maven" src="https://img.shields.io/badge/Maven-v3.9.6-purple?style=for-the-badge" />
    <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-3-green?style=for-the-badge" />
    <img alt="Release" src="https://img.shields.io/badge/Release-0.3.1-blue?style=for-the-badge" />
    <br/>
</div>

## Bienvenida

¡Te damos una cálida bienvenida al arquetipo de desarrollo de microservicios basado en Spring Boot, Java 21 y Maven! Este conjunto de herramientas está diseñado para proporcionarte una base sólida y eficiente para el desarrollo de microservicios, aprovechando las últimas innovaciones en el ecosistema Java. ¡Explora y disfruta del potencial que ofrece este arquetipo para acelerar tu desarrollo de software!

### Desarrollo Ágil y Productivo

Con Spring Boot, el desarrollo se vuelve ágil y productivo. La configuración predeterminada y la convención sobre configuración permiten centrarte en la lógica de negocio, acelerando el tiempo de entrega de tu aplicación.

### Innovación con Java 21

Java 21 ofrece las últimas características del lenguaje y mejoras de rendimiento. Mantente al día con la innovación en el mundo Java, aprovechando las capacidades más recientes para el desarrollo de tu microservicio.

### Gestión Efectiva de Dependencias

Maven simplifica la gestión de dependencias y la construcción del proyecto. Con una estructura de proyecto bien definida, puedes gestionar eficazmente las dependencias y mantener un entorno de desarrollo ordenado.

### Escalabilidad y Rendimiento

Spring Boot y Java 21 proporcionan una plataforma sólida para construir microservicios escalables y de alto rendimiento. Aprovecha la arquitectura basada en Spring Boot para gestionar fácilmente la escalabilidad de tu aplicación.

### Configuración Sencilla y Flexible

La configuración de la aplicación se vuelve sencilla y flexible con Spring Boot. Utiliza anotaciones y propiedades para configurar tu aplicación de manera intuitiva y fácil de entender.

### Comunidad Activa y Soporte

Al utilizar tecnologías respaldadas por comunidades activas, tendrás acceso a una gran cantidad de recursos, tutoriales y soporte en línea. Únete a la próspera comunidad de desarrolladores que utilizan estas tecnologías en todo el mundo.

### Empieza Rápidamente

Este arquetipo te permite comenzar rápidamente con el desarrollo de tu microservicio, proporcionándote una base sólida, las mejores prácticas y las herramientas más recientes en el ecosistema de desarrollo de Java.

## Para Aplicaciones Empresariales

Este stack tecnológico ha sido diseñado teniendo en cuenta las necesidades de las aplicaciones empresariales. Algunos de los beneficios clave para entornos empresariales incluyen:

- **Escalabilidad Empresarial:** La arquitectura de microservicios y la robustez de Spring Boot permiten escalar vertical y horizontalmente para manejar las crecientes demandas empresariales.

- **Seguridad y Fiabilidad:** Spring Boot proporciona características integradas de seguridad y gestión de errores, garantizando la confidencialidad, integridad y disponibilidad de los datos en entornos empresariales críticos.

- **Mantenimiento Simplificado:** La estructura clara del proyecto y la gestión de dependencias de Maven facilitan el mantenimiento y la evolución de aplicaciones empresariales a lo largo del tiempo.

- **Integración Sencilla:** Spring Boot facilita la integración con otras tecnologías y sistemas empresariales, permitiendo una colaboración armoniosa con el ecosistema de la empresa.

Este arquetipo proporciona una base sólida para el desarrollo y mantenimiento de aplicaciones empresariales modernas, combinando la innovación tecnológica con la estabilidad y la eficiencia requeridas en entornos empresariales críticos.

</div>

## Glosario

- [📝 Requerimientos básicos](#basic-requirements)
- [🛠️ Instalar dependencias](#install-dependencies)
- [📚 Parent POM](#parent-pom)
- [🧩 Tiles](#tiles)
- [⚙️ Configuración](#configurations)
- [💻 Scripts](#scripts)
- [🐳 Docker](#docker)
- [📍 Endpoints](#endpoints)
- [🧪 Ejecución de pruebas](#tests)
- [📤 Commits](#commits)
- [📄 Changelog](#changelog)
- [✏️ Codestyle](#codestyle)
- [🔍 Observabilidad](#observability)
- [🛢️ Base de datos relacional](#relational-database)

---

<a name="basic-requirements"></a>

## 📝 Requerimientos básicos

Antes de comenzar con el desarrollo en este proyecto, asegúrate de tener los siguientes requisitos básicos instalados y configurados en tu entorno de desarrollo:

- **Java:** Asegúrate de tener Java 21 instalado en tu máquina. Puedes descargar la versión 21 de Java desde [java.com](https://www.java.com/).

- **Docker:** Este proyecto utiliza Docker para la gestión de contenedores. Asegúrate de tener Docker instalado y en ejecución. Puedes descargar Docker desde [docker.com](https://www.docker.com/get-started).

- **Git:** Para clonar y gestionar el repositorio del proyecto, necesitarás tener Git instalado. Puedes descargar Git desde [git-scm.com](https://git-scm.com/downloads).

- **Entorno de Desarrollo Integrado (IDE):** Se recomienda utilizar un IDE compatible con Java y Spring Boot, como IntelliJ IDEA o Eclipse. Asegúrate de tener el plugin de Spring Boot instalado si estás utilizando IntelliJ IDEA o Eclipse.

Es importante verificar que todos estos requisitos estén configurados correctamente antes de comenzar con el desarrollo. Si encuentras algún problema durante la configuración, consulta la documentación correspondiente de cada herramienta o busca ayuda en las comunidades en línea.

<a name="install-dependencies"></a>

## 🛠️ Instalar dependencias

> ⚠️ Antes de instalar las dependencias, es requerido realizar la configuración de la registry de **AWS CodeArtifacts**
> de manera local siguiendo los pasos que se encuentra en la [Documentación](https://prismamediosdepago.atlassian.net/wiki/spaces/DAYD/pages/282690318/Maven).

Para instalar las dependencias, ejecuta el siguiente comando en la raíz del proyecto:

```bash
./mvnw clean install
```

<a name="parent-pom"></a>

## 📚 Parent POM

Este arquetipo utiliza un Parent POM llamado `java-springboot-mvn-booster`.

Un Parent POM (Project Object Model) en Maven es un archivo POM que contiene configuraciones y dependencias comunes para varios proyectos. En este caso, el Parent POM proporciona una configuración base para proyectos basados en Spring Boot y Maven, estableciendo estándares y simplificando la gestión de dependencias.

Puedes obtener más información sobre el `java-springboot-mvn-booster` visitando el repositorio en [GitLab](https://gitlab.com/arquitectura-prisma/arquitectura/arquitectura-empresarial/archetypes/libraries/backend/jvm/java/java-springboot-mvn-booster).

<a name="tiles"></a>

## 🧩 Tiles

En el contexto de este arquetipo, Apache Tiles facilita la gestión de la configuración del proyecto, permitiendo una estructura modular y fácil de mantener. Los "tiles" son bloques de configuración que se pueden combinar para construir la configuración completa del proyecto. Esto mejora la legibilidad y mantenimiento del código al dividir la configuración en partes más pequeñas y manejables.

Aprovecha las ventajas de Apache Tiles para simplificar y organizar la configuración de tu proyecto de manera eficiente.

Puedes obtener más información sobre los tiles disponibles visitando el repositorio en [GitLab](https://gitlab.com/arquitectura-prisma/arquitectura/arquitectura-empresarial/archetypes/libraries/backend/jvm/java/tiles).

### Acceptance Testing Tile

Este tile incluye la configuración para la generación y análisis de informes de cobertura de código usando JaCoCo (Java Code Coverage library) y la ejecución de pruebas unitarias utilizando el Maven Surefire Plugin.

#### Exclusión de directorios de Jacoco

En caso de requerir excluir directorios de forma adicional a los que se encuentran declarados en el tile `java-springboot-mvn-acceptance-testing-tile` es posible sobrescribir esta configuración a fin de añadir los mismos. Esto podemos lograrlo haciendo referencia al __plugin__ en en la sección correspondiente de __plugins__ dentro del __POM__ y declarando dentro de la sección de configuración los directorios que deseen excluirse. A continuación, se muestra un ejemplo donde excluye el archivo 'Test':

```xml
<plugin>
    <groupId>org.jacoco</groupId>
    <artifactId>jacoco-maven-plugin</artifactId>
    <configuration>
        <excludes>
            <exclude>**/Test.*</exclude>
        </excludes>
    </configuration>
</plugin>
```

<a name="configurations"></a>

## ⚙️ Configuración

Esta sección detalla el contenido del archivo `application.yml`, que es fundamental para la configuración del microservicio. El archivo `application.yml` contiene configuraciones clave que definen el comportamiento del servicio, desde la configuración del servidor hasta la conexión con APIs externas y la gestión de logs.

A continuación se presenta el contenido del archivo `application.yml` con comentarios explicativos para cada sección:

```sh
# Configuración del servidor
server:
  servlet:
    context-path: /v1/seed  # Ruta del contexto del servlet
  port: 8080  # Puerto del servidor
  compression:
    enabled: true  # Habilitar compresión
    min-response-size: 2048  # Tamaño mínimo de respuesta para aplicar compresión
    mime-types: application/json,application/xml,text/html,text/xml,text/plain  # Tipos MIME que se comprimirán

version:
  seed: 1.1.0 # Versión de la semilla (No modificar)
  app: @project.version@ # Versión de la aplicación
  
# Configuración de Spring
spring:
  output:
    ansi.enabled: ALWAYS  # Habilitar salida ANSI en la consola
  application:
    name: ms-security-audit  # Nombre de la aplicación
  jackson:
    property-naming-strategy: SNAKE_CASE  # Estrategia de nombramiento de propiedades Jackson
  web:
    resources:
      add-mappings: false  # No añadir automáticamente recursos mapeados
  banner: 
    location: classpath:banner.txt # Ubicación del banner de la aplicación
  datasource:
    url: ${SPRING_DATASOURCE_URL:jdbc:h2:mem:testdb} # URL de la base de datos
    username: ${SPRING_DATASOURCE_USERNAME:sa} # Usuario de la base de datos
    password: ${SPRING_DATASOURCE_PASSWORD:password} # Contraseña de la base de datos
  h2:
    console:
      enabled: true # Habilitar consola H2
  jpa:
    defer-datasource-initialization: true # Deferir la inicialización del origen de datos


# Configuración de Springdoc
springdoc:
  show-actuator: false  # No mostrar endpoints de Actuator en la documentación
  api-docs:
    path: /api-docs  # Ruta para la documentación API
  default-produces-media-type: application/json  # Tipo de medio predeterminado para producir

# Configuración de la documentación OpenAPI
documentation:
  openapi:
    info:
      prefix: ${API_PREFIX: MY_PREFIX}  # Prefijo para la API
      title: Sample API  # Título de la API
      description: Sample API documentation  # Descripción de la API
      version: @project.version@  # Versión de la API
      contact:
        name: Prisma Medios de Pago  # Nombre del contacto
        email: support@prismamp.com  # Correo electrónico del contacto
        
    healthcheck: # Configuración de healthcheck en Openapi
      path: /health/liveness # Path del healthcheck
      tag: Health Check # Tag del healthcheck
      summary: Liveness check # Resumen del healthcheck
      description: Liveness check for the application # Descripción del healthcheck
      
# Configuración de gestión
management:
  endpoint:
    health:
      group:
        readiness:
          include: readinessState,diskSpace,typicodeApi,db  # Incluir sondas específicas en el grupo de disponibilidad

# Configuración de APIs externas
apis:
  typicode:
    base-url: https://jsonplaceholder.typicode.com  # URL base de la API externa
    health-uri: /todos/1  # Ruta de la sonda de salud de la API externa
    posts-uri: /posts  # Ruta de los posts de la API externa
    post-uri: /posts/{id}  # Ruta de un post específico de la API externa
    connection-timeout: 5000  # Tiempo de espera de conexión en milisegundos
    response-timeout: 5000  # Tiempo de espera de respuesta en milisegundos

# Configuración de Logbook
logbook:
  exclude:
    - /**/health/**  # Excluir logs para la ruta de salud
  filter.enabled: true  # Habilitar filtrado de logs
  secure-filter.enabled: true  # Habilitar filtrado seguro de logs
  format.style: ${LOGGER_REQUEST_FORMAT_STYLE:json}  # Estilo de formato JSON
  strategy: body-only-if-status-at-least  # Estrategia de registro solo si el estado es al menos...
  minimum-status: 400  # Estado mínimo para registrar
  obfuscate:
    headers: ${LOGGER_OBFUSCATE_HEADERS:Authorization,X-Secret}  # Cabeceras a obfuscar
    parameters: ${LOGGER_OBFUSCATE_PARAMETERS:access_token,password}  # Parámetros a obfuscar
    body: ${LOGGER_OBFUSCATE_BODY:password,secret}  # Datos del cuerpo a obfuscar
  write:
    chunk-size: 1000  # Tamaño de fragmento para la escritura de logs

# Configuración de OpenTelemetry
otel:
  propagators: # Propagadores de OpenTelemetry
    - tracecontext
    - b3
    - xray
  traces:
    exporter: console # Exportador de trazas
  metrics:
    exporter: none # Exportador de métricas
  logs:
    exporter: none # Exportador de logs
  resource:
    attributes:
      deployment.environment: dev # Ambiente de despliegue
      service:
        name: archetype # Nombre del servicio
  exclude:
    paths: ${OTEL_EXCLUDE_PATHS:/health,/api-docs,/todos/1} # Rutas a excluir
```

Mediante la configuración adecuada de ciertos parámetros de la aplicación a través de variables de entorno, es posible lograr una integración efectiva y sin complicaciones.

A continuación, se presenta una lista detallada de las variables de entorno utilizadas en la configuración de la API, junto con su descripción correspondiente. Estas variables abarcan desde la definición de rutas y hosts hasta la configuración de la documentación de la API y la integración con servicios externos. Al comprender y manipular estas variables de manera efectiva, los equipos de desarrollo y operaciones pueden optimizar la configuración para garantizar un funcionamiento suave y eficiente en diversos entornos.

| Variable de Entorno         | Descripción                                                                                                                                                                                                    |
|-----------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| API_PREFIX                  | Prefijo para la API.                                                                                                                                                                                           |
| LOGGER_EXCLUDE_ENDPOINTS    | Exclusiones de endpoints para log de peticiones y respuestas.                                                                                                                                                  |
| LOGGER_REQUEST_FORMAT_STYLE | Estilo de formato de solicitud log de peticiones y respuestas. El default para pruebas locales es **http** para producción es obligatorio **json**.                                                            |
| LOGGER_OBFUSCATE_HEADERS    | Headers a obfuscar para log de peticiones y respuestas.                                                                                                                                                        |
| LOGGER_OBFUSCATE_PARAMETERS | Parámetros a obfuscar para log de peticiones y respuestas.                                                                                                                                                     |
| LOGGER_OBFUSCATE_BODY       | Campos JSON a obfuscar para log de peticiones y respuestas.                                                                                                                                                    |
| OTEL_TRACES_EXPORTER        | Exportador de trazas que se utilizará. El valor por default es **otlp**, para pruebas locales puede utilizarse **logging**.                                                                                    |
| OTEL_METRICS_EXPORTER       | Exportador de métricas que se utilizará. Para producción es obligatorio **none**.                                                                                                                              | 
| OTEL_LOGS_EXPORTER          | Exportador de registros que se utilizará. Para producción es obligatorio **none**.                                                                                                                             |
| OTEL_EXPORTER_OTLP_ENDPOINT | Host del colector de Opentelemetry a donde se enviarán las trazas. El valor por default es **http://localhost:4317**                                                                                           |
| OTEL_EXPORTER_OTLP_PROTOCOL | Protocolo de transporte OTLP que se utilizará para todos los datos de telemetría. El valor pot default es **grpc**                                                                                             |
| OTEL_EXCLUDE_PATHS          | Listado de paths separados por coma que desan excluise de la traza. Por default se excluye el path **'/health'**.                                                                                              |
| OTEL_EXCLUDE_ATTRIBUTES     | Listado de atributos separados por coma que se utilizarán para comparar la coincidencia con los paths declarados a excluir. Por default se evalúa el valor de los atributos **'http.target'** y **'http.url'**. |
| LOG_FORMAT                  | Formato de salida de los logs. El valor por default es **console**. Para producción debe configurarse como **console_json**.                                                                                   |
| LOG_LEVEL                   | Nivel de log para la aplicación. El valor por default es **INFO**.                                                                                                                                             |
| REQUEST_LOG_LEVEL           | Nivel de log para las peticiones. El valor por default es **INFO**.  Para loguear request y response de las peticiones configurar como **TRACE**.                                                              |
| SPRING_DATASOURCE_URL       | URL de la base de datos. El valor por default es **jdbc:h2:mem:testdb**.                                                                                                                                       |
| SPRING_DATASOURCE_USERNAME  | Usuario de la base de datos. El valor por default es **sa**.                                                                                                                                                   |
| SPRING_DATASOURCE_PASSWORD  | Contraseña de la base de datos. El valor por default es **password**.                                                                                                                                          |
| TESTCONTAINERS_HUB_IMAGE_NAME_PREFIX | Prefijo del nombre de la imagen de DockerHub para TestContainers. ⚠️ Para ejecutar el pipeline correctamente, es necesario configurarla. Esta variable debe apuntar al repositorio ECR interno de la empresa para que las imágenes se descarguen desde allí. Por ejemplo:  **account_number.dkr.ecr.us-east-1.amazonaws.com/base_test_**.                                                                                          |

<a name="-scripts"></a>

## 💻 Scripts

### Iniciar la aplicación Spring Boot:

- Ejecuta la aplicación Spring Boot localmente con Maven. Este comando también compila y empaqueta la aplicación antes de iniciarla.

```sh
./mvnw spring-boot:run
```

<a name="docker"></a>

## 🐳 Docker

El proyecto cuenta con un `dockerfile` y un `docker-compose.yml` de base, listo para utilizar y expandir sus
capacidades.

### Docker Build

Schema: `docker build . -t <user-docker>/<app-name>`

### Docker Compose

Schema: `docker run -d -p 8080:8080 --env-file .env <user-docker>/<app-name>`

### Ejemplo

```sh
docker build -t starter-template .
docker run -d -p 8080:8080 starter-template
```

```sh
docker build -t starter-template .
docker run -it -p 8080:8080 starter-template
```

### Archivo Docker-compose

El archivo `docker-compose.yml` define un entorno de contenedores para ejecutar diferentes servicios lo que facilita probar el desarrollo localmente.

#### Servicios de Opentelemetry

- Servicio `otel-collector`: Ejecuta en el puerto **4317** un colector de Opensearch. El colector tiene configurado un receptor `otlp` para aceptar datos de telemetría OpenTelemetry sobre el protocolo gRPC.

- Servicio `zipkin`: Expone el el puerto 9411 un servidor de Zipkin donde el colector de Otel envia los datos de telemetría. Además brinda una interfaz gráfica donde visualizar los datos.






- Para ejecutar el script que inicia los contenedores:

```sh
./assets/local/docker-compose/scripts/up.sh
```

### Detener la aplicación

- Para detener la aplicación:

```sh
^C (Ctrl + C) en la terminal en ejecución
./assets/local/docker-compose/scripts/down.sh
```

- Ejecución manual del archivo docker-compose:

```sh
docker-compose -f assets/local/docker-compose/docker-compose.yaml down
docker-compose -f assets/local/docker-compose/docker-compose.yaml up
```
Luego puedes iniciar la aplicación desde tu IDE favorito; cuando termines, puedes dejar los contenedores en ejecución o detenerlos con:

```sh
docker-compose -f assets/local/docker-compose/docker-compose.yaml down
```
<a name="endpoints"></a>

## 📍 Endpoints disponibles
### Health check

- [GET] /v1/seed/health
- [GET] /v1/seed/health/readiness
- [GET] /v1/seed/health/liveness
- [GET] /v1/seed/info

### Api docs endpoint

- [GET] /v1/seed/swagger-ui.html
- [GET] /v1/seed/api-docs

### Endpoints de prueba

- [GET] /v1/seed/posts
- [GET] /v1/seed/posts/paginated?page=0&size=1
- [GET] /v1/seed/posts/1
- [POST] /v1/seed/posts
- [PUT] /v1/seed/posts
- [DELETE] /v1/seed/posts


- [GET] /v1/seed/cards
- [GET] /v1/seed/cards/paginated?page=0&size=1
- [GET] /v1/seed/cards/1
- [POST] /v1/seed/cards
- [PUT] /v1/seed/cards
- [DELETE] /v1/seed/cards





<a name="tests"></a>

## 🧪 Ejecución de pruebas

### Contenedores de prueba: resolución de imagen

#### Uso con DockerHub

Para descargar sus contenedores para la prueba de integración desde DockerHub, no modifique el archivo `testcontainers.properties` en la carpeta `src/test/resources`. Con esta configuración apuntará a DockerHub. También es necesario realizar un inicio de sesión previo en DockerHub.

```shell
./mvnw test
```

<a name="commits"></a>

## 📤 Commits

Para los mensajes de commits se toma como
referencia [`conventional commits`](https://www.conventionalcommits.org/es/v1.0.0/#resumen).

```sh
<type>[optional scope]: <description>

[optional body]

[optional footer]
```

- **type:** chore, docs, feat, fix, refactor (más comunes)
- **scope:** indica la página, componente, funcionalidad
- **description:** comienza en minúsculas y no debe superar los 72 caracteres.

### Ejemplo

```sh
git commit -m "docs(readme): add documentantion to readme"
```

### Breaking change

```sh
git commit -am 'feat!: changes in application'
```

<a name="changelog"></a>

## 📄 Changelog

Todos los cambios notables de este proyecto se documentarán en el archivo [Changelog](./CHANGELOG.md).


<a name="codestyle"></a>

## ✏️ Codestyle

Este arquetipo incorpora una herramienta de desarrollo para ayudar a los programadores a escribir código Java que cumpla con un estándar de codificación. Para el estilo de codificación se toma como base el estándar de Google [`Google Style guide`](https://google.github.io/styleguide/javaguide.html).  
Para facilitar el desarrollo y mejorar la calidad del código se realizaron algunas modificaciones sobre estas reglas  las cuales se detalla a continuación:

#### Supresiones

* Se suprime la validación de [`Javadoc`](https://google.github.io/styleguide/javaguide.html#s7-javadoc) que obliga a documentar todas las clases y miembros
* Se suprime la validación de [`AbbreviationAsWordInName`](https://checkstyle.sourceforge.io/checks/naming/abbreviationaswordinname.html) que valida el ingreso de mayúsculas consecutivas en nombres de identificación

#### Adiciones

* Se añade validación de __imports__ no utilizados que corresponde al estándar de [`Oracle`](https://checkstyle.org/styleguides/sun-code-conventions-19990420/CodeConvTOC.doc.html)
* Se añade validación para comprobar si los archivos terminan con un separador de línea que corresponde al estándar de [`Oracle`](https://checkstyle.sourceforge.io/checks/misc/newlineatendoffile.html)
* Se añade validación para comprobar la visibilidad de los miembros de la clase que corresponde al estándar de [`Oracle`](https://checkstyle.sourceforge.io/checks/design/visibilitymodifier.html)

<a name="observability"></a>

## 🔍 Observabilidad

Este proyecto implementa observabilidad a través de OpenTelemetry, lo que permite recopilar y analizar datos de telemetría para monitorear el rendimiento y el comportamiento de la aplicación.

Para aprovechar al máximo las capacidades de observabilidad de este proyecto, es necesario desplegar un colector de OpenTelemetry en el entorno donde sea desplegado. Este colector recopila y exporta los datos de telemetría generados por la aplicación.

> ⚠️ Es importante tener en cuenta que este proyecto requiere una versión del colector de OpenTelemetry igual o superior a la 0.39. Si estás utilizando una versión anterior, te recomendamos que actualices a la versión 0.39 o superior para garantizar la compatibilidad y la funcionalidad completa.

<a name="relational-database"></a>

## 🛢️ Base de Datos Relacional

Este proyecto incluye la configuración para una base de datos relacional en memoria, utilizando H2 Database. H2 es una base de datos en memoria ligera que es útil para pruebas y desarrollo local.
Además, se añade un ejemplo básico de su implementación que puede consultarse en el repositorio de la entidad `Card`.

> 📌 Para mayor información puede revisar la siguiente documentación: [Integración con base de datos](https://prismamediosdepago.atlassian.net/wiki/spaces/DAYD/pages/282690876/Integraci+n+Base+de+Datos) 






---
