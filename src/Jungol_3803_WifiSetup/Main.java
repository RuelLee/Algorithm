/*
 Author : Ruel
 Problem : Jungol 3803번 Wifi Setup
 Problem address : https://jungol.co.kr/problem/3803
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3803_WifiSetup;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n마리의 소가 직선 위에 늘어서 있으며 각각의 위치가 주어진다.
        // 기지국을 건설하는데 a + b * r만큼의 비용이 든다.
        // a와 b는 상수이며, r은 송신 반경이다.
        // 모든 소들에게 통신을 제공하는데 필요한 최소 기지국 건설 비용은?
        //
        // dp 문제
        // dp[i] = i번째 소까지 통신을 제공하는데 드는 최소 기지국 건설 비용으로 한다.
        // dp[i]는 dp[0] + 1번 ~ i번 소가 한 기지국을 쓸 때, dp[1], 2번 ~ i번 소, ... , dp[n-1], i번 소들의 경우들 중
        // 최솟값을 찾아 계산한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n마리의 소와 기지국 건설 비용 a + b * r
        int n = Integer.parseInt(st.nextToken());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        // 각 소들의 위치
        int[] cows = new int[n];
        for (int i = 0; i < n; i++)
            cows[i] = Integer.parseInt(br.readLine());
        // 오름차순 정렬
        Arrays.sort(cows);

        // dp
        double[] dp = new double[n];
        Arrays.fill(dp, Double.MAX_VALUE);
        for (int i = 0; i < n; i++) {
            // 0 ~ i - 1까지의 결과값에 i ~ j까지의 결과값을 구해 dp[j]에 반영
            double sum = (i == 0 ? 0 : dp[i - 1]);
            for (int j = i; j < n; j++)
                dp[j] = Math.min(dp[j], sum + a + ((double) cows[j] - cows[i]) / 2 * b);
        }
        // 답 출력
        System.out.println(dp[n - 1] * 10 % 10 == 0 ? String.format("%.0f", dp[n - 1]) : dp[n - 1]);
    }
}