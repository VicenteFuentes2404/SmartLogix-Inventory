# Inventory MS

Microservicio de catalogo, imagenes de productos, stock y observador de stock bajo.

## Ejecutar

```powershell
mvn spring-boot:run
```

Puerto: `8085`

## Pruebas y cobertura

```powershell
mvn test
mvn jacoco:report
mvn clean verify
```

Reporte JaCoCo:

```text
target/site/jacoco/index.html
```

Cobertura verificada: `61,97%`.

## Swagger

```text
http://localhost:8085/swagger-ui.html
http://localhost:8085/v3/api-docs
```

## DTOs principales

- `ProductRequestDTO`
- `ProductResponseDTO`
- `StockCheckResponseDTO`
- `StockMovementRequestDTO`

El stock bajo se maneja con `LowStockObserver` y publica el evento mediante el producer mockeado en pruebas.
