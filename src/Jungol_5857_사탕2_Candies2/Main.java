/*
 Author : Ruel
 Problem : Jungol 5857번 사탕2 (Candies 2)
 Problem address : https://jungol.co.kr/problem/5857
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_5857_사탕2_Candies2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 사탕이 일렬로 놓여있고, 각 사탕의 맛이 주어진다.
        // 연속한 k개의 사탕 중에서 최대 2개의 사탕만 먹을 수 있다.
        // 이 때, 먹을 수 있는 사탕들의 최대 맛 합은?
        //
        // dp 문제
        // dp[i][j] = 이전에 먹은 사탕이 i, j (i < j)일 때, 최대 맛의 합으로 정의한다.
        // dp[i][j]를 계산하기 위해서는 i번 사탕을 먹기 전에 먹은 사탕이 j - k보다 같거나 작아야하므로
        // dp[0 ~ j - k][i] 값들 중 최댓값을 골라내 + j번 사탕의 맛을 한 값으로 계산한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 사탕, k의 범위
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // 사탕
        int[] candies = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            candies[i] = Integer.parseInt(st.nextToken());

        // dp[i][j] = 이전에 먹은 사탕이 i, j (i < j)일 때, 최대 맛의 합
        long[][] dp = new long[n][n];
        // 답
        long ans = 0;
        for (int i = 0; i < dp.length; i++) {
            // dp[i][i+1] ~ dp[i][n-1]까지 계산할 것이다
            // max = dp[i][j]를 계산할 때, dp[0 ~ j - k][i]의 최댓값을 계산한다.
            // 먼저 i번 사탕만 단일로 먹은 경우를 초기값으로 지정.
            long max = candies[i];
            // 그 후 0 ~ i - k 까지 돌며 값 갱신
            for (int j = 0; j <= i - k; j++)
                max = Math.max(max, dp[j][i]);

            // dp[i][j] 계산.
            for (int j = i + 1; j < dp[i].length; j++) {
                // j - k가 0보다 같거나 크고, j- k < i가 성립할 때.
                // max에 dp[j-k][i]값 반영
                if (j - k >= 0 && j - k < i)
                    max = Math.max(max, dp[j - k][i]);
                // 값 계산
                // ans에도 값들 중 최댓값을 반영
                ans = Math.max(ans, dp[i][j] = max + candies[j]);
            }
        }
        // 최종적으로 ans 출력
        System.out.println(ans);
    }
}