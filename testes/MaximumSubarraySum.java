
import java.util.*;

/**
 * Maximum Subarray Sum (Simplified Kadane's Algorithm)
 *
 * Dado um array de inteiros, encontre a maior soma de qualquer subarray
 * contínuo.
 *
 * Exemplos: [-2, 1, -3, 4, -1, 2, 1, -5, 4] => 6 (subarray [4, -1, 2, 1]) [-2,
 * -1, -3] => -1 (subarray [-1], o menor negativo) [1, 2, 3, 4] => 10 (subarray
 * [1, 2, 3, 4], todo o array)
 */
public class MaximumSubarraySum {

    /**
     * Solução 1: Força Bruta (Nested Loops)
     *
     * Abordagem: - Para cada índice i (início do subarray) - Para cada índice j
     * >= i (fim do subarray) - Calcular soma do subarray [i..j] - Manter máximo
     * encontrado
     *
     * Complexidade: - Tempo: O(n²) - loops aninhados - Espaço: O(1) - apenas
     * variáveis
     *
     * Problema: Muito lenta para arrays grandes 1.000 elementos => 1.000.000
     * operações 100.000 elementos => 10 bilhões de operações
     *
     * @param arr array de inteiros
     * @return maior soma de um subarray contínuo
     */
    public static int maxSubarraySumBruteForce(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int maxSum = Integer.MIN_VALUE;

        // Para cada começocomeno
        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;

            // Para cada final
            for (int j = i; j < arr.length; j++) {
                currentSum += arr[j];
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }

    /**
     * Solução 2: Kadane's Algorithm (Programação Dinâmica)
     *
     * Ideia principal: Subarrays ótimos têm propriedade de otimalidade. Se
     * sabemos a melhor soma terminando em posição i, a melhor terminando em i+1
     * é: max(arr[i+1], maxEndingHere + arr[i+1])
     *
     * Ou seja: estender subarray anterior ou começar novo?
     *
     * Abordagem: 1. maxEndingHere = maior soma terminando na posição atual 2.
     * maxSoFar = melhor soma vista até agora (global) 3. A cada elemento: -
     * Decidir: estender ou reiniciar? - Atualizar máximo global
     *
     * Complexidade: - Tempo: O(n) - UMA ÚNICA PASSADA! - Espaço: O(1) - apenas
     * variáveis
     *
     * Impacto: Para 100.000 elementos: - Brute Force: ~10 bilhões de operações
     * - Kadane: ~100.000 operações Diferença: 100.000x mais rápido!
     *
     * @param arr array de inteiros
     * @return maior soma de um subarray contínuo
     */
    public static int maxSubarraySumKadane(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int maxEndingHere = arr[0];  // Melhor soma terminando aqui
        int maxSoFar = arr[0];       // Melhor soma até agora (global)

        // Começar do segundo elemento
        for (int i = 1; i < arr.length; i++) {
            // Decisão: estender o subarray anterior ou começar novo?
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);

            // Atualizar melhor encontrada
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }

    /**
     * Solução 3: Kadane com rastreamento do subarray
     *
     * Igual ao Kadane, mas também retorna qual é o subarray que produz a máxima
     * soma.
     *
     * Isso é importante para entrevistas! "Qual é o subarray?" é pergunta comum
     * de follow-up.
     *
     * Complexidade: O(n) tempo, O(1) espaço extra
     *
     * @param arr array de inteiros
     * @return resultado contendo soma máxima e índices do subarray
     */
    public static SubarrayResult maxSubarraySumWithIndices(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        int maxSum = arr[0];
        int maxStart = 0;
        int maxEnd = 0;

        int currentSum = arr[0];
        int tempStart = 0; // Início do subarray atual

        for (int i = 1; i < arr.length; i++) {
            // Se começar novo subarray é melhor
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i; // Novo início
            } else {
                currentSum += arr[i];
            }

            // Atualizar máximo global
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxStart = tempStart;
                maxEnd = i;
            }
        }

        return new SubarrayResult(maxSum, maxStart, maxEnd, arr);
    }

    /**
     * Classe auxiliar para retornar subarray e sua soma
     */
    static class SubarrayResult {

        int sum;
        int startIndex;
        int endIndex;
        int[] subarray;

        SubarrayResult(int sum, int start, int end, int[] arr) {
            this.sum = sum;
            this.startIndex = start;
            this.endIndex = end;
            this.subarray = Arrays.copyOfRange(arr, start, end + 1);
        }

        @Override
        public String toString() {
            return "Soma: " + sum + " | Índices: [" + startIndex + ".." + endIndex
                    + "] | Subarray: " + Arrays.toString(subarray);
        }
    }

    /**
     * Variação: Máximo produto de subarray
     *
     * Similar ao máximo soma, mas com um twist: números negativos podem
     * transformar min em max!
     *
     * Exemplo: [-2, 3, -4] Se tivermos min = -24, próximo -5 => -24 * -5 = 120!
     *
     * Por isso precisamos rastrear MAX e MIN simultâneamente.
     *
     * Complexidade: O(n) tempo, O(1) espaço
     *
     * @param arr array de inteiros
     * @return maior produto de um subarray contínuo
     */
    public static int maxProductSubarray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int maxProduct = arr[0];
        int minProduct = arr[0]; // Rastrear mínimo (pode virar máximo com negativo)
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            // Se encontrar número negativo, min pode virar max
            int tempMax = maxProduct;
            maxProduct = Math.max(Math.max(arr[i], arr[i] * maxProduct), arr[i] * minProduct);
            minProduct = Math.min(Math.min(arr[i], arr[i] * tempMax), arr[i] * minProduct);

            result = Math.max(result, maxProduct);
        }

        return result;
    }

    // ============== ANÁLISE VISUAL DO KADANE ==============
    /**
     * Exemplo passo-a-passo: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
     *
     * i=0: arr[0]=-2 maxEndingHere = -2 maxSoFar = -2
     *
     * i=1: arr[1]=1 maxEndingHere = max(1, -2+1) = max(1, -1) = 1 maxSoFar =
     * max(-2, 1) = 1
     *
     * i=2: arr[2]=-3 maxEndingHere = max(-3, 1-3) = max(-3, -2) = -2 maxSoFar =
     * 1
     *
     * i=3: arr[3]=4 maxEndingHere = max(4, -2+4) = max(4, 2) = 4 maxSoFar = 4
     *
     * i=4: arr[4]=-1 maxEndingHere = max(-1, 4-1) = max(-1, 3) = 3 maxSoFar = 4
     *
     * i=5: arr[5]=2 maxEndingHere = max(2, 3+2) = max(2, 5) = 5 maxSoFar = 5
     *
     * i=6: arr[6]=1 maxEndingHere = max(1, 5+1) = max(1, 6) = 6 ← MÁXIMO!
     * maxSoFar = 6
     *
     * i=7: arr[7]=-5 maxEndingHere = max(-5, 6-5) = max(-5, 1) = 1 maxSoFar = 6
     *
     * i=8: arr[8]=4 maxEndingHere = max(4, 1+4) = max(4, 5) = 5 maxSoFar = 6
     *
     * RESULTADO: 6 (subarray [4, -1, 2, 1])
     */
    // ============== TESTES ==============
    public static void main(String[] args) {
        int[] test1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int[] test2 = {-2, -1, -3};
        int[] test3 = {1, 2, 3, 4};
        int[] test4 = {5, -3, 5};
        int[] test5 = {-1, -2, -3, -4};
        int[] test6 = {0, 0, -1, 0, 0};

        System.out.println("=== Solução Brute Force (O(n²)) ===");
        testBothSolutions(test1, true);
        testBothSolutions(test2, true);
        testBothSolutions(test3, true);

        System.out.println("\n=== Solução Kadane (O(n)) ===");
        testBothSolutions(test4, false);
        testBothSolutions(test5, false);
        testBothSolutions(test6, false);

        System.out.println("\n=== Kadane com Índices (qual é o subarray?) ===");
        testWithIndices(test1);
        testWithIndices(test2);
        testWithIndices(test3);
        testWithIndices(test4);

        System.out.println("\n=== Máximo Produto de Subarray ===");
        testMaxProduct(new int[]{2, 3, -2, 4}, 6);
        testMaxProduct(new int[]{0, 2}, 2);
        testMaxProduct(new int[]{-2}, -2);
        testMaxProduct(new int[]{-2, 3, -4}, 24);
        testMaxProduct(new int[]{2, -5, -2, -4, 3}, 24);

        System.out.println("\n=== Performance Comparison ===");
        comparePerformance();

        System.out.println("\n=== Casos Extremos ===");
        testExtremeCases();
    }

    private static void testBothSolutions(int[] arr, boolean testBruteForce) {
        System.out.print("Array: " + Arrays.toString(arr));

        if (testBruteForce) {
            int bruteResult = maxSubarraySumBruteForce(arr);
            System.out.print(" | Brute Force: " + bruteResult);
        }

        int kadaneResult = maxSubarraySumKadane(arr);
        System.out.println(" | Kadane: " + kadaneResult);
    }

    private static void testWithIndices(int[] arr) {
        SubarrayResult result = maxSubarraySumWithIndices(arr);
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("  => " + result);
    }

    private static void testMaxProduct(int[] arr, int expected) {
        int result = maxProductSubarray(arr);
        String status = result == expected ? "✓" : "✗";
        System.out.println(status + " " + Arrays.toString(arr) + " => " + result
                + " (esperado: " + expected + ")");
    }

    private static void comparePerformance() {
        int[] sizes = {1000, 5000, 10000, 50000};

        for (int size : sizes) {
            int[] arr = generateRandomArray(size);

            long start, time1, time2;

            // Brute Force (apenas para arrays pequenos)
            if (size <= 5000) {
                start = System.nanoTime();
                maxSubarraySumBruteForce(arr);
                time1 = System.nanoTime() - start;

                start = System.nanoTime();
                maxSubarraySumKadane(arr);
                time2 = System.nanoTime() - start;

                double ratio = (double) time1 / time2;
                System.out.printf("Array %d elementos: Brute Force: %.2fms, Kadane: %.2fms (%.0fx mais rápido)%n",
                        size, time1 / 1_000_000.0, time2 / 1_000_000.0, ratio);
            } else {
                // Para arrays grandes, só Kadane
                start = System.nanoTime();
                maxSubarraySumKadane(arr);
                time2 = System.nanoTime() - start;

                System.out.printf("Array %d elementos: Kadane: %.2fms (Brute Force é muito lento)%n",
                        size, time2 / 1_000_000.0);
            }
        }
    }

    private static void testExtremeCases() {
        System.out.println("Array vazio: " + maxSubarraySumKadane(new int[]{}));
        System.out.println("Um elemento [5]: " + maxSubarraySumKadane(new int[]{5}));
        System.out.println("Um elemento [-5]: " + maxSubarraySumKadane(new int[]{-5}));
        System.out.println("Tudo zero [0, 0, 0]: " + maxSubarraySumKadane(new int[]{0, 0, 0}));
        System.out.println("Alternando [1, -1, 1, -1]: "
                + maxSubarraySumKadane(new int[]{1, -1, 1, -1}));
    }

    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random(42);
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(201) - 100; // -100 a 100
        }
        return arr;
    }
}
