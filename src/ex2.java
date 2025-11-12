import java.util.*;
import java.io.*;

public class ex2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int testCases = Integer.parseInt(reader.readLine());
        StringBuilder resultOutput = new StringBuilder();
        while (testCases-- > 0) {
            int n = Integer.parseInt(reader.readLine());
            int[] numbers = new int[n];
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
            for (int i = 0; i < n; i++) {
                numbers[i] = Integer.parseInt(tokenizer.nextToken());
            }
            Arrays.sort(numbers);
            boolean isValid = true;
            long sumOfArray = 0;
            for (int i = 0; i < n; i++) {
                if (numbers[i] > i + 1) {
                    isValid = false;
                    break;
                }
                sumOfArray += numbers[i];
            }
            if (!isValid) {
                resultOutput.append("Second\n");
            } else {
                long totalSum = (long) n * (n + 1) / 2;
                long missingSum = totalSum - sumOfArray;
                if (missingSum % 2 == 1) {
                    resultOutput.append("First\n");
                } else {
                    resultOutput.append("Second\n");
                }
            }
        }
        System.out.print(resultOutput);
    }
}
