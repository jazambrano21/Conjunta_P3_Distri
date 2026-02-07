# 🏢 Sistema Distribuido - Frontend React

## 📋 Descripción

Frontend React moderno para el sistema distribuido con 3 microservicios:
- **Polizas Service** (MySQL) - Gestión de clientes
- **Inventory Service** (PostgreSQL) - Gestión de productos  
- **Catalog Service** (PostgreSQL) - Gestión de catálogos

## 🚀 Características

### ✨ **Componentes React**
- **Navigation:** Navegación entre las 3 APIs
- **PolizasTab:** Gestión completa de clientes (CRUD)
- **InventoryTab:** Gestión completa de productos (CRUD)
- **CatalogTab:** Gestión completa de catálogos (CRUD)

### 🎨 **Diseño Moderno**
- **React 18** con Hooks
- **React Router** para navegación
- **Axios** para llamadas API
- **CSS Grid/Flexbox** responsive
- **Animaciones** suaves y transiciones
- **Alertas** amigables para feedback
- **Formularios** con validaciones

### 📱 **Funcionalidades**
- ✅ **CRUD completo** para cada entidad
- ✅ **Navegación** entre tabs
- ✅ **Formularios** con validación
- ✅ **Alertas** de éxito/error
- **Refresco** automático de datos
- **Responsive** design
- **Loading states**

## 🛠️ Estructura del Proyecto

```
frontend/
├── public/
│   └── index.html
│   └── favicon.ico
├── src/
│   ├── components/
│   │   ├── Navigation.js
│   │   ├── Navigation.css
│   │   ├── PolizasTab.js
│   │   ├── PolizasTab.css
│   │   ├── InventoryTab.js
│   │   ├── InventoryTab.css
│   │   ├── CatalogTab.js
│   │   └── CatalogTab.css
│   ├── App.js
│   ├── App.css
│   └── index.js
│   ├── index.css
│   └── App.js
├── package.json
├── Dockerfile
├── nginx.conf
└── README.md
```

## 🔧 Tecnologías Utilizadas

- **React 18.2.0**
- **React Router DOM 6.8.0**
- **Axios 1.6.0**
- **Node.js 18+**
- **Nginx** (para producción)
- **CSS3** con Grid/Flexbox

## 🚀 Instalación y Despliegue

### Instalación Local
```bash
# Instalar dependencias
npm install

# Iniciar servidor de desarrollo
npm start
```

### Construcción para Producción
```bash
# Construir la aplicación
npm run build

# Construir imagen Docker
docker build -t frontend:latest .
```

### Despliegue en Kubernetes
```bash
# Aplicar el deployment
kubectl apply -f k8s-frontend-deployment.yaml

# Verificar el estado
kubectl get pods -l app=frontend
kubectl get services
```

## 🔌 Endpoints de API

El frontend se conecta a las siguientes APIs:

- **Polizas (MySQL):** `http://localhost:30960/api/clientes`
- **Inventory (PostgreSQL):** `http://localhost:30961/api/products`
- **Catalog (PostgreSQL):** `http://localhost:30962/api/catalogs`

## 🎯 Configuración

Las URLs de las APIs están configuradas en los archivos JavaScript de cada componente. Para cambiar las URLs, modifica las constantes `API_BASE_URLS` en los archivos correspondientes.

## 📱‍📲 Capturas de Pantalla

El proyecto incluye una interfaz completa con:
- Formularios intuitivos
- Listas de datos con cards
- Navegación por tabs
- Alertas de feedback
- Estados de carga
- Diseño responsive

## 🎯 Objetivo Cumplido

✅ **Frontend React** con componentes modulares  
✅ **Conexión** con 3 APIs diferentes  
✅ **Diseño moderno** y responsive  
✅ **CRUD completo** para cada entidad  
✅ **Navegación** intuitiva  
✅ **Deploy** con Docker y Kubernetes
