/*
 Author : Ruel
 Problem : Jungol 2555번 홍수 피해 조사
 Problem address : https://jungol.co.kr/problem/2555
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_2555_홍수피해조사;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        // n * m 크기의 직사각형 격자 블록의 높이들이 주어진다.
        // 비가 내린다고 할 때, 물이 고이는 부피를 구하라
        //
        // 우선순위큐 문제
        // 최외곽은 물이 흘러 빠지게된다.
        // 높이를 오름차순으로 우선순위큐에 최외곽들을 집어넣는다.
        // 우선순위큐에서 뽑은 위치를 기준으로 사방탐색을 하며
        // 1. 현재 위치보다 더 높은 위치를 만난 경우 -> 현재 위치를 통해 밖으로 물이 흘러나간다.
        // 2. 현재 위치보다 낮은 위치를 만난 경우, 현재 위치와 높이 차만큼 물이 찬다.
        // 2의 경우들에 계산되는 부피들을 합산하여 출력한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n * m 크기의 격자블록들이 주어진다.
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++)
                map[i][j] = Integer.parseInt(st.nextToken());
        }

        // 높이 오름차순으로 정렬되는 우선순위큐
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(o -> map[o / m][o % m]));
        // 방문 체크
        boolean[][] visited = new boolean[n][m];
        // 최외곽들을 담는다.
        for (int i = 0; i < n; i++) {
            priorityQueue.offer(i * m);
            visited[i][0] = true;
            priorityQueue.offer(i * m + m - 1);
            visited[i][m - 1] = true;
        }
        for (int i = 1; i < m - 1; i++) {
            priorityQueue.offer(i);
            visited[0][i] = true;
            priorityQueue.offer((n - 1) * m + i);
            visited[n - 1][i] = true;
        }

        // 합산된 고이는 물의 부피
        int sum = 0;
        while (!priorityQueue.isEmpty()) {
            // 현재 위치
            int cur = priorityQueue.poll();
            int row = cur / m;
            int col = cur % m;

            // 사방 탐색
            for (int d = 0; d < 4; d++) {
                int nextR = row + dr[d];
                int nextC = col + dc[d];

                // 범위 체크, 방문여부 체크
                if (checkArea(nextR, nextC) && !visited[nextR][nextC]) {
                    // 현 위치보다 높은 위치인 경우 물이 현위치를 따라 흘러나가고
                    // 낮은 경우, 해당 높이 차만큼 물이 고인다.
                    if (map[nextR][nextC] < map[row][col]) {
                        sum += map[row][col] - map[nextR][nextC];
                        map[nextR][nextC] = map[row][col];
                    }
                    // 우선순위큐에 다음 위치 추가 및 방문 체크
                    priorityQueue.offer(nextR * m + nextC);
                    visited[nextR][nextC] = true;
                }
            }
        }
        // 답 출력
        System.out.println(sum);
    }

    static boolean checkArea(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m;
    }

}