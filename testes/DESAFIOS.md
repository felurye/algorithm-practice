# Desafios de Programação - Testes

Guia completo dos desafios implementados em Java para praticar estruturas de dados e algoritmos.

## 1. Remover Duplicados de um Array

**Arquivo:** `RemoveDuplicates.java`

### Problema

Dado um array de inteiros, remova os elementos duplicados preservando a ordem original e retorne o novo array.

**Entrada:** `[1, 2, 2, 3, 1]`  
**Saída:** `[1, 2, 3]`

### Abordagens Implementadas

#### 1.1 Solução com LinkedHashSet (Recomendada)

```java
public static int[] removeDuplicatesWithSet(int[] arr) {
    Set<Integer> seen = new LinkedHashSet<>();
    for (int num : arr) {
        seen.add(num);
    }
    int[] result = new int[seen.size()];
    int index = 0;
    for (int num : seen) {
        result[index++] = num;
    }
    return result;
}
```

**Complexidade:**

- Tempo: O(n) - uma única passada pelo array
- Espaço: O(n) - no pior caso, todos os elementos são únicos

**Por que LinkedHashSet?**

- `HashSet` não preserva ordem
- `LinkedHashSet` mantém ordem de inserção (FIFO)
- Perfect para este problema!

#### 1.2 Solução com Stream (Java 8+)

```java
public static int[] removeDuplicatesWithStream(int[] arr) {
    return Arrays.stream(arr)
            .distinct()
            .toArray();
}
```

**Vantagens:** Código mais conciso  
**Desvantagem:** Pode ser um pouco mais lento por overhead funcional

#### 1.3 Solução In-Place (Para Array Ordenado)

```java
public static int removeDuplicatesInPlace(int[] arr) {
    if (arr == null || arr.length == 0) return 0;
    int writeIndex = 0;
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] != arr[writeIndex]) {
            writeIndex++;
            arr[writeIndex] = arr[i];
        }
    }
    return writeIndex + 1;
}
```

**Complexidade:**

- Tempo: O(n)
- Espaço: O(1) - apenas índices auxiliares
- **Restrição:** Array DEVE estar ordenado!

**Use case:** Quando espaço é crítico e array está ordenado

### Pontos de Discussão em Entrevista

- ❓ "E se o array tivesse que estar ordenado depois?"
  - Resposta: Usar `Arrays.sort()` depois (O(n log n)) ou usar in-place initially
- ❓ "Como preservar ordem de primeira ocorrência?"
  - Resposta: LinkedHashSet faz isso naturalmente
- ❓ "E se fosse um stream infinito?"
  - Resposta: Usar Set com limite de memória ou Bloom filter

## 2. Contar Elementos Únicos

**Arquivo:** `CountUniqueElements.java`

### Problema

Dado um array de inteiros, retorne quantos valores distintos existem.

**Entrada:** `[1, 2, 2, 3, 1]`  
**Saída:** `3`

### Abordagens Implementadas

#### 2.1 Solução com HashSet (Principal)

```java
public static int countUniqueWithSet(int[] arr) {
    Set<Integer> uniqueElements = new HashSet<>();
    for (int num : arr) {
        uniqueElements.add(num);
    }
    return uniqueElements.size();
}
```

**Complexidade:**

- Tempo: O(n) - inserção média O(1) × n elementos
- Espaço: O(k) - k = número de elementos únicos

**Como funciona HashSet internamente:**

```
1. Calcula hash do elemento: hashCode()
2. Usa hash para encontrar bucket na tabela
3. Verifica se elemento existe (equals())
4. Se não existe, adiciona ao bucket

Exemplo com [5, 15, 25, 10, 5]:
- hash(5) % tableSize = bucket 5 → [5]
- hash(15) % tableSize = bucket 15 → [15]
- hash(25) % tableSize = bucket 25 → [25]
- hash(10) % tableSize = bucket 10 → [10]
- hash(5) % tableSize = bucket 5 → 5 JÁ existe!

Resultado: 4 elementos únicos
```

#### 2.2 Solução com HashMap (Para Frequência)

```java
public static Map<Integer, Integer> getElementFrequency(int[] arr) {
    Map<Integer, Integer> frequency = new HashMap<>();
    for (int num : arr) {
        frequency.put(num, frequency.getOrDefault(num, 0) + 1);
    }
    return frequency;
}
```

**Quando usar:** Quando precisa saber não só QUANTOS únicos, mas QUANTAS VEZES cada um aparece

**Complexidade:** O(n) tempo, O(k) espaço (k = únicos)

#### 2.3 Solução com Stream

```java
public static int countUniqueWithStream(int[] arr) {
    return (int) Arrays.stream(arr)
            .distinct()
            .count();
}
```

**Vantagem:** Funcional, legível  
**Use case:** Dados em forma de stream

### Pontos de Discussão

- ❓ "Qual é a diferença entre HashSet e HashMap aqui?"
  - HashSet: Apenas verifica pertencimento, mais rápido
  - HashMap: Armazena pares chave-valor, permite frequência

- ❓ "E se houvesse muitas colisões de hash?"
  - Resposta: Tempo degrada para O(n) no pior caso, mas é raro
  - Hash function bem distribuída = O(1) médio

- ❓ "Como otimizar para strings?"
  - Resposta: Arrays [a-z] se apenas minúsculas, ou TreeSet se precisar ordem

## 3. Verificar Anagramas

**Arquivo:** `CheckAnagrams.java`

### Problema

Dadas duas strings, determine se uma é anagrama da outra (mesmos caracteres, mesma contagem, ordem diferente).

**Entrada:** `"listen"`, `"silent"`  
**Saída:** `true`

### Abordagens Implementadas

#### 3.1 Solução com HashMap Duplo (Principal)

```java
public static boolean isAnagramWithMap(String s1, String s2) {
    if (s1.length() != s2.length()) {
        return false;
    }
    Map<Character, Integer> freq1 = getCharacterFrequency(s1);
    Map<Character, Integer> freq2 = getCharacterFrequency(s2);
    return freq1.equals(freq2);
}
```

**Complexidade:**

- Tempo: O(n) - duas passadas
- Espaço: O(k) - k ≤ 26 (alfabeto) ou mais se Unicode

**Por que duas passadas?**

- Precisa contar frequência exata de cada caractere
- Depois compara as frequências completas

#### 3.2 Solução com Sorting (Alternativa)

```java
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
```

**Complexidade:**

- Tempo: O(n log n) - pelo sort
- Espaço: O(n) - arrays de char

**Quando usar:** Solução simples para arrays pequenos, ou quando ordem importa depois

#### 3.3 Solução com HashMap Único

```java
public static boolean isAnagramWithSingleMap(String s1, String s2) {
    if (s1.length() != s2.length()) {
        return false;
    }
    Map<Character, Integer> charCount = new HashMap<>();

    // Incrementar para s1
    for (char c : s1.toCharArray()) {
        charCount.put(c, charCount.getOrDefault(c, 0) + 1);
    }
    // Decrementar para s2
    for (char c : s2.toCharArray()) {
        charCount.put(c, charCount.getOrDefault(c, 0) - 1);
    }
    // Todos devem ser 0
    for (int count : charCount.values()) {
        if (count != 0) return false;
    }
    return true;
}
```

**Vantagem:** Usa menos memória (uma HashMap)  
**Complexidade:** O(n) tempo, O(1) espaço (para alfabeto)

#### 3.4 Solução Ignorando Espaços e Case-Insensitive

```java
public static boolean isAnagramIgnoringSpacesAndCase(String s1, String s2) {
    String cleaned1 = s1.toLowerCase().replaceAll("\\s", "");
    String cleaned2 = s2.toLowerCase().replaceAll("\\s", "");
    return isAnagramWithMap(cleaned1, cleaned2);
}
```

**Quando usar:** Quando entrevistador muda o enunciado!

- "The Eyes" e "They see" => true (ignorando case e espaços)

#### 3.5 Solução com Array [a-z]

```java
public static boolean isAnagramWithArray(String s1, String s2) {
    if (s1.length() != s2.length()) return false;
    s1 = s1.toLowerCase();
    s2 = s2.toLowerCase();
    int[] charCount = new int[26]; // a-z

    for (int i = 0; i < s1.length(); i++) {
        charCount[s1.charAt(i) - 'a']++;
        charCount[s2.charAt(i) - 'a']--;
    }
    for (int count : charCount) {
        if (count != 0) return false;
    }
    return true;
}
```

**Vantagem:** Mais rápido em prática (sem hash)  
**Restrição:** Apenas letras a-z  
**Complexidade:** O(n) tempo, O(1) espaço (26 caracteres fixos)

### Tabela Comparativa

| Solução       | Tempo      | Espaço | Melhor Para                |
| ------------- | ---------- | ------ | -------------------------- |
| HashMap Duplo | O(n)       | O(k)   | Caso geral, entrevista     |
| Sorting       | O(n log n) | O(n)   | Arrays pequenos            |
| HashMap Único | O(n)       | O(1)   | Otimização memória         |
| Array [a-z]   | O(n)       | O(1)   | Apenas letras, performance |

### Pontos de Discussão

- ❓ "E se houvesse números e símbolos?"
  - HashMap funciona para qualquer caractere Unicode
- ❓ "Como fazer sem usar espaço extra?"
  - Impossível se precisar preservar ordem de primeira ocorrência
  - Array in-place é viável para entrada ordenada
- ❓ "Performance entre HashMap e Array?"
  - Array [a-z] é ~10% mais rápido na prática
  - HashMap é mais flexível

## 4. Primeiro Elemento Não Repetido

**Arquivo:** `FindFirstNonRepeatingElement.java`

### Problema

Dado um array ou string, encontre o PRIMEIRO elemento que não se repete.

**Entrada:** `"abaccdeff"`  
**Saída:** `'b'` (primeira ocorrência não repetida)

### Por que NÃO em Uma Passada?

Esta é a questão chave de entrevista!

```
Tentativa de uma passada (ERRADA):
"abaccdeff"
- Vee 'a' (freq=1) ✓ candidato
- Vê 'b' (freq=1) ✓ candidato
- Vê 'a' novamente (freq=2) ✗ remove 'a' de candidatos
- Vê 'c' (freq=1) ✓ candidato
- ...

Problema: Quando vemos 'b' pela primeira vez, NÃO SABEMOS
se ele se repetirá depois! Só ao final temos frequência FINAL.
```

### Abordagens Implementadas

#### 4.1 Solução com Duas Passadas (Principal)

```java
public static Character findFirstNonRepeatingChar(String s) {
    if (s == null || s.isEmpty()) return null;

    // 1ª passada: contar frequencies
    Map<Character, Integer> frequency = new HashMap<>();
    for (char c : s.toCharArray()) {
        frequency.put(c, frequency.getOrDefault(c, 0) + 1);
    }

    // 2ª passada: encontrar primeiro com freq=1
    for (char c : s.toCharArray()) {
        if (frequency.get(c) == 1) {
            return c;
        }
    }
    return null;
}
```

**Complexidade:**

- Tempo: O(n) - duas passadas lineares
- Espaço: O(k) - k = elementos únicos

**Por que funciona?**

- 1ª passada garante frequência FINAL de cada elemento
- 2ª passada encontra PRIMEIRO com frequência 1

#### 4.2 Solução com LinkedHashMap

```java
public static Character findFirstNonRepeatingWithLinkedHashMap(String s) {
    if (s == null || s.isEmpty()) return null;

    Map<Character, Integer> frequency = new LinkedHashMap<>();
    for (char c : s.toCharArray()) {
        frequency.put(c, frequency.getOrDefault(c, 0) + 1);
    }

    // Itera em ordem de inserção
    for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
        if (entry.getValue() == 1) {
            return entry.getKey();
        }
    }
    return null;
}
```

**Vantagem:** LinkedHashMap garante ordem automaticamente  
**Complexidade:** Mesmo que HashMap (O(n) tempo, O(k) espaço)

#### 4.3 Solução "Quase Uma Passada"

```java
public static Character findFirstNonRepeatingOptimized(String s) {
    Map<Character, Integer> charCount = new LinkedHashMap<>();
    Set<Character> duplicates = new HashSet<>();

    // Única passada: marcar duplicados
    for (char c : s.toCharArray()) {
        if (charCount.containsKey(c)) {
            duplicates.add(c);
        } else {
            charCount.put(c, 1);
        }
    }

    // Encontrar primeiro não-duplicado
    for (char c : charCount.keySet()) {
        if (!duplicates.contains(c)) {
            return c;
        }
    }
    return null;
}
```

**Ideia:**

- Quando vemos elemento SEGUNDA VEZ, marcamos como duplicado
- Ao final, não-duplicados são aqueles que nunca foram duplicados

**Vantagem:** Tecnicamente uma passada  
**Desvantagem:** Requer espaço extra para Set de duplicados

### Exemplo Visual

```
Input: "abaccdeff"
Posição: 0 1 2 3 4 5 6 7 8
Char:    a b a c c d e f f

1ª passada (contando):
  a: 2 vezes
  b: 1 vez  ← PRIMEIRO NÃO-REPETIDO!
  c: 2 vezes
  d: 1 vez
  e: 1 vez
  f: 2 vezes

2ª passada (retornando ao original):
  a: freq[a]=2 ✗
  b: freq[b]=1 ✓ RETURN 'b'
```

### Pontos de Discussão

- ❓ "Por que não fazer em uma passada?"
  - Porque não conhecemos frequência final enquanto processamos
- ❓ "E se o array tivesse que estar ordenado depois?"
  - LinkedHashMap preserva ordem de inserção naturalmente
- ❓ "Como fazer com stream infinito?"
  - Usar sliding window com limite de memória
  - Ou Bloom filter para aproximação

## 5. Máximo Subarrays (Kadane's Algorithm)

**Arquivo:** `MaximumSubarraySum.java`

### Problema

Dado um array de inteiros, encontre a maior soma de qualquer subarray contínuo.

**Entrada:** `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`  
**Saída:** `6` (subarray `[4, -1, 2, 1]`)

### Por que é importante?

"Este é um clássico! Todo candidato deve saber O(n) vs O(n²)."

### Abordagens Implementadas

#### 5.1 Solução Brute Force (O(n²))

```java
public static int maxSubarraySumBruteForce(int[] arr) {
    int maxSum = Integer.MIN_VALUE;

    // Para cada começo
    for (int i = 0; i < arr.length; i++) {
        int currentSum = 0;

        // Para cada fim
        for (int j = i; j < arr.length; j++) {
            currentSum += arr[j];
            maxSum = Math.max(maxSum, currentSum);
        }
    }
    return maxSum;
}
```

**Complexidade:**

- Tempo: **O(n²)** - loops aninhados
- Espaço: O(1)

**Problema:** Muito lenta para arrays grandes

```
100 elementos     => 10.000 operações     (rápido)
1.000 elementos   => 1 milhão operações    (lento)
100.000 elementos => 10 BILHÕES operações (impossível!)
```

#### 5.2 Solução Kadane's Algorithm (O(n)) ⭐

```java
public static int maxSubarraySumKadane(int[] arr) {
    if (arr == null || arr.length == 0) return 0;

    int maxEndingHere = arr[0];  // Melhor soma terminando AQUI
    int maxSoFar = arr[0];       // Melhor soma GLOBAL

    for (int i = 1; i < arr.length; i++) {
        // Decisão: estender subarray anterior OU começar novo?
        maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);

        // Atualizar máximo global
        maxSoFar = Math.max(maxSoFar, maxEndingHere);
    }

    return maxSoFar;
}
```

**Complexidade:**

- Tempo: **O(n)** - UMA ÚNICA PASSADA!
- Espaço: O(1)

**Insight Chave:**

A propriedade de otimalidade dos subarrays diz que:

- Se sabemos a melhor soma terminando em posição i
- A melhor terminando em i+1 é: `max(arr[i+1], maxEndingHere + arr[i+1])`

Decisão greedy local leva ao ótimo global!

**Exemplo Passo-a-Passo:**

```
Array: [-2, 1, -3, 4, -1, 2, 1, -5, 4]

i=0: arr[0]=-2
  maxEndingHere = -2
  maxSoFar = -2

i=1: arr[1]=1
  maxEndingHere = max(1, -2+1) = 1
  maxSoFar = 1

i=2: arr[2]=-3
  maxEndingHere = max(-3, 1-3) = -2
  maxSoFar = 1

i=3: arr[3]=4
  maxEndingHere = max(4, -2+4) = 4
  maxSoFar = 4

i=4: arr[4]=-1
  maxEndingHere = max(-1, 4-1) = 3
  maxSoFar = 4

i=5: arr[5]=2
  maxEndingHere = max(2, 3+2) = 5
  maxSoFar = 5

i=6: arr[6]=1
  maxEndingHere = max(1, 5+1) = 6  ← MÁXIMO!
  maxSoFar = 6

i=7: arr[7]=-5
  maxEndingHere = max(-5, 6-5) = 1
  maxSoFar = 6

i=8: arr[8]=4
  maxEndingHere = max(4, 1+4) = 5
  maxSoFar = 6

RESULTADO: 6 (subarray [4, -1, 2, 1])
```

#### 5.3 Kadane com Rastreamento de Índices

```java
public static SubarrayResult maxSubarraySumWithIndices(int[] arr) {
    int maxSum = arr[0];
    int maxStart = 0, maxEnd = 0;
    int currentSum = arr[0];
    int tempStart = 0;

    for (int i = 1; i < arr.length; i++) {
        if (arr[i] > currentSum + arr[i]) {
            currentSum = arr[i];
            tempStart = i;
        } else {
            currentSum += arr[i];
        }

        if (currentSum > maxSum) {
            maxSum = currentSum;
            maxStart = tempStart;
            maxEnd = i;
        }
    }

    return new SubarrayResult(maxSum, maxStart, maxEnd, arr);
}
```

**Por que importante?**

Entrevistadores frequentemente perguntam:

- ❓ "Qual é exatamente o subarray?"
- ❓ "Qual é o índice de início e fim?"

Esta versão responde a essas perguntas!

#### 5.4 Máximo Produto de Subarray (Variação)

```java
public static int maxProductSubarray(int[] arr) {
    int maxProduct = arr[0];
    int minProduct = arr[0]; // Rastrear mínimo!
    int result = arr[0];

    for (int i = 1; i < arr.length; i++) {
        int tempMax = maxProduct;
        // Números negativos podem transformar MIN em MAX!
        maxProduct = Math.max(Math.max(arr[i], arr[i] * maxProduct), arr[i] * minProduct);
        minProduct = Math.min(Math.min(arr[i], arr[i] * tempMax), arr[i] * minProduct);

        result = Math.max(result, maxProduct);
    }

    return result;
}
```

**Por que rastrear MIN?**

Exemplo: `[-2, 3, -4]`

- Se tivermos `min = -24` (resultado de 3 × -4 × 2)
- Próximo `-5` => `-24 × -5 = 120` ✓ MÁXIMO!

Números negativos mudam o jogo!

### Impacto Visual de Performance

```
Tamanho    Brute Force          Kadane           Razão
1.000      ~1ms                 ~0.01ms          100x
10.000     ~100ms               ~0.1ms           1000x
100.000    ~10 segundos         ~1ms             10.000x
```

Para 100.000 elementos:

- Brute Force: ~10 bilhões de operações
- Kadane: ~100.000 operações
- **Diferença: 100.000x mais rápido!**

### Pontos de Discussão em Entrevista

- ❓ "Como você pensaria em O(n)?"
  - Resposta: Propriedade de otimalidade de subarrays
  - Decisão greedy local = ótimo global
- ❓ "E se precisasse do subarrays exato?"
  - Resposta: Rastrear tempStart/maxStart durante iteração (vide 5.3)
- ❓ "E se todos fossem negativos?"
  - Resposta: Retorna número menos negativo (correto!)
  - Exemplo: [-5, -2, -8] => -2
- ❓ "E para máximo PRODUTO?"
  - Resposta: Rastrear MAX e MIN (MIN pode virar MAX com negativo)
- ❓ "Pode ser subarray vazio?"
  - Depende do enunciado! Se sim, máximo seria 0
  - Versão clássica: não, mínimo é 1 elemento

## Resumo Comparativo

### Complexidade

| Desafio               | Solução       | Tempo      | Espaço | Notas                 |
| --------------------- | ------------- | ---------- | ------ | --------------------- |
| Remove Duplicados     | LinkedHashSet | O(n)       | O(n)   | Preserva ordem        |
| Remove Duplicados     | In-place      | O(n)       | O(1)   | Requer array ordenado |
| Conta Únicos          | HashSet       | O(n)       | O(k)   | k = elementos únicos  |
| Anagrama              | HashMap       | O(n)       | O(1)   | Para alfabeto         |
| Anagrama              | Sort          | O(n log n) | O(n)   | Mais simples          |
| Primeiro Não-Repetido | Duas passadas | O(n)       | O(k)   | Correta e clara       |
| Máximo Subarray       | Kadane        | O(n)       | O(1)   | Ótimo!                |
| Máximo Subarray       | Brute Force   | O(n²)      | O(1)   | Para pequenos         |

### Estruturas de Dados Usando

| Estrutura     | Quando Usar                   | Complexidade |
| ------------- | ----------------------------- | ------------ |
| HashSet       | Verificar pertencimento único | O(1) média   |
| HashMap       | Contar frequências            | O(1) média   |
| LinkedHashMap | Preservar ordem de inserção   | O(1) média   |
| TreeMap       | Ordem de chaves               | O(log n)     |
| Array         | Se intervalo conhecido (a-z)  | O(1)         |

## Dicas para Entrevista

### O que Esperar

1. **Solução inicial:** Força bruta é OK de começar
2. **Otimização:** Entrevistador pedirá: "Pode melhorar?"
3. **Trade-offs:** Diálogo sobre tempo vs espaço
4. **Casos extremos:** Vazios, um elemento, tudo igual
5. **Variações:** "E se fizéssemos assim..." - esteja pronto

### Como Explicar

1. **Escreva exemplos** no papel/whiteboard
2. **Trace through** seu código passo-a-passo
3. **Explique trade-offs:** Por que essa abordagem?
4. **Sempre pergunte:** Há alguma restrição que não vi?
5. **Código limpo:** Nomes bons, sem atalhos sem sentido

### Perguntas Frequentes

**Por que O(n) é melhor que O(n²)?**

- Para n=100.000: 10M vs 10B operações
- Diferença entre resposta em ms vs horas

**LinkedHashMap vs HashMap?**

- HashMap: mais rápido, sem ordem
- LinkedHashMap: um pouco mais lento, mantém ordem

**Quando usar espaço extra?**

- Se tempo é crítico: sacrifique espaço
- Se espaço é crítico: sacrifique tempo
- Entrevistador quer ver essa discussão!

## Como Compilar e Rodar

```bash
# Compilar um arquivo
javac testes/RemoveDuplicates.java

# Executar
java -cp testes RemoveDuplicates

# Compilar todos
javac testes/*.java

# Executar específico
java -cp testes MaximumSubarraySum
```

## Próximos Passos

Após dominar estes desafios:

1. **LeetCode:** Pratique variações destes (existem muitas!)
2. **Graphs:** Try DFS/BFS, Dijkstra
3. **Dynamic Programming:** Maximum path, coin change
4. **Sorting:** Merge sort, quick sort, análise
5. **Trees:** BST, AVL, heap operations

---

**Last Updated:** March 17, 2026  
**Nível:** Iniciante/Intermediário  
**Tempo de estudo:** 3-4 horas completas
