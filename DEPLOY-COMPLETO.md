# 🚀 Sistema Distribuido - Deploy Completo

## 📋 Arquitectura del Sistema

### 🏢 **3 Microservicios Independientes:**

1. **API Principal (MySQL)** - `http://localhost:8086`
   - **Entidad:** Cliente
   - **Base de datos:** MySQL
   - **Puerto:** 8086

2. **Poliza-Service (PostgreSQL)** - `http://localhost:8087`
   - **Entidad:** Poliza
   - **Base de datos:** PostgreSQL
   - **Puerto:** 8087

3. **PlanSeguros-Service (PostgreSQL)** - `http://localhost:8088`
   - **Entidad:** PlanSeguro
   - **Base de datos:** PostgreSQL
   - **Puerto:** 8088

4. **Frontend React** - `http://localhost:3000`
   - **Tecnología:** React 18 + Axios
   - **Puerto:** 3000

---

## 🐳 **Comandos Docker**

### 🔨 **Construir Imágenes Docker**

```bash
# API Principal (MySQL)
cd "C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\Api"
docker build -t api-service:latest .

# Poliza-Service (PostgreSQL)
cd "C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\Poliza-Service"
docker build -t poliza-service:latest .

# PlanSeguros-Service (PostgreSQL)
cd "C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\PlanSeguros-Service"
docker build -t planseguros-service:latest .

# Frontend React
cd "C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\frontend"
docker build -t frontend:latest .
```

### 🏃‍♂️ **Ver Imágenes Docker**

```bash
# Listar todas las imágenes
docker images

# Ver detalles de imagen específica
docker inspect api-service:latest
docker inspect poliza-service:latest
docker inspect planseguros-service:latest
docker inspect frontend:latest
```

### 🗑️ **Eliminar Imágenes Docker**

```bash
# Eliminar imagen específica
docker rmi api-service:latest
docker rmi poliza-service:latest
docker rmi planseguros-service:latest
docker rmi frontend:latest

# Eliminar todas las imágenes (forzado)
docker rmi -f $(docker images -q)
```

---

## ☸️ **Comandos Kubernetes**

### 🚀 **Desplegar Todo el Sistema**

```bash
# Desplegar bases de datos
kubectl apply -f k8s-polizas-db-deployment.yaml
kubectl apply -f k8s-planseguros-db-deployment.yaml

# Esperar a que las bases de datos estén listas
kubectl get pods -l app=poliza-db
kubectl get pods -l app=planseguros-db

# Desplegar servicios
kubectl apply -f k8s-polizas-service-deployment.yaml
kubectl apply -f k8s-planseguros-service-deployment.yaml

# Desplegar frontend
kubectl apply -f k8s-frontend-deployment.yaml
```

### 📊 **Verificar Estado del Sistema**

```bash
# Ver todos los pods
kubectl get pods

# Ver todos los servicios
kubectl get services

# Ver deployments
kubectl get deployments

# Ver logs de un servicio específico
kubectl logs -f deployment/poliza-service-deployment
kubectl logs -f deployment/planseguros-service-deployment
kubectl logs -f deployment/api-deployment
kubectl logs -f deployment/frontend-deployment

# Ver detalles de un pod
kubectl describe pod <nombre-del-pod>
```

### 🔍 **Verificar Conectividad**

```bash
# Ver NodePorts asignados
kubectl get services

# Probar conectividad (desde dentro del cluster)
kubectl exec -it <pod-name> -- curl http://poliza-service-service:8087/api/polizas
kubectl exec -it <pod-name> -- curl http://planseguros-service-service:8088/api/planes-seguro
kubectl exec -it <pod-name> -- curl http://api-service:8086/api/clientes
```

### 🗑️ **Eliminar Despliegue**

```bash
# Eliminar todos los recursos por etiqueta
kubectl delete deployment,service -l app=poliza-db
kubectl delete deployment,service -l app=planseguros-db
kubectl delete deployment,service -l app=poliza-service
kubectl delete deployment,service -l app=planseguros-service
kubectl delete deployment,service -l app=api
kubectl delete deployment,service -l app=frontend

# Eliminar todo (forzado)
kubectl delete all --all
```

---

## 🌐 **URLs de Acceso**

### 📱 **Frontend:**
- **Local:** `http://localhost:3000`
- **Kubernetes:** `http://localhost:<NodePort-frontend>`

### 🔌 **APIs:**
- **API Principal (MySQL):** `http://localhost:8086/api/clientes`
- **Poliza-Service (PostgreSQL):** `http://localhost:8087/api/polizas`
- **PlanSeguros-Service (PostgreSQL):** `http://localhost:8088/api/planes-seguro`

### 📊 **Endpoints Principales:**

#### **API Principal (MySQL) - Clientes:**
```bash
GET    http://localhost:8086/api/clientes
POST   http://localhost:8086/api/clientes
GET    http://localhost:8086/api/clientes/{id}
PUT    http://localhost:8086/api/clientes/{id}
DELETE http://localhost:8086/api/clientes/{id}
```

#### **Poliza-Service (PostgreSQL) - Pólizas:**
```bash
GET    http://localhost:8087/api/polizas
POST   http://localhost:8087/api/polizas
GET    http://localhost:8087/api/polizas/{id}
GET    http://localhost:8087/api/polizas/cliente/{clienteId}
GET    http://localhost:8087/api/polizas/estado/{estado}
PUT    http://localhost:8087/api/polizas/{id}
DELETE http://localhost:8087/api/polizas/{id}
```

#### **PlanSeguros-Service (PostgreSQL) - Planes de Seguro:**
```bash
GET    http://localhost:8088/api/planes-seguro
POST   http://localhost:8088/api/planes-seguro
GET    http://localhost:8088/api/planes-seguro/{id}
GET    http://localhost:8088/api/planes-seguro/tipo/{tipo}
PUT    http://localhost:8088/api/planes-seguro/{id}
DELETE http://localhost:8088/api/planes-seguro/{id}
```

---

## 🔧 **Comandos Útiles**

### 📋 **Ver Recursos por Tipo:**
```bash
# Ver solo pods
kubectl get pods

# Ver solo servicios
kubectl get services

# Ver solo deployments
kubectl get deployments

# Ver todo en formato amplio
kubectl get all -o wide
```

### 📝 **Ver Logs en Tiempo Real:**
```bash
# Logs de todos los pods
kubectl logs -f --all-containers=true

# Logs de servicio específico
kubectl logs -f deployment/poliza-service-deployment --tail=100
```

### 🔄 **Reiniciar Servicios:**
```bash
# Reiniciar deployment
kubectl rollout restart deployment/poliza-service-deployment
kubectl rollout restart deployment/planseguros-service-deployment
kubectl rollout restart deployment/api-deployment

# Ver estado del rollout
kubectl rollout status deployment/poliza-service-deployment
```

### 📊 **Monitoreo de Recursos:**
```bash
# Uso de recursos
kubectl top pods
kubectl top nodes

# Eventos del cluster
kubectl get events --sort-by=.metadata.creationTimestamp
```

---

## ✅ **Verificación Final**

### 🎯 **Prueba de Integración:**

1. **Crear Cliente** en API Principal
2. **Crear PlanSeguro** en PlanSeguros-Service
3. **Crear Poliza** en Poliza-Service (referenciando cliente y plan)
4. **Verificar** que el frontend muestre todos los datos

### 🔍 **Comandos de Verificación:**
```bash
# Verificar que todos los pods estén corriendo
kubectl get pods -w

# Probar endpoints desde fuera del cluster
curl http://localhost:<NodePort>/api/clientes
curl http://localhost:<NodePort>/api/polizas
curl http://localhost:<NodePort>/api/planes-seguro

# Verificar frontend
curl http://localhost:<NodePort-frontend>
```

---

## 🎉 **¡Sistema Completo Listo!**

✅ **3 Microservicios** con bases de datos independientes  
✅ **Frontend React** conectado a todas las APIs  
✅ **Docker** listo para construcción  
✅ **Kubernetes** configurado para despliegue  
✅ **Comunicación** mediante DTOs y buenas prácticas  
✅ **Arquitectura** distribuida y escalable  

🚀 **¡Listo para producción!**
