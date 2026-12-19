
import java.util.*;

/**
 * Find First Non-Repeating Element
 *
 * Dado um array ou string, encontre o primeiro elemento que não se repete.
 *
 * Exemplos: "abaccdeff" => 'b' (primeira ocorrência não repetida) "aabbcc" =>
 * null (todos se repetem) [1, 2, 1, 3, 2, 4] => 3 (primeira não repetida)
 */

public class FindFirstNonRepeatingElement {

    /**
     * Solução 1: Duas passadas (HashMap)
     * 
     * Abordagem:
     * 1ª passada: contar frequência de cada elemento
     * 2ª passada: encontrar o primeiro com frequência 1
     * 
     * Complexidade:
     * - Tempo: O(n) - duas passadas pela entrada
     * - Espaço: O(k) - k = elementos únicos
     * 
     * Por que duas passadas?
     * Com HashMap simples, não conseguimos saber qual foi a PRIMEIRA ocorrência
     * enquanto contamos, pois HashMap não preserva ordem de inserção.
     * 
     * @param s string de entrada
     * @return primeiro caractere não repetido, ou null se nenhum existir
     */
    public static Character findFirstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        
        // 1ª passada: contar frequências
        Map<Character, Integer> frequency = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }
        
        // 2ª passada: encontrar primeiro com frequência 1
        for (char c : s.toCharArray()) {
            if (frequency.get(c) == 1) {
                return c;
            }
        }
        
        return null; // nenhum elemento não repetido
    }

    /**
     * Solução 2: LinkedHashMap (uma passada "conceitual")
     * 
     * LinkedHashMap mantém ordem de inserção!
     * Podemos ainda fazer duas passadas, mas é mais elegante.
     * 
     * Abordagem:
     * 1ª passada: contar frequências com LinkedHashMap
     * 2ª passada: iterar mantendo ordem original
     * 
     * Complexidade: O(n) tempo, O(k) espaço (mesmo que HashMap)
     * 
     * Nota: Tecnicamente ainda são duas passadas pelo input,
     * mas LinkedHashMap garante que vamos processar na ordem correta.
     * 
     * @param s string de entrada
     * @return primeiro caractere não repetido, ou null
     */
    public static Character findFirstNonRepeatingWithLinkedHashMap(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        
        // LinkedHashMap preserva ordem de inserção
        Map<Character, Integer> frequency = new LinkedHashMap<>();
        
        for (char c : s.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }
        
        // Iterar na ordem de inserção (primeira ocorrência)
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        
        return null;
    }

    /**
     * Solução 3: Array de inteiros (se entrada é apenas a-z)
     * 
     * Usar array de 26 posições para contar.
     * Mais rápido que HashMap para alfabeto fixo.
     * 
     * Complexidade: O(n) tempo, O(1) espaço (26 chars)
     * 
     * @param s string com apenas letras minúsculas
     * @return primeiro caractere não repetido
     */
    public static Character findFirstNonRepeatingWithArray(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        
        // Array para contar a-z
        int[] count = new int[26];
        
        // 1ª passada: contar
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        // 2ª passada: encontrar primeiro
        for (char c : s.toCharArray()) {
            if (count[c - 'a'] == 1) {
                return c;
            }
        }
        
        return null;
    }

    /**
     * Solução 4: Para arrays de inteiros
     * 
     * Mesmo conceito, mas com arrays de números.
     * 
     * Complexidade: O(n) tempo, O(k) espaço (k = elementos únicos)
     * 
     * @param arr array de inteiros
     * @return primeiro inteiro não repetido, ou null
     */
    public static Integer findFirstNonRepeatingInt(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        
        // 1ª passada: contar frequências
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        
        // 2ª passada: encontrar primeiro com frequência 1
        for (int num : arr) {
            if (frequency.get(num) == 1) {
                return num;
            }
        }
        
        return null;
    }

    // ============== POR QUE NÃO DURA UMA PASSADA? ==============
    /**
     * A questão: "Por que não conseguimos fazer em uma passada mantendo ordem?"
     * 
     * Resposta: Porque precisamos saber a frequência FINAL de cada elemento,
     * mas também manter a ordem de PRIMEIRA ocorrência.
     * 
     * Comparação:
     * 
     * === Uma passada (NÃO FUNCIONA) ===
     * Ideia: conforme contamos, se vemos frequência > 1, removemos do candidato
     * 
     * Problema: Quando vemos um elemento pela primeira vez, não sabemos se
     * ele vai se repetir depois! Só ali no fim sabemos.
     * 
     * Exemplo: "abaccdeff"
     * - Vemos 'a' (freq = 1) - candidato
     * - Vemos 'b' (freq = 1) - candidato
     * - Vemos 'a' novamente (freq = 2) - 'a' não é mais candidato
     * - Vemos 'c' (freq = 1) - candidato
     * - ...
     * 
     * Neste ponto, 'b' ainda é candidato (correto!), mas isso é só porque
     * não vimos mais 'b' ainda. Se o input tivesse mais 'b' depois,
     * teríamos que "descandidatar" ele.
     * 
     * === Duas passadas (FUNCIONA) ===
     * 1ª passada: sabemos a frequência FINAL de cada um
     * 2ª passada: achamos o primeiro com frequência 1
     * 
     * Garantido que funciona!
     * 
     * === Alternativa: Conjunto de "duplicados" ===
     * Seria possível com UMA passada mantendo:
     * - Set de elementos duplicados (freq > 1)
     * - LinkedHashMap de não-duplicados
     * 
     * Quando frequência > 1, removemos de "não-duplicados"
     * Mas ainda assim, para estar 100% seguro, só ao final.
     * Tecnicamente é "uma passada", mas requer mais estruturas.
     */

    /**
     * Solução 5: LinkedHashMap otimizado (quase uma passada)
     * 
     * Mantém rastreamento de "candidatos"
     * 
     * Abordagem:
     * 1ª passada: incrementa contagem, remove de candidatos se > 1
     * Resultado direto ao final
     * 
     * Complexidade: O(n) tempo, O(k) espaço
     * 
     * @param s string de entrada
     * @return primeiro caractere não repetido
     */
    public static Character findFirstNonRepeatingOptimized(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        
        // LinkedHashMap para preservar ordem
        Map<Character, Integer> charCount = new LinkedHashMap<>();
        Set<Character> duplicates = new HashSet<>();
        
        // Única passada: contar e marcar duplicados
        for (char c : s.toCharArray()) {
            if (charCount.containsKey(c)) {
                // Já vimos antes - é duplicado
                duplicates.add(c);
            } else {
                // Primeira vez
                charCount.put(c, 1);
            }
        }
        
        // Encontrar primeiro não-duplicado (em ordem de inserção)
        for (char c : charCount.keySet()) {
            if (!duplicates.contains(c)) {
                return c;
            }
        }
        
        return null;
    }

    // ============== TESTES ==============
    public static void main(String[] args) {
        System.out.println("=== Solução com HashMap (duas passadas) ===");
        testCharString("abaccdeff", 'b');
        testCharString("aabbcc", null);
        testCharString("a", 'a');
        testCharString("abcdef", 'a');
        testCharString("aabbccdd", null);
        testCharString("zzabc", 'a');
        testCharString("", null);

        System.out.println("\n=== Solução com LinkedHashMap ===");
        System.out.println("abaccdeff: " + findFirstNonRepeatingWithLinkedHashMap("abaccdeff"));
        System.out.println("aabbcc: " + findFirstNonRepeatingWithLinkedHashMap("aabbcc"));

        System.out.println("\n=== Solução com Array [a-z] ===");
        System.out.println("abaccdeff: " + findFirstNonRepeatingWithArray("abaccdeff"));
        System.out.println("aabbcc: " + findFirstNonRepeatingWithArray("aabbcc"));

        System.out.println("\n=== Solução para Array de Inteiros ===");
        testIntArray(new int[]{1, 2, 1, 3, 2, 4}, 3);
        testIntArray(new int[]{1, 1, 1}, null);
        testIntArray(new int[]{5, 4, 3, 4, 5}, 3);
        testIntArray(new int[]{}, null);

        System.out.println("\n=== Solução Otimizada (quase uma passada) ===");
        System.out.println("abaccdeff: " + findFirstNonRepeatingOptimized("abaccdeff"));
        System.out.println("aabbcc: " + findFirstNonRepeatingOptimized("aabbcc"));
        System.out.println("a: " + findFirstNonRepeatingOptimized("a"));

        System.out.println("\n=== Casos Especiais ===");
        testSpecialCases();

        System.out.println("\n=== Performance Comparison ===");
        comparePerformance();
    }

    private static void testCharString(String input, Character expected) {
        Character result = findFirstNonRepeatingChar(input);
        String status = (result == null && expected == null) || 
                       (result != null && result.equals(expected)) ? "✓" : "✗";
        System.out.println(status + " \"" + input + "\" => " + result + 
                         " (esperado: " + expected + ")");
    }

    private static void testIntArray(int[] input, Integer expected) {
        Integer result = findFirstNonRepeatingInt(input);
        String status = (result == null && expected == null) || 
                       (result != null && result.equals(expected)) ? "✓" : "✗";
        System.out.println(status + " " + Arrays.toString(input) + " => " + result + 
                         " (esperado: " + expected + ")");
    }

    private static void testSpecialCases() {
        System.out.println("Uma letra:");
        System.out.println("  'a': " + findFirstNonRepeatingChar("a"));
        System.out.println("  'aaa': " + findFirstNonRepeatingChar("aaa"));

        System.out.println("Todos únicos:");
        System.out.println("  'abcdef': " + findFirstNonRepeatingChar("abcdef"));

        System.out.println("Único no final:");
        System.out.println("  'aabbcc d': " + findFirstNonRepeatingChar("aabbcc d"));

        System.out.println("Com números:");
        System.out.println("  '1122334': " + findFirstNonRepeatingChar("1122334"));

        System.out.println("Com espaços:");
        System.out.println("  'a a b b c': " + findFirstNonRepeatingChar("a a b b c"));
    }

    private static void comparePerformance() {
        // Gerar string grande
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5000; i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                sb.append(c);
                if (i < 4999) sb.append(c); // duplicar exceto o último
            }
        }
        String largString = sb.toString();

        System.out.println("String com " + largString.length() + " caracteres (múltiplos de 'a'-'z'):");

        long start, time1, time2, time3;

        // Warm up
        for (int i = 0; i < 1000; i++) {
            findFirstNonRepeatingChar(largString);
        }

        // HashMap
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            findFirstNonRepeatingChar(largString);
        }
        time1 = System.nanoTime() - start;

        // LinkedHashMap
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            findFirstNonRepeatingWithLinkedHashMap(largString);
        }
        time2 = System.nanoTime() - start;

        // Array
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            findFirstNonRepeatingWithArray(largString.substring(0, 26000)); // apenas a-z
        }
        time3 = System.nanoTime() - start;

        System.out.println("1.000 iterações:");
        System.out.println("HashMap:         " + (time1 / 1_000_000.0) + "ms");
        System.out.println("LinkedHashMap:   " + (time2 / 1_000_000.0) + "ms");
        System.out.println("Array [a-z]:     " + (time3 / 1_000_000.0) + "ms");
    }
}
