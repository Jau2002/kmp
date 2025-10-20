package service;

import java.util.ArrayList;
import java.util.List;

public class KMPAlgorithmService {
    /**
     * Construye el array LPS (Longest Proper Prefix which is also Suffix)
     */
    private int[] constructLps(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        lps[0] = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    /**
     * Busca todas las ocurrencias del patrón en el texto usando KMP
     * SIEMPRE case sensitive
     */
    public List<Integer> search(String pattern, String text) {
        if (pattern == null || pattern.isEmpty() || text == null) {
            return new ArrayList<>();
        }

        int n = text.length();
        int m = pattern.length();
        int[] lps = constructLps(pattern);
        List<Integer> result = new ArrayList<>();

        int i = 0; // índice para text
        int j = 0; // índice para pattern

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                if (j == m) {
                    result.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }

    /**
     * Calcula el número de línea dado un índice en el texto
     */
    public int getLineNumber(String text, int index) {
        if (text == null || index < 0 || index >= text.length()) {
            return 0;
        }

        int lineNumber = 1;
        for (int i = 0; i < index; i++) {
            if (text.charAt(i) == '\n') {
                lineNumber++;
            }
        }
        return lineNumber;
    }
}
