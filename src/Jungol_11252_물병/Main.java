/*
 Author : Ruel
 Problem : Jungol 11252번 물병
 Problem address : https://jungol.co.kr/problem/11252
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_11252_물병;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // m킬로미터의 구간을 m개로 나눠, n개의 선수가 달리기를 한다.
        // 각 선수별로 구간에 걸리는 걸리는 시간이 주어진다.
        // 해당 구간에 동시에 존재하는 선수의 최대 수만큼 물병을 배치해두려고 한다.
        // 각 구간마다 물병을 배치해야하는 수를 구하라
        //
        // 정렬, 우선순위큐 문제
        // 회의실 배정과 같은 문제
        // 각 구간마다 각 선수들이 달리는 시간을 정리하고, 구간 진입 시간별로 정렬한다.
        // 그 후, 우선순위큐에 탈출 시간으로 담아, 해당 구간을 동시에 달리는 선수의 수를 계산한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n명의 선수, m개의 구간
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 각 구간 별로, n명의 선수에 대해 정리
        int[][][] players = new int[m][n][2];
        for (int i = 0; i < n; i++) {
            // 0번 선수가 달리는 m개의 구간에 정리
            st = new StringTokenizer(br.readLine());
            // 첫번째 구간 탈출 시간
            players[0][i][1] = Integer.parseInt(st.nextToken()) - 1;
            // 이후 m - 1개의 진입, 탈출 시간 정리
            for (int j = 1; j < m; j++) {
                players[j][i][0] = players[j - 1][i][1] + 1;
                players[j][i][1] = players[j][i][0] + Integer.parseInt(st.nextToken()) - 1;
            }
        }
        // 각 구간에 대해 선수들의 진입 시간에 대해 오름차순 정렬
        for (int[][] p : players)
            Arrays.sort(p, Comparator.comparingInt(o -> o[0]));

        StringBuilder sb = new StringBuilder();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // i번째 구간에 대해 계산
        for (int i = 0; i < m; i++) {
            // 동시에 같이 달리는 선수의 최대 수
            int max = 0;
            pq.clear();
            // n명의 선수들을 살펴봄
            for (int j = 0; j < n; j++) {
                // j번째 선수보다 먼저 탈출 선수들은 pq에서 제거
                while (!pq.isEmpty() && pq.peek() < players[i][j][0])
                    pq.poll();
                // j번째 선수의 탈출 시간 추가
                pq.offer(players[i][j][1]);
                // 현재 우선순위큐의 크기 = 동시에 달리는 선수의 수
                // max에 최댓값 계산
                max = Math.max(max, pq.size());
            }
            // 답 기록
            sb.append(max).append(" ");
        }
        sb.deleteCharAt(sb.length() - 1);
        // 출력
        System.out.println(sb);
    }
}