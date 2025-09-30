# quarkus-tipo-cambio

Microservicio Quarkus (Java 21) que consulta tipo de cambio desde una API externa y
registra el número de consultas por DNI con límite de **10 por día** (H2 en memoria).

## Ejecutar en dev
```bash
mvn quarkus:dev
```

## Endpoint
```
GET http://localhost:8080/tipo-cambio?dni=12345678
```

- Respuestas:
  - 200: JSON de tipo de cambio (según API externa)
  - 400: si falta `dni` o si se excede el límite de 10 consultas diarias

## Notas
- BD H2 en memoria (se resetea al reiniciar).
- Cliente externo configurado en `application.properties`.
