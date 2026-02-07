# COMANDOS PARA DOCKER Y KUBERNETES

## 1. CONSTRUIR IMAGENES DOCKER

```bash
# API Principal (Cliente-Service)
cd C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\Api
docker build -t cliente-service:latest .

# Poliza-Service
cd C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\Poliza-Service
docker build -t poliza-service:latest .

# PlanSeguros-Service
cd C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\PlanSeguros-Service
docker build -t planseguros-service:latest .

# Frontend
cd C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial\front
docker build -t frontend:latest .
```

## 2. VER IMAGENES DOCKER

```bash
docker images
```

## 3. SUBIR A KUBERNETES (kubectl apply)

```bash
cd C:\APLICACIONES DISTRIBUIDAS\PARCIAL 3\Conjunta 3er Parcial

# Bases de datos
kubectl apply -f k8s-polizas-db-deployment.yaml
kubectl apply -f k8s-planseguros-db-deployment.yaml

# Servicios
kubectl apply -f k8s-polizas-service-deployment.yaml
kubectl apply -f k8s-planseguros-service-deployment.yaml
kubectl apply -f k8s-frontend-deployment.yaml
```

## 4. VER ESTADO EN KUBERNETES

```bash
# Ver todos los pods
kubectl get pods

# Ver todos los servicios
kubectl get services

# Ver deployments
kubectl get deployments

# Ver logs de un pod especifico
kubectl logs <nombre-del-pod>

# Ver descripcion detallada de un pod
kubectl describe pod <nombre-del-pod>
```

## 5. BORRAR DE KUBERNETES

```bash
# Borrar deployments y servicios
kubectl delete deployment cliente-service-deployment
kubectl delete deployment poliza-service-deployment
kubectl delete deployment planseguros-service-deployment
kubectl delete deployment frontend-deployment

kubectl delete service cliente-service-service
kubectl delete service poliza-service-service
kubectl delete service planseguros-service-service
kubectl delete service frontend-service

# O borrar todo de una vez
kubectl delete -f .
```

## 6. ACCESO A LOS SERVICIOS

```
Cliente-Service:   http://localhost:30080/api/clientes
PlanSeguros-Service: http://localhost:30081/api/planes-seguro
Poliza-Service:    http://localhost:30082/api/polizas
Frontend:          http://localhost:30083
```

## 7. COMANDOS UTILES

```bash
# Ver NodePorts asignados
kubectl get svc

# Escalar un servicio (replicas)
kubectl scale deployment cliente-service-deployment --replicas=3

# Reiniciar un deployment
kubectl rollout restart deployment cliente-service-deployment

# Ver eventos del cluster
kubectl get events
```
