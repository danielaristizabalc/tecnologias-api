# proyecto-resilient-api

Este repositorio contiene una API reactiva construida con Spring WebFlux, arquitectura hexagonal y persistencia reactiva.

## Validación actual

- Estructura Java completa localizada de forma recursiva.
- Validación estática sin errores detectados en el workspace.
- El flujo principal confirmado es `RouterRest -> UserHandlerImpl -> UserUseCase -> UserPersistenceAdapter / EmailValidatorAdapter`.

## Estructura del proyecto

```text
proyecto-resilient-api/
├── build.gradle
├── settings.gradle
├── src/
│   ├── main/
│   │   ├── java/com/example/resilient_api/
│   │   │   ├── ResilientApiApplication.java
│   │   │   ├── application/
│   │   │   │   └── config/
│   │   │   │       └── UseCasesConfig.java
│   │   │   ├── domain/
│   │   │   │   ├── api/
│   │   │   │   │   └── UserServicePort.java
│   │   │   │   ├── constants/
│   │   │   │   │   └── Constants.java
│   │   │   │   ├── enums/
│   │   │   │   │   └── TechnicalMessage.java
│   │   │   │   ├── exceptions/
│   │   │   │   │   ├── BusinessException.java
│   │   │   │   │   ├── ProcessorException.java
│   │   │   │   │   └── TechnicalException.java
│   │   │   │   ├── model/
│   │   │   │   │   ├── EmailValidationResult.java
│   │   │   │   │   └── User.java
│   │   │   │   ├── spi/
│   │   │   │   │   ├── EmailValidatorGateway.java
│   │   │   │   │   └── UserPersistencePort.java
│   │   │   │   └── usecase/
│   │   │   │       └── UserUseCase.java
│   │   │   └── infrastructure/
│   │   │       ├── adapters/
│   │   │       │   ├── emailvalidatoradapter/
│   │   │       │   │   ├── EmailValidatorAdapter.java
│   │   │       │   │   ├── config/
│   │   │       │   │   │   ├── BulkheadConfiguration.java
│   │   │       │   │   │   ├── EmailValidatorConfig.java
│   │   │       │   │   │   └── RetryConfiguration.java
│   │   │       │   │   ├── dto/
│   │   │       │   │   │   ├── EmailValidationResponse.java
│   │   │       │   │   │   └── EmailValidatorProperties.java
│   │   │       │   │   └── util/
│   │   │       │   │       └── Constants.java
│   │   │       │   └── persistenceadapter/
│   │   │       │       ├── UserPersistenceAdapter.java
│   │   │       │       ├── entity/
│   │   │       │       │   └── UserEntity.java
│   │   │       │       ├── mapper/
│   │   │       │       │   └── UserEntityMapper.java
│   │   │       │       └── repository/
│   │   │       │           └── UserRepository.java
│   │   │       └── entrypoints/
│   │   │           ├── RouterRest.java
│   │   │           ├── dto/
│   │   │           │   └── UserDTO.java
│   │   │           ├── handler/
│   │   │           │   └── UserHandlerImpl.java
│   │   │           ├── mapper/
│   │   │           │   └── UserMapper.java
│   │   │           └── util/
│   │   │               ├── APIResponse.java
│   │   │               ├── Constants.java
│   │   │               └── ErrorDTO.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application.yaml
│   │       └── schema.sql
│   └── test/
│       └── java/com/example/resilient_api/
│           └── ResilientApiApplicationTests.java
```

## Ruta completa por clase

### Raíz

- `src/main/java/com/example/resilient_api/ResilientApiApplication.java`

### Application

- `src/main/java/com/example/resilient_api/application/config/UseCasesConfig.java`

### Domain

- `src/main/java/com/example/resilient_api/domain/api/UserServicePort.java`
- `src/main/java/com/example/resilient_api/domain/constants/Constants.java`
- `src/main/java/com/example/resilient_api/domain/enums/TechnicalMessage.java`
- `src/main/java/com/example/resilient_api/domain/exceptions/BusinessException.java`
- `src/main/java/com/example/resilient_api/domain/exceptions/ProcessorException.java`
- `src/main/java/com/example/resilient_api/domain/exceptions/TechnicalException.java`
- `src/main/java/com/example/resilient_api/domain/model/EmailValidationResult.java`
- `src/main/java/com/example/resilient_api/domain/model/User.java`
- `src/main/java/com/example/resilient_api/domain/spi/EmailValidatorGateway.java`
- `src/main/java/com/example/resilient_api/domain/spi/UserPersistencePort.java`
- `src/main/java/com/example/resilient_api/domain/usecase/UserUseCase.java`

### Infrastructure - adapters

- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/EmailValidatorAdapter.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/config/BulkheadConfiguration.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/config/EmailValidatorConfig.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/config/RetryConfiguration.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/dto/EmailValidationResponse.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/dto/EmailValidatorProperties.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/emailvalidatoradapter/util/Constants.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/persistenceadapter/UserPersistenceAdapter.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/persistenceadapter/entity/UserEntity.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/persistenceadapter/mapper/UserEntityMapper.java`
- `src/main/java/com/example/resilient_api/infrastructure/adapters/persistenceadapter/repository/UserRepository.java`

### Infrastructure - entrypoints

- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/RouterRest.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/dto/UserDTO.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/handler/UserHandlerImpl.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/mapper/UserMapper.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/util/APIResponse.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/util/Constants.java`
- `src/main/java/com/example/resilient_api/infrastructure/entrypoints/util/ErrorDTO.java`

### Resources y test

- `src/main/resources/application.properties`
- `src/main/resources/application.yaml`
- `src/main/resources/schema.sql`
- `src/test/java/com/example/resilient_api/ResilientApiApplicationTests.java`

## Mapa de implementación reactivo

Este es el orden recomendado para implementar nuevas capacidades sin romper la arquitectura reactiva.

1. Definir el modelo de dominio y sus reglas.
2. Definir el puerto de entrada del caso de uso.
3. Definir los puertos de salida requeridos por el caso de uso.
4. Implementar el caso de uso con Mono/Flux, sin bloqueos.
5. Crear los adaptadores de infraestructura para persistencia o APIs externas.
6. Crear el mapper entre DTOs, entidades y modelos de dominio.
7. Exponer la capacidad desde el entrypoint HTTP con router y handler.
8. Registrar las dependencias en `UseCasesConfig`.
9. Agregar configuración externa en `application.yaml` o `application.properties`.
10. Validar con pruebas reactivas y pruebas de contexto.

## Flujo reactivo actual

```text
POST /


  -> RouterRest
  -> UserHandlerImpl
  -> UserMapper
  -> UserUseCase
  -> EmailValidatorGateway / UserPersistencePort
  -> EmailValidatorAdapter / UserPersistenceAdapter
  -> WebClient / ReactiveCrudRepository
```

## Nueva capacidad: Registrar tecnologias

```text
src/main/java/com/example/resilient_api/
├── domain/
│   ├── api/TechnologyServicePort.java
│   ├── model/Technology.java
│   ├── spi/TechnologyPersistencePort.java
│   └── usecase/TechnologyUseCase.java
├── infrastructure/
│   ├── adapters/persistenceadapter/
│   │   ├── TechnologyPersistenceAdapter.java
│   │   ├── entity/TechnologyEntity.java
│   │   ├── mapper/TechnologyEntityMapper.java
│   │   └── repository/TechnologyRepository.java
│   └── entrypoints/
│       ├── TechnologyRouterRest.java
│       ├── dto/TechnologyDTO.java
│       ├── handler/TechnologyHandlerImpl.java
│       └── mapper/TechnologyMapper.java
```

### Script de base de datos

- `src/main/resources/schema.sql`

### Ruta del endpoint

- `POST /technology`

### Curl de prueba

```bash
curl --location 'http://localhost:8080/technology' \
--header 'Content-Type: application/json' \
--data '{
  "name": "Spring WebFlux",
  "description": "Framework reactivo para construir APIs no bloqueantes"
}'
```

## Observación

La estructura anterior queda como base de referencia para las próximas capacidades que se agreguen al proyecto.