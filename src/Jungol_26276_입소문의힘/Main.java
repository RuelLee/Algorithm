/*
 Author : Ruel
 Problem : Jungol 26276번 입소문의 힘
 Problem address : https://jungol.co.kr/problem/26276
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_26276_입소문의힘;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // n명의 학생, m개의 친구 관계가 주어진다.
        // 각 친구 관계는 a b w : a와 b가 친구 관계이며 서로 신뢰도는 w이다.
        // 소문을 시작하는 친구 s와 소문을 듣게하고 싶은 친구 b가 주어진다.
        // 소문은 전해듣는 친구와의 관계를 통해 신뢰도가 결정된다.
        // b가 소문을 들을 때, 가장 높은 신뢰도인 경우는?
        //
        // 최단 경로 문제
        // 최단 경로를 통해, 높은 신뢰도 관계를 우선 탐색하여 b까지 이었을 때의 신뢰도를 구한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n명의 학생, m개의 친구 관계
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 친구 관계 입력
        List<List<int[]>> connections = new ArrayList<>();
        for (int i = 0; i < n + 1; i++)
            connections.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            connections.get(a).add(new int[]{b, w});
            connections.get(b).add(new int[]{a, w});
        }

        // 소문의 시작지와 도착지
        st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        // 각 학생에게 도달할 수 있는 최대 신뢰도
        int[] maxReliability = new int[n + 1];
        maxReliability[start] = Integer.MAX_VALUE;
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> Integer.compare(maxReliability[o2], maxReliability[o1]));
        priorityQueue.offer(start);
        while (!priorityQueue.isEmpty()) {
            int cur = priorityQueue.poll();

            // 친구관계를 살펴봐, 해당 친구에게 최대 신뢰도로 소문을 전할 수 있는지 확인
            for (int[] next : connections.get(cur)) {
                int reliability = Math.min(maxReliability[cur], next[1]);
                if (maxReliability[next[0]] < reliability) {
                    maxReliability[next[0]] = reliability;
                    priorityQueue.offer(next[0]);
                }
            }
        }
        // 답 출력
        System.out.println(maxReliability[end]);
    }
}