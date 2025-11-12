import java.util.*;
import java.io.*;
public class ex4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        // Используем более описательные имена массивов
        long[] leftConstraint = new long[n + 1];
        long[] rightConstraint = new long[n + 1];
        long[] baseValue = new long[n + 1];

        // Чтение входных данных
        for (int i = 1; i <= n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            leftConstraint[i] = Long.parseLong(st.nextToken());
            rightConstraint[i] = Long.parseLong(st.nextToken());
            baseValue[i] = Long.parseLong(st.nextToken());
        }

        // Вычисление динамического программирования слева направо
        long[] leftDP = computeLeftDP(n, baseValue, leftConstraint);

        // Вычисление динамического программирования справа налево
        long[] rightDP = computeRightDP(n, baseValue, rightConstraint);

        // Находим максимальную сумму
        long maxSum = findMaxSum(n, baseValue, leftDP, rightDP);
        System.out.println(maxSum);
    }

    private static long[] computeLeftDP(int n, long[] baseValue, long[] leftConstraint) {
        long[] leftDP = new long[n + 1];
        leftDP[1] = baseValue[1];

        for (int i = 2; i <= n; i++) {
            leftDP[i] = baseValue[i] + Math.min(leftConstraint[i], leftDP[i - 1]);
        }

        return leftDP;
    }

    private static long[] computeRightDP(int n, long[] baseValue, long[] rightConstraint) {
        long[] rightDP = new long[n + 1];
        rightDP[n] = baseValue[n];

        for (int i = n - 1; i >= 1; i--) {
            rightDP[i] = baseValue[i] + Math.min(rightConstraint[i], rightDP[i + 1]);
        }

        return rightDP;
    }

    private static long findMaxSum(int n, long[] baseValue, long[] leftDP, long[] rightDP) {
        long maxSum = 0;

        for (int i = 1; i <= n; i++) {
            // Суммируем левый и правый пути, вычитая базовое значение (оно учитывается дважды)
            long total = leftDP[i] + rightDP[i] - baseValue[i];
            maxSum = Math.max(maxSum, total);
        }

        return maxSum;
    }
}
