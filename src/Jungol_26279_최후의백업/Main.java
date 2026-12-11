/*
 Author : Ruel
 Problem : Jungol 26279번 최후의 백업
 Problem address : https://jungol.co.kr/problem/26279
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_26279_최후의백업;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 컴퓨터, m개의 연결 정보가 주어진다.
        // 연결 정보는 a b c로 주어지며, a와 b가 양방향 연결이며 비용은 c이다.
        // 백업 서버 s1, s2, s3가 주어진다.
        // 정보가 백업 서버 s1, s2, s3에 분할되어있어, 한 곳에 모아 복구하려고 한다.
        // 이 때 한 곳으로 모을 때의 비용의 총합과 해당 컴퓨터의 번호
        // 그리고 각 백업 서버의 경로를 출력하라
        //
        // 최단 경로 문제
        // s1, s2, s3로부터 시작하여, 각 노드에 이르는 최단 거리 및 이전 컴퓨터를 기록해두고
        // 각 백업 서버로부터 이르는 비용의 총합이 최소인 컴퓨터를 구해, 해당 컴퓨터로부터 각 백업서버의 경로를 구한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 컴퓨터, m개의 연결
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 연결 정보
        List<List<int[]>> connections = new ArrayList<>();
        for (int i = 0; i <= n; i++)
            connections.add(new ArrayList<>());
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            connections.get(a).add(new int[]{b, c});
            connections.get(b).add(new int[]{a, c});
        }

        // 백업 컴퓨터
        int[] backups = new int[3];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 3; i++)
            backups[i] = Integer.parseInt(st.nextToken());

        // minCosts[i][j][0] = i번 백업 컴퓨터로부터 j번 컴퓨터까지의 최소 비용
        // minCosts[i][j][0] = i번 백업 컴퓨터로부터 j번 컴퓨터까지의 최소 비용으로 도달할 때 직전에 방문한 컴퓨터
        int[][][] minCosts = new int[3][n + 1][2];
        for (int i = 0; i < 3; i++) {
            // 초기화
            for (int[] mc : minCosts[i])
                Arrays.fill(mc, Integer.MAX_VALUE);
            Arrays.fill(minCosts[i][backups[i]], 0);

            // 방문 여부
            boolean[] visited = new boolean[n + 1];
            PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
            pq.offer(new int[]{backups[i], 0});
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                // 이미 방문한 적 있다면(= 더 적은 비용으로) 건너뜀
                if (visited[cur[0]])
                    continue;

                // 다음 컴퓨터에 아직 미방문이며
                // 더 적은 비용으로 방문 가능할 시
                // 값 갱신 및 우선순위큐에 추가
                for (int[] next : connections.get(cur[0])) {
                    if (!visited[next[0]] && minCosts[i][next[0]][0] > cur[1] + next[1]) {
                        minCosts[i][next[0]][0] = cur[1] + next[1];
                        minCosts[i][next[0]][1] = cur[0];
                        pq.offer(new int[]{next[0], minCosts[i][next[0]][0]});
                    }
                }
                // 방문 체크
                visited[cur[0]] = true;
            }
        }

        StringBuilder sb = new StringBuilder();
        // 세 백업 컴퓨터로부터 각 컴퓨터로 이르는 비용합 중 최솟값을 구한다.
        int minCost = Integer.MAX_VALUE;
        // 그 중 작은 비용으로 달성되는 컴퓨터 번호
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            int sum = minCosts[0][i][0] + minCosts[1][i][0] + minCosts[2][i][0];
            if (sum < minCost) {
                minCost = sum;
                idx = i;
            }
        }
        sb.append(minCost).append("\n");
        sb.append(idx).append("\n");

        // 스택을 통해 경로 역추적
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < 3; i++) {
            // 도달 지점은 idx부터 거꾸로 찾아간다. 이전 노드가 0일 때까지
            stack.push(idx);
            while (minCosts[i][stack.peek()][1] != 0)
                stack.push(minCosts[i][stack.peek()][1]);
            sb.append(stack.size()).append("\n");
            // 다시 스택에서 꺼내며 답 기록
            sb.append(stack.pop());
            while (!stack.isEmpty())
                sb.append(" ").append(stack.pop());
            sb.append("\n");
        }
        // 전체 답 출력
        System.out.print(sb);
    }
}