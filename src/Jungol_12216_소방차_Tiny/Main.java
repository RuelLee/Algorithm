/*
 Author : Ruel
 Problem : Jungol 12216번 소방차 (Tiny)
 Problem address : https://jungol.co.kr/problem/12216
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_12216_소방차_Tiny;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 일직선 위에 p개의 펌프와 f대의 소방차가 있다.
        // 각 펌프는 한 대의 소방차와 연결 가능하다.
        // 모든 소방차에 펌프를 연결할 때, 연결 거리들의 최소 합은?
        //
        // DP 문제
        // p와 f가 20으로 크지 않으므로, dp를 통해 계산 가능하다
        // dp[소방차idx][펌프idx] = 마지막으로 소방차idx와 펌프idx를 연결한 경우, 연결 거리의 최소 합.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // p개의 펌프, f대의 소방차
        int p = Integer.parseInt(st.nextToken());
        int f = Integer.parseInt(st.nextToken());

        // 각 펌프의 위치
        int[] pumps = new int[p];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < p; i++)
            pumps[i] = Integer.parseInt(st.nextToken());

        // 각 소방차의 위치
        int[] cars = new int[f];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < f; i++)
            cars[i] = Integer.parseInt(st.nextToken());

        // dp[소방차idx][펌프idx] = 마지막으로 소방차idx와 펌프idx를 연결한 경우, 연결 거리의 최소 합.
        int[][] dp = new int[f][p];
        // 첫번째 소방차와 각 펌프들을 연결했을 때의 거리 계산.
        for (int i = 0; i < p; i++)
            dp[0][i] = Math.abs(pumps[i] - cars[0]);

        // i번째 소방차와 j번 펌프를 연결한다.
        for (int i = 1; i < f; i++) {
            // 마지막으로 i번 소방차와 j번 펌프가 연결되기만 하면 되므로
            // i-1번 소방차와 i-1번 펌프가 연결된 경우부터, j-1번 펌프가 연결된 경우들 중 최소 거리인 경우를 찾는다.
            int min = Integer.MAX_VALUE;
            for (int j = i; j < p; j++) {
                // i-1번 소방차와 j-1번 펌프가 연결된 경우의 최소 연결 거리합을 min에 반영
                min = Math.min(min, dp[i - 1][j - 1]);
                // min에는 i-1번 소방차와 i-1번 펌프부터 j-1번 펌프까지 연결된 경우들 중 최솟값이 기록
                // 해당 값 + i번 소방차와 j번 펌프의 연결 거리 합산.
                dp[i][j] = min + Math.abs(cars[i] - pumps[j]);
            }
        }

        // f-1번 소방차와 모두 연결되는 최소 펌프 f-1번부터 p-1번까지 살펴보고, 최소 연결 합을 찾는다.
        int ans = Integer.MAX_VALUE;
        for (int i = f - 1; i < p; i++)
            ans = Math.min(ans, dp[f - 1][i]);
        // 답 출력
        System.out.println(ans);
    }
}