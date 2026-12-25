/*
 Author : Ruel
 Problem : Jungol 8987번 부문 문자열 만들기
 Problem address : https://jungol.co.kr/problem/8987
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8987_부분문자열만들기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 길이 an의 문자열 A와 길이 bn의 문자열 B가 주어진다.
        // A의 몇 개의 문자를 순서대로 골라, 문자열 B를 만들고자 한다.
        // A의 문자를 적절히 수정하여 B가 A의 부분 문자열이 되도록 만들고자할 때
        // 필요한 최소 수정의 횟수는?
        //
        // DP 문제
        // dp[i][j] = B의 j-1번까지의 문자열이 A의 i-1번까지의 부분문자열일 때, 필요한 최소 수정 횟수
        // 위 상태에서 A의 i번 문자와 B의 j번 문자가 일치한다면, dp[i+1][j+1]에 dp[i][j]를 기록하고
        // 일치하지 않는다면, A의 i번 문자를 수정을 가해 일치하는 상태로 넘겨줄 도 있다. 이 때의 횟수는 dp[i][j]+1
        // 또 그냥 A의 i번 문자를 넘길 수도 있다. 이 때는 dp[i+1][j]로 dp[i][j] 값을 넘긴다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // 문자열 A, B와 그 길이
        int an = Integer.parseInt(st.nextToken());
        int bn = Integer.parseInt(st.nextToken());
        String a = br.readLine();
        String b = br.readLine();

        // dp[i][j] = B의 j-1번까지의 문자열이 A의 i-1번까지의 부분문자열일 때, 필요한 최소 수정 횟수
        int[][] dp = new int[an + 1][bn + 1];
        for (int[] d : dp)
            Arrays.fill(d, Integer.MAX_VALUE);
        dp[0][0] = 0;

        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                // 초기값이라면 불가능한 경우이므로 건너뜀.
                if (dp[i][j] == Integer.MAX_VALUE)
                    continue;

                // 현재 포인터들이 가르키는 문자가 있고
                // 두 문자가 일치한다면, dp[i+1][j+1]로 dp[i][j]값을, 일치하지 않는다면, dp[i][j] + 1 값을 넘긴다.
                if (i + 1 <= an && j + 1 <= bn)
                    dp[i + 1][j + 1] = Math.min(dp[i + 1][j + 1], dp[i][j] + (a.charAt(i) == b.charAt(j) ? 0 : 1));
                // A의 문자 순서를 그냥 넘기는 경우
                // dp[i+1][j]로 값을 넘긴다.
                if (i + 1 <= an)
                    dp[i + 1][j] = Math.min(dp[i + 1][j], dp[i][j]);
            }
        }
        // 결국 최소 수정 횟수는 dp[an][bn]에 기록된다. 값을 출력
        System.out.println(dp[an][bn]);
    }
}