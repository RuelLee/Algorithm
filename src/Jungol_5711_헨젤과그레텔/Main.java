/*
 Author : Ruel
 Problem : Jungol 5711번 헨젤과 그레텔
 Problem address : https://jungol.co.kr/problem/5711
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_5711_헨젤과그레텔;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n * m 크기의 격자가 주어진다.
        // (1, 1)에서 출발하여, 오른쪽과 아래 방향으로만 이동하여 (n, m)에 도달하고자 한다.
        // 격자 위에는 a개의 흰 돌이 있고, 지나지 못하는 b개의 장애물이 있다.
        // 흰 돌을 모두 주워, 도착하는 경우의 수를 구하라.
        //
        // DP 문제
        // 오른쪽과 아랫쪽으로만 이동가능하다하였으므로
        // 흰 돌을 row, col에 대해 오름차순 정렬하여 차례대로 살펴본다.
        // 제일 먼저 시작점은 (1, 1) -> 흰 돌들 -> (n, m)이 된다.
        // (1, 1)에서 다음 흰 돌로 가는 경우의 수 * 쭉 다음 흰 돌로 가는 경우의 수 * (n, m)으로 가는 경우의 수.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // (n, m) 크기의 격자, a개의 흰 돌, b개의 장애물
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        // 흰 돌들
        // 편의상 시작점과 도착점도 집어넣는다.
        int[][] stones = new int[a + 2][2];
        for (int i = 1; i <= a; i++) {
            st = new StringTokenizer(br.readLine());
            stones[i][0] = Integer.parseInt(st.nextToken()) - 1;
            stones[i][1] = Integer.parseInt(st.nextToken()) - 1;
        }
        stones[a + 1][0] = n - 1;
        stones[a + 1][1] = m - 1;
        // 오름차순 정렬
        Arrays.sort(stones, (o1, o2) -> {
            if (o1[0] == o2[0])
                return Integer.compare(o1[1], o2[1]);
            return Integer.compare(o1[0], o2[0]);
        });

        // 장애물들
        boolean[][] obstacles = new boolean[n][m];
        for (int i = 0; i < b; i++) {
            st = new StringTokenizer(br.readLine());
            obstacles[Integer.parseInt(st.nextToken()) - 1][Integer.parseInt(st.nextToken()) - 1] = true;
        }

        // dp
        int[][] dp = new int[n][m];
        // 시작 위치
        dp[0][0] = 1;
        // 총 경우의 수
        int ans = 1;
        for (int i = 0; i < stones.length - 1; i++) {
            // i번째 흰돌에 도달하는 경우의 수가 없는 경우.
            // 답은 0이고, 반복문 종료.
            if (dp[stones[i][0]][stones[i][1]] == 0) {
                ans = 0;
                break;
            }

            // i번째 흰 돌이 시작점이 되어, i+1번째 돌로 가는 경우의 수를 구한다.
            dp[stones[i][0]][stones[i][1]] = 1;
            // i번째 돌과 i+1번째 돌의 row, col 구간 내에서 dp로 경우의 수를 구한다.
            for (int r = stones[i][0]; r <= stones[i + 1][0]; r++) {
                for (int c = stones[i][1]; c <= stones[i + 1][1]; c++) {
                    // 만약 장애물이라면 건너뜀.
                    if (obstacles[r][c])
                        continue;

                    // 아래로 진행할 수 있는 경우
                    if (r < stones[i + 1][0] && !obstacles[r + 1][c])
                        dp[r + 1][c] += dp[r][c];
                    // 오른쪽으로 진행할 수 있는 경우
                    if (c < stones[i + 1][1] && !obstacles[r][c + 1])
                        dp[r][c + 1] += dp[r][c];
                }
            }
            // 구한 경우의 수를 ans에 곱해준다.
            // 최종적으로 시작점에서 1번째 흰 돌로 가는 경우의 수 * ... * a번째 흰돌에서 도착점으로 가는 경우의 수
            // 가 답이 된다.
            ans *= dp[stones[i + 1][0]][stones[i + 1][1]];
        }
        // 답 출력
        System.out.println(ans);

    }
}