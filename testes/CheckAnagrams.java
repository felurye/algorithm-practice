
import java.util.*;

/**
 * Check Anagrams
 *
 * Dadas duas strings, determine se uma é anagrama da outra (mesmos caracteres
 * com mesma contagem, ordem diferente).
 *
 * Exemplos: "listen" e "silent" => true "hello" e "world" => false "abc" e
 * "bca" => true
 */
public class CheckAnagrams {

    /**
     * Solução 1: HashMap com contagem de caracteres
     *
     * Abordagem: 1. Contar frequência de cada caractere em ambas strings 2.
     * Comparar os mapas de frequência
     *
     * Complexidade: - Tempo: O(n + m) - n e m são os tamanhos das strings -
     * Espaço: O(k) - k = número de caracteres únicos (máximo 26 para alfabeto)
     *
     * @param s1 primeira string
     * @param s2 segunda string
     * @return true se s1 é anagrama de s2
     */
    public static boolean isAnagramWithMap(String s1, String s2) {
        // Se têm tamanhos diferentes, não são anagramas
        if (s1.length() != s2.length()) {
            return false;
        }

        Map<Character, Integer> freq1 = getCharacterFrequency(s1);
        Map<Character, Integer> freq2 = getCharacterFrequency(s2);

        return freq1.equals(freq2);
    }

    /**
     * Solução 2: Ordenar caracteres e comparar strings
     *
     * Abordagem: 1. Converter strings em arrays de char 2. Ordená-los
     * (lexicograficamente) 3. Comparar os arrays ordenados
     *
     * Complexidade: - Tempo: O(n log n) - pelo algoritmo de sort - Espaço: O(n)
     * - para os arrays de char
     *
     * @param s1 primeira string
     * @param s2 segunda string
     * @return true se s1 é anagrama de s2
     */
    public static boolean isAnagramWithSort(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    /**
     * Solução 3: Uma única HashMap contando incrementos/decrementos
     *
     * Abordagem: 1. Incrementar contagem para caracteres da primeira string 2.
     * Decrementar contagem para caracteres da segunda string 3. Se é anagrama,
     * todos os valores devem ser 0
     *
     * Complexidade: O(n) tempo, O(k) espaço
     *
     * @param s1 primeira string
     * @param s2 segunda string
     * @return true se s1 é anagrama de s2
     */
    public static boolean isAnagramWithSingleMap(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        Map<Character, Integer> charCount = new HashMap<>();

        // Incrementar para primeira string
        for (char c : s1.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        // Decrementar para segunda string
        for (char c : s2.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) - 1);
        }

        // Todos os valores devem ser 0
        for (int count : charCount.values()) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Solução 4: Ignorando espaços e case-insensitive
     *
     * Útil quando o entrevistador muda o enunciado: "ignore maiúsculas e
     * espaços"
     *
     * Complexidade: O(n) tempo, O(k) espaço
     *
     * @param s1 primeira string
     * @param s2 segunda string
     * @return true se s1 é anagrama de s2 (ignorando espaços e case)
     */
    public static boolean isAnagramIgnoringSpacesAndCase(String s1, String s2) {
        String cleaned1 = s1.toLowerCase().replaceAll("\\s", "");
        String cleaned2 = s2.toLowerCase().replaceAll("\\s", "");

        return isAnagramWithMap(cleaned1, cleaned2);
    }

    /**
     * Solução 5: Array para contagem (otimizado para alfabeto)
     *
     * Para problemas restritos a letras do alfabeto (a-z) pode usar array ao
     * invés de HashMap.
     *
     * Complexidade: - Tempo: O(n) - mais rápido que HashMap em prática -
     * Espaço: O(1) - sempre 26 caracteres
     *
     * @param s1 primeira string (apenas minúsculas a-z)
     * @param s2 segunda string (apenas minúsculas a-z)
     * @return true se s1 é anagrama de s2
     */
    public static boolean isAnagramWithArray(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        // Converter para minúsculas
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        int[] charCount = new int[26]; // a-z

        for (int i = 0; i < s1.length(); i++) {
            // Incrementar para s1, decrementar para s2
            charCount[s1.charAt(i) - 'a']++;
            charCount[s2.charAt(i) - 'a']--;
        }

        // Verificar se todos são 0
        for (int count : charCount) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Utilitário: obter mapa de frequência de caracteres
     *
     * @param s string para análise
     * @return mapa com frequência de cada caractere
     */
    private static Map<Character, Integer> getCharacterFrequency(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        return freq;
    }

    // ============== COMPARAÇÃO DE ABORDAGENS ==============
    /**
     * Resumo das abordagens:
     *
     * 1. HashMap duplo (isAnagramWithMap) 👍 Claro, intuitivo, fácil de
     * entender 👍 O(n) - ótima complexidade 👎 Usa mais memória (duas HashMaps)
     * Melhor para: Caso geral, entrevista
     *
     * 2. Sorting (isAnagramWithSort) 👍 Simples de implementar 👎 O(n log n) -
     * mais lento Melhor para: Verificações rápidas, problemas pequenos
     *
     * 3. HashMap único (isAnagramWithSingleMap) 👍 Usa menos memória (uma
     * HashMap) 👍 O(n) eficiente 👎 Um pouco mais complexo Melhor para:
     * Otimização de memória
     *
     * 4. Array [a-z] (isAnagramWithArray) 👍 Mais rápido em prática (sem hash)
     * 👍 O(1) espaço para alfabeto fixo 👎 Só funciona com letras garantidas
     * Melhor para: Strings com apenas letras
     */
    // ============== TESTES ==============
    public static void main(String[] args) {
        System.out.println("=== Teste: Solução com HashMap ===");
        testAnagram("listen", "silent", true);
        testAnagram("hello", "world", false);
        testAnagram("abc", "bca", true);
        testAnagram("a", "a", true);
        testAnagram("ab", "ba", true);
        testAnagram("abc", "def", false);
        testAnagram("", "", true);
        testAnagram("a", "b", false);

        System.out.println("\n=== Teste: Solução com Sort ===");
        System.out.println("listen/silent: " + isAnagramWithSort("listen", "silent"));
        System.out.println("hello/world: " + isAnagramWithSort("hello", "world"));

        System.out.println("\n=== Teste: Solução com Single Map ===");
        System.out.println("listen/silent: " + isAnagramWithSingleMap("listen", "silent"));
        System.out.println("hello/world: " + isAnagramWithSingleMap("hello", "world"));

        System.out.println("\n=== Teste: Ignorando Espaços e Case ===");
        System.out.println("'Listen' / 'Silent': "
                + isAnagramIgnoringSpacesAndCase("Listen", "Silent"));
        System.out.println("'a b c' / 'c b a': "
                + isAnagramIgnoringSpacesAndCase("a b c", "c b a"));
        System.out.println("'The Eyes' / 'They see': "
                + isAnagramIgnoringSpacesAndCase("The Eyes", "They see"));

        System.out.println("\n=== Teste: Array [a-z] ===");
        System.out.println("listen/silent: " + isAnagramWithArray("listen", "silent"));
        System.out.println("hello/world: " + isAnagramWithArray("hello", "world"));

        System.out.println("\n=== Casos Especiais ===");
        testSpecialCases();

        System.out.println("\n=== Performance Comparison ===");
        comparePerformance();
    }

    private static void testAnagram(String s1, String s2, boolean expected) {
        boolean result = isAnagramWithMap(s1, s2);
        String status = result == expected ? "✓" : "✗";
        System.out.println(status + " \"" + s1 + "\" e \"" + s2 + "\" => "
                + result + " (esperado: " + expected + ")");
    }

    private static void testSpecialCases() {
        System.out.println("Maiúsculas diferentes:");
        System.out.println("  'Listen' / 'silent': " + isAnagramWithMap("Listen", "silent"));
        System.out.println("  'LISTEN' / 'SILENT': " + isAnagramWithMap("LISTEN", "SILENT"));

        System.out.println("Com espaços:");
        System.out.println("  'a b c' / 'abc': " + isAnagramWithMap("a b c", "abc"));
        System.out.println("  'a b c' / 'c b a' (com espaços ignorados): "
                + isAnagramIgnoringSpacesAndCase("a b c", "c b a"));

        System.out.println("Strings vazias:");
        System.out.println("  '' / '': " + isAnagramWithMap("", ""));

        System.out.println("Tamanhos diferentes:");
        System.out.println("  'abc' / 'ab': " + isAnagramWithMap("abc", "ab"));

        System.out.println("Números (se permitidos):");
        System.out.println("  '123' / '321': " + isAnagramWithMap("123", "321"));
    }

    private static void comparePerformance() {
        String s1 = "abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz";
        String s2 = "zyxwvutsrqponmlkjihgfedcbazyxwvutsrqponmlkjihgfedcba";

        long start, time1, time2, time3;

        // Warm up
        for (int i = 0; i < 100000; i++) {
            isAnagramWithMap(s1, s2);
        }

        // Teste HashMap
        start = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            isAnagramWithMap(s1, s2);
        }
        time1 = System.nanoTime() - start;

        // Teste Sort
        start = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            isAnagramWithSort(s1, s2);
        }
        time2 = System.nanoTime() - start;

        // Teste Array
        start = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            isAnagramWithArray(s1.toLowerCase(), s2.toLowerCase());
        }
        time3 = System.nanoTime() - start;

        System.out.println("100.000 iterações com strings de 52 chars:");
        System.out.println("HashMap: " + (time1 / 1_000_000.0) + "ms");
        System.out.println("Sort:    " + (time2 / 1_000_000.0) + "ms");
        System.out.println("Array:   " + (time3 / 1_000_000.0) + "ms");
    }
}
