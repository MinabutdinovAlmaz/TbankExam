import java.util.Scanner;
public class ex5 {
    static final int MOD = 1000000007;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int targetSum = scanner.nextInt();
        int maxParts = scanner.nextInt();

        // Предварительно вычисляем биномиальные коэффициенты
        long[][] binomial = precomputeBinomialCoefficients(200);

        // Динамическое программирование для подсчета композиций
        long[] compositions = countCompositions(targetSum, maxParts, binomial);

        System.out.println(compositions[targetSum]);
    }

    /**
     * Предварительно вычисляет биномиальные коэффициенты C(n, k) для n, k ≤ maxN
     * используя формулу: C(n, k) = C(n-1, k-1) + C(n-1, k)
     */
    private static long[][] precomputeBinomialCoefficients(int maxN) {
        long[][] binomial = new long[maxN + 1][maxN + 1];

        for (int n = 0; n <= maxN; n++) {
            binomial[n][0] = 1; // C(n, 0) = 1

            for (int k = 1; k <= n; k++) {
                binomial[n][k] = (binomial[n - 1][k - 1] + binomial[n - 1][k]) % MOD;
            }
        }

        return binomial;
    }

    /**
     * Подсчитывает количество композиций (упорядоченных разбиений) числа targetSum
     * где каждая часть может повторяться, с ограничением на количество частей
     */
    private static long[] countCompositions(int targetSum, int maxParts, long[][] binomial) {
        // dp[i] = количество способов представить число i
        long[] dp = new long[targetSum + 1];
        dp[0] = 1; // База: есть один способ представить 0 (пустая композиция)

        // Перебираем все возможные размеры частей
        for (int partSize = 1; partSize <= targetSum; partSize++) {
            // Обновляем в обратном порядке чтобы избежать пересчета
            for (int currentSum = targetSum; currentSum >= 0; currentSum--) {
                // Перебираем количество повторений текущего размера части
                for (int repetitions = 1; repetitions * partSize <= currentSum; repetitions++) {
                    int remainingSum = currentSum - repetitions * partSize;

                    // Количество способов выбрать repetitions частей размера partSize
                    // из доступных maxParts позиций (сочетания с повторениями)
                    long waysToChooseParts = binomial[repetitions + maxParts - 1][maxParts - 1];

                    dp[currentSum] = (dp[currentSum] + dp[remainingSum] * waysToChooseParts) % MOD;
                }
            }
        }

        return dp;
    }
}
