# Analizador de Texto con Algoritmo KMP

Sistema de análisis de texto implementado con el algoritmo Knuth-Morris-Pratt (KMP) para búsqueda eficiente de patrones en archivos de texto.

## Características

- ✅ Algoritmo KMP optimizado (O(n+m))
- ✅ Búsqueda case sensitive
- ✅ Arquitectura multicapa (MVC + Services + DAO + Persistence)
- ✅ Identificación de líneas y posiciones exactas
- ✅ Conteo de coincidencias
- ✅ Medición de tiempo de búsqueda

## Arquitectura
```
Presentación (Main)
        ↓
   Controller
        ↓
     Service
        ↓
       DAO
        ↓
   Persistence
```

### Capas:
- **Model**: Entidades del dominio (TextDocument, PatternMatch)
- **DTO**: Objetos de transferencia de datos
- **Mapper**: Conversión entre entidades y DTOs
- **Persistence**: Almacenamiento genérico en memoria
- **DAO**: Acceso a datos específico por entidad
- **Service**: Lógica de negocio (KMP, búsqueda, archivos)
- **Controller**: Orquestación y punto de entrada

## Uso
```java
TextAnalyzerController controller = TextAnalyzerController.getInstance();

// Cargar archivo
TextDocumentDTO document = controller.loadFile("ruta/archivo.txt");

// Buscar patrón (case sensitive)
SearchResultDTO result = controller.searchPattern(document.getId(), "patron");

// Obtener resultados
System.out.println("Coincidencias: " + result.getTotalMatches());
```

## Compilar y Ejecutar
```bash
# Compilar
javac -d bin src/**/*.java src/*.java

# Ejecutar
java -cp bin Main
```

## Requisitos

- Java 25
- Sin dependencias externas