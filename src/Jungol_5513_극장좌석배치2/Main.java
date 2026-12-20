/*
 Author : Ruel
 Problem : Jungol 5513번 극장 좌석 배치 2
 Problem address : https://jungol.co.kr/problem/5513
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_5513_극장좌석배치2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 좌석에 k명이 앉는다.
        // 각 인원은 구분되지 않으며, 좌석의 오른쪽 혹은 왼쪽의 좌석은 비어있어야한다.
        // 경우의 수를 구하라
        //
        // dp 문제
        // 각 인원의 왼편 혹은 오른편 좌석이 항상 비어있어야한다
        // -> 세 명 이상의 인원이 연이어 앉아있지 않는다랑 같은 말이된다.
        // 따라서 dp를 통해 연이어 앉아있는 사람의 수를 제한하며 계산한다.
        // dp[a][b][c] = a번째 좌석까지 b명의 인원이 앉아있고, 마지막에 c명이 연달아 앉아있는 상태를 의미

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 좌석, k명의 인원
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[][][] dp = new int[n][k + 1][3];
        // 첫자리가 비어있는 경우
        dp[0][0][0] = 1;
        // 첫자리가 차 있는 경우. 좌석의 왼편이 없으므로, 오른편이 반드시 비어야한다.
        // 따라서 dp[a][b][c]에서 c를 2로 두어, 옆 자리를 비우게 한다.
        dp[0][1][2] = 1;
        for (int i = 0; i < dp.length - 1; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                for (int l = 0; l < dp[i][j].length; l++) {
                    // 값이 없다면 불가능한 경우이므로 건너뛴다.
                    if (dp[i][j][l] == 0)
                        continue;

                    // 어떤 경우든, 다음 좌석을 비울 수 있다.
                    dp[i + 1][j][0] += dp[i][j][l];
                    // 다음 좌석에 사람을 채우는 경우.
                    // 자리가 배정된 인원이 k명 미만이고, 두 명의 인원이 연이어 앉아있지 않아야한다.
                    if (j < k && l < 2)
                        dp[i + 1][j + 1][l + 1] += dp[i][j][l];
                }
            }
        }

        // n개 좌석에 k명이 모두 배치되고
        // 마지막 자리가 비어있거나, 단일로 앉아있는 경우를 더해 출력한다.
        // 두 명이 연이어 앉아있다면, 마지막 인원은 양 쪽 중 어느 쪽도 비어있지 않은 경우이므로 맞지 않다.
        System.out.println(dp[n - 1][k][0] + dp[n - 1][k][1]);
    }
}