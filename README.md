# Plant Health — Backend API

API REST construida con **Spring Boot 4 / Java 17** que soporta la app móvil de diagnóstico de plantas. Gestiona autenticación JWT, persiste los diagnósticos generados por el modelo TFLite on-device y genera recomendaciones de tratamiento usando **OpenAI GPT-4o-mini**.

---

## Índice

1. [Stack Tecnológico](#1-stack-tecnológico)
2. [Requisitos Previos](#2-requisitos-previos)
3. [Configuración Local](#3-configuración-local)
4. [Variables de Entorno](#4-variables-de-entorno)
5. [Ejecutar en Desarrollo](#5-ejecutar-en-desarrollo)
6. [Despliegue en Producción](#6-despliegue-en-producción)
7. [Endpoints Principales](#7-endpoints-principales)
8. [Arquitectura por Capas](#8-arquitectura-por-capas)

---

## 1. Stack Tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Spring Boot 4.0.x |
| Lenguaje | Java 17 |
| Base de datos | PostgreSQL (Supabase) |
| ORM | Spring Data JPA / Hibernate |
| Seguridad | Spring Security + JWT (JJWT 0.12.6) |
| Mapeo de objetos | MapStruct 1.6.3 |
| Boilerplate | Lombok |
| IA Tratamientos | OpenAI GPT-4o-mini (via RestClient) |
| Email | Spring Boot Starter Mail |
| Documentacion API | SpringDoc OpenAPI (Swagger UI) |
| Build | Maven |

---

## 2. Requisitos Previos

- **Java 17** (`java -version`)
- **Maven 3.9+** (`mvn -version`)
- Cuenta en **[Supabase](https://supabase.com)** con un proyecto PostgreSQL creado
- API key de **[OpenAI](https://platform.openai.com/api-keys)**
- (Opcional) cuenta SMTP para el envío de correos de verificación

---

## 3. Configuración Local

### Clonar el repositorio

```bash
git clone https://github.com/SaulRosero11/backend-plant-health.git
cd backend-plant-health
```

### Crear el archivo `.env`

```bash
cp .env.example .env
```

Edita `.env` con tus credenciales reales (ver sección 4).

> El archivo `.env` está en `.gitignore` y **nunca debe commitearse**.

---

## 4. Variables de Entorno

Copia `.env.example` a `.env` y rellena cada valor:

```env
# Base de Datos (Supabase PostgreSQL via JDBC)
DB_URL=jdbc:postgresql://db.<project-ref>.supabase.co:5432/postgres
DB_USERNAME=postgres
DB_PASSWORD=<password de Supabase>

# JWT
JWT_SECRET=<hex string de minimo 64 caracteres>
JWT_EXPIRATION_MS=900000
JWT_REFRESH_EXPIRATION_MS=2592000000

# Correo SMTP
MAIL_HOST=smtp.hostinger.com
MAIL_PORT=465
MAIL_USERNAME=<correo@dominio.com>
MAIL_PASSWORD=<password SMTP>

# App
APP_BASE_URL=http://localhost:8080

# OpenAI
OPENAI_API_KEY=sk-proj-...
```

| Variable | Descripción |
|---|---|
| `DB_URL` | JDBC URL de Supabase. Obtener en Dashboard → Project Settings → Database → Connection String (modo URI) |
| `DB_USERNAME` | Usuario de la BD (por defecto `postgres`) |
| `DB_PASSWORD` | Contraseña de la BD en Supabase |
| `JWT_SECRET` | Clave para firmar los tokens JWT. Generar con `openssl rand -hex 32` |
| `JWT_EXPIRATION_MS` | Duración del access token (15 min = 900000 ms) |
| `JWT_REFRESH_EXPIRATION_MS` | Duración del refresh token (30 días = 2592000000 ms) |
| `MAIL_HOST` | Servidor SMTP para verificación de email |
| `MAIL_PORT` | Puerto SMTP (465 para SSL) |
| `OPENAI_API_KEY` | API key de OpenAI para generación de tratamientos |
| `APP_BASE_URL` | URL pública del servidor (se usa en los links del correo) |

---

## 5. Ejecutar en Desarrollo

```bash
mvn spring-boot:run
```

El servidor arranca en `http://localhost:8080`.

**Swagger UI:** `http://localhost:8080/swagger-ui.html`  
**OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

### Construir el JAR

```bash
mvn clean package -DskipTests
java -jar target/planthealth-*.jar
```

---

## 6. Despliegue en Producción

### Railway (recomendado)

1. Conectar el repositorio en [railway.app](https://railway.app).
2. Railway detecta el `pom.xml` automáticamente con Nixpacks.
3. Configurar las variables de entorno en el panel de Railway.
4. El servicio queda expuesto en el puerto 8080.

### Render

1. Nuevo servicio → **Web Service** → conectar el repo.
2. **Build command:** `mvn clean package -DskipTests`
3. **Start command:** `java -jar target/planthealth-*.jar`
4. **Runtime:** Java 17.
5. Agregar las variables de entorno.

### VPS con systemd (Ubuntu)

```bash
# 1. Instalar Java 17
sudo apt update && sudo apt install -y openjdk-17-jre-headless

# 2. Subir el JAR
scp target/planthealth-*.jar usuario@servidor:/opt/planthealth/app.jar

# 3. Crear el archivo de entorno
sudo nano /opt/planthealth/.env  # pegar las variables

# 4. Crear servicio systemd
sudo tee /etc/systemd/system/planthealth.service > /dev/null <<EOF
[Unit]
Description=Plant Health API
After=network.target

[Service]
User=ubuntu
WorkingDirectory=/opt/planthealth
EnvironmentFile=/opt/planthealth/.env
ExecStart=/usr/bin/java -jar /opt/planthealth/app.jar
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

sudo systemctl daemon-reload
sudo systemctl enable planthealth
sudo systemctl start planthealth

# Ver logs
sudo journalctl -u planthealth -f
```

### Base de Datos — Supabase

El backend se conecta a PostgreSQL de Supabase **via JDBC estándar**, sin SDK de Supabase.

Para obtener la URL de conexión:
> Supabase Dashboard → Project Settings → Database → Connection String → **URI** (modo Session, puerto 5432)

El esquema es gestionado por **Spring JPA** (`ddl-auto: update` en desarrollo). Para producción se recomienda cambiar a `validate` y usar Flyway.

---

## 7. Endpoints Principales

Base URL: `/api/v1`

| Método | Ruta | Descripción | Auth |
|---|---|---|---|
| POST | `/auth/register` | Registrar usuario | No |
| GET | `/auth/verify-email?token=` | Verificar email | No |
| POST | `/auth/login` | Iniciar sesion | No |
| POST | `/auth/refresh` | Renovar token | No |
| POST | `/auth/logout` | Cerrar sesion | Si |
| GET | `/auth/me` | Usuario autenticado | Si |
| POST | `/onboarding/complete` | Completar onboarding | Si |
| POST | `/scan/diagnose` | Guardar diagnostico + IA treatment | Si |
| GET | `/scan/{scanId}/treatment` | Obtener/generar tratamiento de un scan | Si |
| POST | `/scan/treatment/generate` | Generar tratamiento nuevo con IA | Si |
| GET | `/plants` | Listar plantas del usuario | Si |
| POST | `/plants` | Agregar planta al seguimiento | Si |
| GET | `/plants/{id}` | Detalle de planta | Si |
| GET | `/plants/{id}/history` | Historial clinico | Si |
| DELETE | `/plants/{id}` | Eliminar planta (soft delete) | Si |
| POST | `/plants/{id}/treatments` | Registrar tratamiento aplicado | Si |
| GET | `/inventory/summary` | Resumen por estado y cultivo | Si |
| GET | `/reminders` | Listar recordatorios | Si |
| POST | `/reminders` | Crear recordatorio | Si |
| PATCH | `/reminders/{id}` | Marcar hecho / editar | Si |

---

## 8. Arquitectura por Capas

```
presentation/      Controllers, DTOs (Java Records), GlobalExceptionHandler
      |
application/       Use Cases (orquestacion de negocio, @Transactional)
      |
domain/            Modelos POJO puros, interfaces de repositorio, excepciones
      ^
      |
infrastructure/    JPA Entities, Spring Data Repos, MapStruct Mappers,
                   Spring Security, JWT, TreatmentAIService (OpenAI)
```

- La capa de dominio **no tiene dependencias de Spring ni de JPA**.
- Los casos de uso dependen de interfaces, no de implementaciones (DIP).
- `TreatmentAIService` llama a OpenAI via `RestClient` y retorna `null` si falla (degradacion elegante).
