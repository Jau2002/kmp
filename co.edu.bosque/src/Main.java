import controller.TextAnalyzerController;
import dto.PatternMatchDTO;
import dto.SearchResultDTO;
import dto.TextDocumentDTO;

public class Main {
    public static void main(String[] args) {
        // Solo interactúa con el controlador
        TextAnalyzerController controller = TextAnalyzerController.getInstance();

        try {
            // Cargar archivo
            System.out.println("=== ANALIZADOR DE TEXTO CON ALGORITMO KMP ===\n");
            System.out.println("Cargando archivo...");
            TextDocumentDTO document = controller.loadFile("./static/test.txt");
            System.out.println("✓ Archivo cargado: " + document.getFileName());
            System.out.println("✓ Tamaño: " + document.getFileSize() + " caracteres");
            System.out.println("✓ Cargado el: " + document.getLoadedAt());
            System.out.println("\n" + "=".repeat(60) + "\n");

            // Mostrar contenido del archivo
            System.out.println("CONTENIDO DEL ARCHIVO:");
            System.out.println("-".repeat(60));
            System.out.println(document.getContent());
            System.out.println("-".repeat(60) + "\n");

            // Buscar patrón 1: "Java"
            System.out.println("BÚSQUEDA 1: Patrón 'Java' (case sensitive)");
            System.out.println("-".repeat(60));
            SearchResultDTO result1 = controller.searchPattern(document.getId(), "Java");
            System.out.println("✓ Total de coincidencias: " + result1.getTotalMatches());
            System.out.println("✓ Tiempo de búsqueda: " + result1.getSearchTimeMs() + " ms");
            if (result1.getTotalMatches() > 0) {
                System.out.println("\nCoincidencias encontradas:");
                for (PatternMatchDTO match : result1.getMatches()) {
                    System.out.println("  → Línea " + match.getLineNumber() +
                            " | Posición " + match.getStartIndex() +
                            " | Texto: '" + match.getMatchedText() + "'");
                }
            }
            System.out.println("\n" + "=".repeat(60) + "\n");

            // Buscar patrón 2: "java" (minúsculas)
            System.out.println("BÚSQUEDA 2: Patrón 'java' (case sensitive)");
            System.out.println("-".repeat(60));
            SearchResultDTO result2 = controller.searchPattern(document.getId(), "java");
            System.out.println("✓ Total de coincidencias: " + result2.getTotalMatches());
            System.out.println("✓ Tiempo de búsqueda: " + result2.getSearchTimeMs() + " ms");
            if (result2.getTotalMatches() > 0) {
                System.out.println("\nCoincidencias encontradas:");
                for (PatternMatchDTO match : result2.getMatches()) {
                    System.out.println("  → Línea " + match.getLineNumber() +
                            " | Posición " + match.getStartIndex() +
                            " | Texto: '" + match.getMatchedText() + "'");
                }
            }
            System.out.println("\n" + "=".repeat(60) + "\n");

            // Buscar patrón 3: "algoritmo"
            System.out.println("BÚSQUEDA 3: Patrón 'algoritmo' (case sensitive)");
            System.out.println("-".repeat(60));
            SearchResultDTO result3 = controller.searchPattern(document.getId(), "algoritmo");
            System.out.println("✓ Total de coincidencias: " + result3.getTotalMatches());
            System.out.println("✓ Tiempo de búsqueda: " + result3.getSearchTimeMs() + " ms");
            if (result3.getTotalMatches() > 0) {
                System.out.println("\nCoincidencias encontradas:");
                for (PatternMatchDTO match : result3.getMatches()) {
                    System.out.println("  → Línea " + match.getLineNumber() +
                            " | Posición " + match.getStartIndex() +
                            " | Texto: '" + match.getMatchedText() + "'");
                }
            }
            System.out.println("\n" + "=".repeat(60) + "\n");

            // Buscar patrón 4: "KMP"
            System.out.println("BÚSQUEDA 4: Patrón 'KMP' (case sensitive)");
            System.out.println("-".repeat(60));
            SearchResultDTO result4 = controller.searchPattern(document.getId(), "KMP");
            System.out.println("✓ Total de coincidencias: " + result4.getTotalMatches());
            System.out.println("✓ Tiempo de búsqueda: " + result4.getSearchTimeMs() + " ms");
            if (result4.getTotalMatches() > 0) {
                System.out.println("\nCoincidencias encontradas:");
                for (PatternMatchDTO match : result4.getMatches()) {
                    System.out.println("  → Línea " + match.getLineNumber() +
                            " | Posición " + match.getStartIndex() +
                            " | Texto: '" + match.getMatchedText() + "'");
                }
            }
            System.out.println("\n" + "=".repeat(60) + "\n");

            // Resumen final
            System.out.println("RESUMEN DE ANÁLISIS");
            System.out.println("-".repeat(60));
            System.out.println("Archivo: " + document.getFileName());
            System.out.println("Total de búsquedas realizadas: 4");
            System.out.println("  • 'Java' encontrado: " + result1.getTotalMatches() + " veces");
            System.out.println("  • 'java' encontrado: " + result2.getTotalMatches() + " veces");
            System.out.println("  • 'algoritmo' encontrado: " + result3.getTotalMatches() + " veces");
            System.out.println("  • 'KMP' encontrado: " + result4.getTotalMatches() + " veces");
            System.out.println("\n✓ Análisis completado exitosamente");

        } catch (Exception e) {
            System.err.println("\n❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
