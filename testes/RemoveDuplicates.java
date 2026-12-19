
import java.util.*;

/**
 * Remove Duplicates from Integer Array
 *
 * Dado um array de inteiros, remove os elementos duplicados preservando a ordem
 * original e retorna o novo array.
 *
 * Exemplos: Entrada: [1, 2, 2, 3, 1] Saída: [1, 2, 3]
 */
public class RemoveDuplicates {

    /**
     * Solução com Set - Preserva ordem original
     *
     * Complexidade: - Tempo: O(n) - uma única passada pelo array - Espaço: O(n)
     * - no pior caso, todos os elementos são únicos
     *
     * @param arr array de inteiros com possíveis duplicados
     * @return novo array sem duplicados, preservando ordem original
     */
    public static int[] removeDuplicatesWithSet(int[] arr) {
        // LinkedHashSet preserva a ordem de inserção
        Set<Integer> seen = new LinkedHashSet<>();

        for (int num : arr) {
            seen.add(num);
        }

        // Converte Set de volta para array
        int[] result = new int[seen.size()];
        int index = 0;
        for (int num : seen) {
            result[index++] = num;
        }

        return result;
    }

    /**
     * Solução com Stream (Java 8+) - Mais concisa
     *
     * Complexidade: O(n) tempo, O(n) espaço
     *
     * @param arr array de inteiros com possíveis duplicados
     * @return novo array sem duplicados
     */
    public static int[] removeDuplicatesWithStream(int[] arr) {
        return Arrays.stream(arr)
                .distinct()
                .toArray();
    }

    /**
     * Solução In-Place (para array ORDENADO)
     *
     * Se o array estava já ordenado, é possível fazer in-place mantendo espaço
     * O(1) adicional.
     *
     * Complexidade: - Tempo: O(n) - Espaço: O(1) - apenas índices auxiliares
     *
     * @param arr array ORDENADO de inteiros
     * @return tamanho do novo array sem duplicados os primeiros 'size'
     * elementos são únicos
     */
    public static int removeDuplicatesInPlace(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int writeIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            // Se encontrar um elemento diferente do anterior
            if (arr[i] != arr[writeIndex]) {
                writeIndex++;
                arr[writeIndex] = arr[i];
            }
        }

        return writeIndex + 1;
    }

    // ============== TESTES ==============
    public static void main(String[] args) {
        int[] test1 = {1, 2, 2, 3, 1};
        int[] test2 = {1, 1, 1, 1};
        int[] test3 = {1, 2, 3, 4, 5};
        int[] test4 = {};
        int[] test5 = {5, 4, 3, 2, 1};

        System.out.println("=== Solução com Set (preserva ordem) ===");
        printTest("Test 1", test1, removeDuplicatesWithSet(test1));
        printTest("Test 2", test2, removeDuplicatesWithSet(test2));
        printTest("Test 3", test3, removeDuplicatesWithSet(test3));
        printTest("Test 4", test4, removeDuplicatesWithSet(test4));
        printTest("Test 5", test5, removeDuplicatesWithSet(test5));

        System.out.println("\n=== Solução com Stream ===");
        printTest("Test 1", test1, removeDuplicatesWithStream(test1));
        printTest("Test 2", test2, removeDuplicatesWithStream(test2));

        System.out.println("\n=== Solução In-Place (requer array ORDENADO) ===");
        int[] testOrdered1 = {1, 1, 2, 2, 3};
        int[] testOrdered2 = {1, 1, 1, 2, 2, 3, 3, 3};
        int size1 = removeDuplicatesInPlace(testOrdered1);
        int size2 = removeDuplicatesInPlace(testOrdered2);

        System.out.print("Test [1, 1, 2, 2, 3] => ");
        printArrayUpToSize(testOrdered1, size1);
        System.out.print("Test [1, 1, 1, 2, 2, 3, 3, 3] => ");
        printArrayUpToSize(testOrdered2, size2);
    }

    private static void printTest(String testName, int[] input, int[] output) {
        System.out.print(testName + ": ");
        System.out.print("Input: " + Arrays.toString(input) + " => ");
        System.out.println("Output: " + Arrays.toString(output));
    }

    private static void printArrayUpToSize(int[] arr, int size) {
        int[] result = Arrays.copyOf(arr, size);
        System.out.println(Arrays.toString(result) + " (size: " + size + ")");
    }
}


