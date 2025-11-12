import java.util.*;
import java.io.*;
public class ex3 {
    private static final int MOD = 1000000007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] numbers = readArray(br, n);

        long result = countNonEmptySubsets(numbers);
        System.out.println(result);
    }

    private static int[] readArray(BufferedReader br, int size) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = Integer.parseInt(st.nextToken());
        }
        return array;
    }

    private static long countNonEmptySubsets(int[] numbers) {
        Map<Integer, Integer> frequencyMap = buildFrequencyMap(numbers);

        // Формула: ∏(freq_i + 1) - 1
        // Для каждого уникального элемента можем взять 0, 1, 2, ..., freq_i экземпляров
        // Вычитаем 1 чтобы исключить пустое подмножество
        long totalSubsets = 1;
        for (int frequency : frequencyMap.values()) {
            totalSubsets = (totalSubsets * (frequency + 1)) % MOD;
        }

        return (totalSubsets - 1 + MOD) % MOD; // Гарантируем неотрицательность
    }

    private static Map<Integer, Integer> buildFrequencyMap(int[] numbers) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int number : numbers) {
            frequencyMap.put(number, frequencyMap.getOrDefault(number, 0) + 1);
        }
        return frequencyMap;
    }
}
