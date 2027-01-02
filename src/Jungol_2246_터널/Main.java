/*
 Author : Ruel
 Problem : Jungol 2246번 터널
 Problem address : https://jungol.co.kr/problem/2246
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_2246_터널;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 3차원 좌표에 n개의 행성이 있다.
        // 터널을 통해 행성 간을 연결할 수 있는데 (i, j) 행성을 이을 때
        // min(|xi -xj|, |yi - yj|, |zi - zj|)의 값이라고 한다.
        // 모든 행성들을 연결하는 최소 비용은?
        //
        // 최소 스패닝 트리 문제
        // 3차원이라는 조건만 달라졌을 뿐, 비용을 구하고, kruskal 혹은 prim 알고리즘으로 구하면 된다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n개의 행성
        int n = Integer.parseInt(br.readLine());

        // 각 행성들의 위치
        int[][] planets = new int[n][3];
        StringTokenizer st;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++)
                planets[i][j] = Integer.parseInt(st.nextToken());
        }

        // 연결 여부
        boolean[] connected = new boolean[n];
        // 전체 비용
        long total = 0;
        // 현재 연결된 행성들에서 연결되지 않은 행성들로의 비용을  최소힙 우선순위큐에 담아둔다.
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(o -> o[1]));
        // 첫 행성
        pq.offer(new int[]{0, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            // 이미 연결되어있다면 건너뛰고
            if (connected[cur[0]])
                continue;

            // 아니라면 꺼내 연결한다.
            connected[cur[0]] = true;
            total += cur[1];
            // 그리고 cur[0]에서 아직 연결되지 않은 행성들의 비용을 구해 다시 우선순위큐에 담는다.
            for (int i = 0; i < n; i++) {
                if (connected[i])
                    continue;

                int cost = Math.min(Math.abs(planets[cur[0]][0] - planets[i][0]),
                        Math.min(Math.abs(planets[cur[0]][1] - planets[i][1]), Math.abs(planets[cur[0]][2] - planets[i][2])));
                pq.offer(new int[]{i, cost});
            }
        }
        // 답 출력
        System.out.println(total);
    }
}