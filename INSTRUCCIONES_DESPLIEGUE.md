# Instrucciones de Despliegue - API Genérica

## 📋 Resumen del Proyecto

- **API**: Spring Boot con entidad "Product" (fácilmente modificable)
- **Base de datos**: MySQL 8.0 con persistencia en Kubernetes
- **Frontend**: Interfaz web HTML/CSS/JavaScript
- **Puertos**: API (8086), DB (3313), Frontend (80)

## 🚀 Comandos de Despliegue

### 1. Construir y Subir a Docker

```bash
# Navegar al directorio del proyecto
cd "C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial"

# Construir la imagen de la API
docker build -t generic-service:latest ./Api

# Verificar que la imagen se creó
docker images | findstr generic-service
```

### 2. Probar con Docker Compose (Opcional)

```bash
# Iniciar con Docker Compose
docker-compose -f docker-compose-generic.yml up --build -d

# Verificar estado
docker-compose -f docker-compose-generic.yml ps

# Probar API
curl http://localhost:8086/api/products

# Detener
docker-compose -f docker-compose-generic.yml down
```

### 3. Desplegar en Kubernetes

```bash
# Desplegar base de datos
kubectl apply -f k8s-generic-db-deployment.yaml

# Esperar que la base de datos esté lista
kubectl wait --for=condition=ready pod -l app=generic-db --timeout=120s

# Desplegar la API
kubectl apply -f k8s-generic-deployment.yaml

# Desplegar el frontend
kubectl apply -f k8s-frontend-deployment.yaml

# Verificar estado de los pods
kubectl get pods

# Verificar servicios y obtener puertos
kubectl get services
```

### 4. Probar el Despliegue

```bash
# Obtener el NodePort de la API
kubectl get service generic-service-service

# Probar API (reemplaza 30780 con el puerto asignado)
curl http://localhost:30780/api/products

# Obtener el NodePort del frontend
kubectl get service frontend-service

# Acceder al frontend (reemplaza 30781 con el puerto asignado)
# Abre en tu navegador: http://localhost:30781
```

## 🔧 Endpoints de la API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/products` | Obtener todos los productos |
| GET | `/api/products/{id}` | Obtener producto por ID |
| GET | `/api/products/name/{name}` | Obtener producto por nombre |
| GET | `/api/products/category/{category}` | Obtener productos por categoría |
| POST | `/api/products` | Crear nuevo producto |
| PUT | `/api/products/{id}` | Actualizar producto |
| DELETE | `/api/products/{id}` | Eliminar producto |

## 📝 Ejemplos de Uso

### Crear Producto (POST)
```json
{
    "name": "Laptop Dell",
    "description": "Laptop de alto rendimiento",
    "price": 999.99,
    "category": "Electrónica",
    "stockQuantity": 50,
    "isActive": true
}
```

### Actualizar Producto (PUT)
```json
{
    "name": "Laptop Dell Pro",
    "description": "Laptop actualizada",
    "price": 1099.99,
    "category": "Electrónica",
    "stockQuantity": 30,
    "isActive": true
}
```

## 🔄 Comandos Útiles

### Ver Logs
```bash
# Logs de la API
kubectl logs -f deployment/generic-service-deployment

# Logs de la base de datos
kubectl logs -f deployment/generic-db-deployment

# Logs del frontend
kubectl logs -f deployment/frontend-deployment
```

### Reiniciar Servicios
```bash
# Reiniciar API
kubectl delete pod -l app=generic-service

# Reiniciar base de datos
kubectl delete pod -l app=generic-db

# Reiniciar frontend
kubectl delete pod -l app=frontend
```

### Eliminar Despliegue
```bash
# Eliminar todo de Kubernetes
kubectl delete -f k8s-generic-deployment.yaml
kubectl delete -f k8s-generic-db-deployment.yaml
kubectl delete -f k8s-frontend-deployment.yaml

# Eliminar imagen Docker
docker rmi generic-service:latest
```

## 🏗️ Estructura de Archivos

```
Conjunta 3er Parcial/
├── Api/                          # Proyecto Spring Boot
│   ├── src/main/java/ec/edu/espe/
│   │   ├── model/Product.java      # Entidad (fácil de cambiar)
│   │   ├── dto/ProductDTO.java     # DTO para transferencia
│   │   ├── repository/ProductRepository.java
│   │   ├── service/ProductService.java
│   │   ├── controller/ProductController.java
│   │   └── ApiApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── Dockerfile
│   └── build.gradle
├── front/                         # Frontend web
│   └── index.html
├── docker-compose-generic.yml        # Docker Compose para pruebas locales
├── k8s-generic-db-deployment.yaml # Base de datos en Kubernetes
├── k8s-generic-deployment.yaml     # API en Kubernetes
├── k8s-frontend-deployment.yaml   # Frontend en Kubernetes
└── INSTRUCCIONES_DESPLIEGUE.md    # Este archivo
```

## 🔄 Cómo Cambiar la Entidad

Cuando tu profesor te dé la entidad específica:

1. **Renombrar archivos**: Reemplaza "Product" con el nombre de tu entidad
2. **Actualizar campos**: Modifica `Product.java` y `ProductDTO.java` con los campos de tu entidad
3. **Actualizar endpoints**: Cambia `/api/products` por `/api/tu-entidad` en `ProductController.java`
4. **Actualizar base de datos**: Cambia `generic_db` por el nombre de tu base de datos
5. **Reconstruir**: Vuelve a ejecutar los comandos de despliegue

## 🐛 Solución de Problemas

### Si la API no responde:
```bash
# Verificar pods
kubectl get pods

# Ver logs de errores
kubectl logs deployment/generic-service-deployment

# Verificar conectividad con la base de datos
kubectl exec -it deployment/generic-service-deployment -- curl -s http://localhost:8086/actuator/health
```

### Si la base de datos no inicia:
```bash
# Verificar logs de MySQL
kubectl logs deployment/generic-db-deployment

# Eliminar y recrear
kubectl delete -f k8s-generic-db-deployment.yaml
kubectl apply -f k8s-generic-db-deployment.yaml
```

### Si el frontend no se conecta:
- Verifica que el puerto en `front/index.html` coincida con el NodePort asignado
- Revisa los logs del navegador por errores de CORS
- Verifica que la API esté respondiendo correctamente

## ✅ Verificación Final

1. **API responde**: `curl http://localhost:30780/api/products`
2. **Frontend carga**: Abre `http://localhost:30781` en navegador
3. **CRUD completo**: Prueba crear, leer, actualizar y eliminar productos
4. **Persistencia**: Reinicia los pods y verifica que los datos permanezcan

¡Listo para presentar a tu profesor! 🎉
