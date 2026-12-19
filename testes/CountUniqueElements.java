
import java.util.*;

/**
 * Count Unique Elements in Array
 *
 * Dado um array de inteiros, retorna quantos valores distintos existem.
 *
 * Exemplos: Entrada: [1, 2, 2, 3, 1] Saída: 3 (elementos únicos: 1, 2, 3)
 */

public class CountUniqueElements {

    /**
     * Solução com Set
     * 
     * Complexidade:
     * - Tempo: O(n) - iteramos uma vez pelo array
     *   * Inserção no HashSet: O(1) em média (hash function + inserção)
     *   * No pior caso: O(n) se houver muitas colisões de hash
     * - Espaço: O(k) onde k = número de elementos únicos (máximo n)
     * 
     * Como funcionam as inserções no HashSet:
     * 1. Calcula hash do elemento: hashCode()
     * 2. Usa o hash para encontrar o bucket na tabela
     * 3. Verifica se o elemento já existe (equals())
     * 4. Se não existe, adiciona ao bucket
     * 
     * @param arr array de inteiros
     * @return quantidade de valores distintos
     */
    public static int countUniqueWithSet(int[] arr) {
        Set<Integer> uniqueElements = new HashSet<>();
        
        for (int num : arr) {
            uniqueElements.add(num);
        }
        
        return uniqueElements.size();
    }

    /**
     * Solução com Stream (Java 8+) - Mais funcional
     * 
     * Complexidade: O(n) tempo, O(k) espaço (k = únicos)
     * 
     * @param arr array de inteiros
     * @return quantidade de valores distintos
     */
    public static int countUniqueWithStream(int[] arr) {
        return (int) Arrays.stream(arr)
                .distinct()
                .count();
    }

    /**
     * Solução com LinkedHashSet - Preserva ordem de inserção
     * 
     * Mesma complexidade que HashSet, mas mantém ordem
     * Útil se precisarmos saber qual foi o primeiro elemento único
     * 
     * Complexidade: O(n) tempo, O(k) espaço
     * 
     * @param arr array de inteiros
     * @return quantidade de valores distintos
     */
    public static int countUniqueWithLinkedHashSet(int[] arr) {
        Set<Integer> uniqueElements = new LinkedHashSet<>();
        
        for (int num : arr) {
            uniqueElements.add(num);
        }
        
        return uniqueElements.size();
    }

    /**
     * Alternativa: Contar com frequência (útil para entrevistas)
     * 
     * HashMap permite contar quantas vezes cada elemento aparece
     * Depois retorna o número de chaves (elementos únicos)
     * 
     * Complexidade: O(n) tempo, O(k) espaço
     * 
     * @param arr array de inteiros
     * @return quantidade de valores distintos
     */
    public static int countUniqueWithFrequency(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        
        return frequency.size(); // número de chaves = elementos únicos
    }

    /**
     * Alternativa: Usar a informação de frequência
     * 
     * Retorna um mapa com: elemento -> frequência
     * Útil se precisar mais detalhes além da contagem
     * 
     * Complexidade: O(n) tempo, O(k) espaço
     * 
     * @param arr array de inteiros
     * @return mapa com frequência de cada elemento
     */
    public static Map<Integer, Integer> getElementFrequency(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        
        return frequency;
    }

    // ============== EXPLICAÇÃO VISUAL DE HASH ==============
    /**
     * Demonstra como HashSet funciona internamente:
     * 
     * HashSet usa uma tabela hash com buckets
     * 
     * Exemplo: inserir [5, 15, 25, 10, 5]
     * 
     * 1. Inserir 5:
     *    - hash(5) % tableSize = bucket 5
     *    - bucket[5] = [5]
     * 
     * 2. Inserir 15:
     *    - hash(15) % tableSize = bucket 15
     *    - bucket[15] = [15]
     * 
     * 3. Inserir 25:
     *    - hash(25) % tableSize = bucket 25
     *    - bucket[25] = [25]
     * 
     * 4. Inserir 10:
     *    - hash(10) % tableSize = bucket 10
     *    - bucket[10] = [10]
     * 
     * 5. Inserir 5 (novamente):
     *    - hash(5) % tableSize = bucket 5
     *    - 5 JÁ existe em bucket[5]
     *    - Não adiciona (set já contém)
     * 
     * Resultado: Set contém [5, 15, 25, 10] => 4 elementos únicos
     * Tempo médio: O(1) por inserção
     */

    // ============== TESTES ==============
    public static void main(String[] args) {
        int[] test1 = {1, 2, 2, 3, 1};           // Esperado: 3
        int[] test2 = {1, 1, 1, 1};              // Esperado: 1
        int[] test3 = {1, 2, 3, 4, 5};           // Esperado: 5
        int[] test4 = {};                         // Esperado: 0
        int[] test5 = {5, 4, 3, 2, 1, 5, 4};     // Esperado: 5
        int[] test6 = {100, 200, 100, 300, 200, 100}; // Esperado: 3

        System.out.println("=== Solução com HashSet ===");
        runTests(test1, test2, test3, test4, test5, test6);

        System.out.println("\n=== Solução com LinkedHashSet ===");
        System.out.println("Test 1 [1, 2, 2, 3, 1]: " + countUniqueWithLinkedHashSet(test1));
        System.out.println("Test 5 [5, 4, 3, 2, 1, 5, 4]: " + countUniqueWithLinkedHashSet(test5));

        System.out.println("\n=== Solução com Stream ===");
        System.out.println("Test 1 [1, 2, 2, 3, 1]: " + countUniqueWithStream(test1));
        System.out.println("Test 2 [1, 1, 1, 1]: " + countUniqueWithStream(test2));

        System.out.println("\n=== Com Frequência (mais informações) ===");
        Map<Integer, Integer> freq1 = getElementFrequency(test1);
        Map<Integer, Integer> freq6 = getElementFrequency(test6);
        System.out.println("Test 1 [1, 2, 2, 3, 1]: " + freq1.size() + " únicos");
        System.out.println("  Frequência: " + freq1);
        System.out.println("Test 6 [100, 200, 100, 300, 200, 100]: " + freq6.size() + " únicos");
        System.out.println("  Frequência: " + freq6);

        System.out.println("\n=== Comparação de Performance ===");
        int[] largeArray = generateLargeArray(100000);
        
        long start = System.nanoTime();
        int result1 = countUniqueWithSet(largeArray);
        long time1 = System.nanoTime() - start;
        
        start = System.nanoTime();
        int result2 = countUniqueWithStream(largeArray);
        long time2 = System.nanoTime() - start;
        
        System.out.println("Array com 100.000 elementos:");
        System.out.println("HashSet: " + result1 + " únicos - Tempo: " + (time1 / 1_000_000.0) + "ms");
        System.out.println("Stream:  " + result2 + " únicos - Tempo: " + (time2 / 1_000_000.0) + "ms");
    }

    private static void runTests(int[]... tests) {
        int testNum = 1;
        for (int[] test : tests) {
            int result = countUniqueWithSet(test);
            System.out.println("Test " + testNum + " " + Arrays.toString(test) + 
                             " => " + result + " elementos únicos");
            testNum++;
        }
    }

    private static int[] generateLargeArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random(42); // seed para reprodutibilidade
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(size / 2); // múltiplos duplicados
        }
        return arr;
    }
}
