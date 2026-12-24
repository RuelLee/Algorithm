/*
 Author : Ruel
 Problem : Jungol 8257번 FJ는 게으르지만, 소들은 검사를 받아야 해!
 Problem address : https://jungol.co.kr/problem/8257
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8257_FJ는게으르지만소들은검사를받아야해;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n마리의 소의 각 종류가 주어지고
        // 병원에서 검진하고자하는 검진 소의 검진 순서가 길이 n으로 주어진다.
        // 단 한번 구간 l ~ r까지를 뒤집어 순서를 바꿀 수 있다.
        // 이 때, 각 검진 받을 수 있는 소의 수에 따라 경우의 수를 출력하라
        //
        // DP, 누적합 문제
        // n이 최대 7500^2으로 주어지므로, 일일이 모두 계산해선 안되고 이전 계산을 참고해 범위를 확장해나가야한다.
        // 먼저 누적합을 통해, 현재 일치하는 소들을 센다.
        // 그리고 dp[i][j] = i ~ j번 소를 뒤집었을 때, 구간 내에 일치하는 소의 수를 구한다.
        // i와 j가 일치하는 경우. j가 i+1인 경우는 직접 구하고
        // 그 후로부터는 dp[i-1][j+1] = dp[i][j] + 양쪽 끝 소를 뒤집었을 때 순서 일치하는 소의 수를 통해 확장해나간다
        // 그 후, dp를 참고하여, 각 구간의 소를 뒤집었을 때, 일치하는 소의 수를 해당하는 경우의 수에 합산시켜준다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n마리의 소
        int n = Integer.parseInt(br.readLine());
        // 원래 상태
        int[] a = new int[n + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++)
            a[i] = Integer.parseInt(st.nextToken());

        // 검진 순서
        int[] b = new int[n + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++)
            b[i] = Integer.parseInt(st.nextToken());

        // 현재 상태에서 일치하는 소의 수를 누적합으로 계산
        int[] psums = new int[n + 1];
        // dp[i][j] = i ~ j번 소를 뒤집었을 때, 구간 내에 일치하는 소의 수
        int[][] dp = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            psums[i] = psums[i - 1];
            if (a[i] == b[i]) {
                psums[i]++;
                // 동시에 dp[i][i]를 계산
                dp[i][i] = 1;
            }
        }

        // dp[i][i+1]인 경우를 계산
        for (int i = 1; i + 1 <= n; i++)
            dp[i][i + 1] = (a[i] == b[i + 1] ? 1 : 0) + (a[i + 1] == b[i] ? 1 : 0);
        // 이후로는 이전 결과값을 참고하여, 양 옆만 따져가며 범위를 확장
        for (int i = 2; i < n; i++) {
            for (int j = 1; j + i <= n; j++)
                dp[j][j + i] = dp[j + 1][j + i - 1] + (a[j] == b[j + i] ? 1 : 0) + (a[j + i] == b[j] ? 1 : 0);
        }

        // ans[i] = 일치하는 소가 i마리인 경우의 수
        int[] ans = new int[n + 1];
        // i ~ j번 구간을 뒤집었을 때 일치하는 소의 수를 센다.
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                // i ~ j 구간을 제외한 일치하는 값
                int exceptIJ = psums[n] - psums[j] + psums[i - 1];
                // i ~ j 구간을 제외한 값 + i ~ j 구간을 반전 시킨 값을 더하여 경우의 수에 추가
                ans[exceptIJ + dp[i][j]]++;
            }
        }

        // 답 작성
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ans.length; i++)
            sb.append(ans[i]).append("\n");
        // 출력
        System.out.print(sb);
    }
}