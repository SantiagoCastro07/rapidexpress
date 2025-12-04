## 🚀 Descripción del Proyecto

RapidExpress es un sistema integral diseñado para optimizar la operación logística de una empresa de mensajería en crecimiento.
El sistema permite gestionar:

🚚 Flotas de vehículos

👷‍♂️ Conductores

🗺️ Rutas

📦 Órdenes de envío

🔄 Asignación automática de rutas a conductores

📊 Reportes operativos

El objetivo principal es mejorar la eficiencia, la planificación, la trazabilidad y la toma de decisiones basada en información confiable.

Este proyecto incorpora un backend conectado a una base de datos en la nube, permitiendo una operación centralizada, escalable y segura.


##  🛠️ Tecnologías Utilizadas
Backend / Scripts

Apache HTTP Server 2.4

SQL (PostgreSQL recomendado)

Librerías:

psycopg2 (conexión a PostgreSQL)

dotenv (manejo de variables de entorno)

json (carga de configuraciones)

datetime

Base de Datos

PostgreSQL en la nube (ElephantSQL, Supabase, Neon o AWS RDS)

Herramientas Adicionales

Git & GitHub

PlantUML para diagramas ERD

Terminal / CLI

##  🧩 Diseño de la Base de Datos

La base de datos del sistema sigue un modelo relacional dividido en las siguientes entidades principales:

Vehículos: Información de flota y estado operativo.

Conductores: Datos personales, licencias y asignaciones.

Rutas: Origen, destino, distancia y prioridad.

Órdenes: Registra envíos, cliente, peso y vehículo encargado.

Asignaciones: Une conductor + vehículo + ruta + fecha.

##  📘 Descripción resumida del modelo

Un conductor puede tener múltiples asignaciones.

Un vehículo también puede tener múltiples asignaciones.

Una ruta puede formarse parte de varias asignaciones distintas.

Una orden se asocia a un vehículo y puede incluir un conductor asignado.

## Diagrama ERD

![diagrama ERD](/imgReadme/diagramaER.jpeg)

## ⚙️ Instalación y Ejecución

### 1️⃣ Descargar el proyecto
```bash
git clone https://github.com/tuusuario/rapidexpress.git
cd rapidexpress
```

---

### 2️⃣ Configuración de Apache

**➤ Instalar Apache**
```bash
sudo apt update
sudo apt install apache2
```

**➤ Habilitar módulos necesarios**
```bash
sudo a2enmod cgi
sudo a2enmod rewrite
sudo systemctl restart apache2
```

---

### 3️⃣ Configurar el VirtualHost del sistema

Editar archivo:
```bash
sudo nano /etc/apache2/sites-available/rapidexpress.conf
```

Agregar:
```apache
<VirtualHost *:80>
    ServerName rapidexpress.com
    DocumentRoot /var/www/rapidexpress

    <Directory /var/www/rapidexpress>
        AllowOverride All
        Require all granted
    </Directory>

    ScriptAlias /cgi-bin/ /var/www/rapidexpress/cgi-bin/
    <Directory "/var/www/rapidexpress/cgi-bin/">
        AuthType None
        AllowOverride None
        Options +ExecCGI
        AddHandler cgi-script .cgi .pl .py
        Require all granted
    </Directory>

    ErrorLog ${APACHE_LOG_DIR}/rapidexpress_error.log
    CustomLog ${APACHE_LOG_DIR}/rapidexpress_access.log combined
</VirtualHost>
```

Habilitar sitio:
```bash
sudo a2ensite rapidexpress
sudo systemctl reload apache2
```

---

### 4️⃣ Configuración de la Base de Datos

**➤ Crear base de datos en la nube**  
(Supabase, ElephantSQL, Neon, AWS RDS, etc.)

**➤ Ejecutar los scripts SQL del proyecto:**
```bash
psql -h HOST -U USUARIO -d BASE -f sql/00_create_tables.sql
psql -h HOST -U USUARIO -d BASE -f sql/01_insert_data.sql
psql -h HOST -U USUARIO -d BASE -f sql/02_views.sql
psql -h HOST -U USUARIO -d BASE -f sql/03_triggers.sql
```

**➤ Configurar credenciales dentro del proyecto**
(Ejemplo para PHP en `config/db.php`):

```php
$host = "xxxxx";
$db   = "xxxxx";
$user = "xxxxx";
$pass = "xxxxx";
```

---

## 📘 Guía de Uso

Una vez desplegado en Apache, acceder desde:

```
http://localhost
```

Desde el menú principal es posible:

- Registrar vehículos  
- Registrar conductores  
- Crear rutas  
- Registrar órdenes  
- Realizar asignaciones  
- Generar reportes  
- Consultar información histórica  

 Cada módulo cuenta con formularios, validaciones y reportes propios.


## 👥 Autores

| Nombre                | Rol                                       | Contacto              |
|-----------------------|--------------------------------------------|------------------------|
| Nicolas Hernandez             | Desarrollador  | nicolashv7@gmail.com     |
| Santiago Castro      |Desarrollador| santiagocastro3110@gmail.com |



