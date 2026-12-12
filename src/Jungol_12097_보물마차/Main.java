/*
 Author : Ruel
 Problem : Jungol 12097번 보물 마차
 Problem address : https://jungol.co.kr/problem/12097
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_12097_보물마차;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 보물, m개의 마차가 주어진다.
        // 각 보물에 대해서 무게 w, 가치 v가 주어진다.
        // 각 마차마다 s이하의 무게의 보물만 실을 수 있다.
        // 마차로 옮길 수 있는 보물들 가치의 최대 합은?
        //
        // 정렬, 우선순위큐 문제
        // 오름차순으로 마차를 살펴보며,해당 마차에 실을 수 있는 최대 가치 보물을 싣는다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 보물, m개의 마차
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][] treasures = new int[n][2];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            treasures[i][0] = Integer.parseInt(st.nextToken());
            treasures[i][1] = Integer.parseInt(st.nextToken());
        }
        // 보물을 무게 오름차순으로 정렬
        Arrays.sort(treasures, Comparator.comparingInt(o -> o[0]));

        // 마차
        int[] carriages = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++)
            carriages[i] = Integer.parseInt(st.nextToken());
        // 마차가 옮길 수 있는 무게에 따라 오름차순 정렬
        Arrays.sort(carriages);

        // 현재 마차가 실을 수 있는 보물들을 가치에 따라 최대힙으로 우선순위큐에 담는다.
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // 가치 총합
        long sum = 0;
        // 우선순위큐에 담을 차례인 보물
        int idx = 0;
        for (int i = 0; i < m; i++) {
            // 마차가 옮길 수 있는 무게인 경우, 모두 우선순위큐에 담는다.
            while (idx < n && treasures[idx][0] <= carriages[i])
                pq.add(treasures[idx++][1]);
            // 우선순위큐가 비어있지 않다면, 하나를 꺼내 마차에 담는다.
            if (!pq.isEmpty())
                sum += pq.poll();
        }
        // 답 출력
        System.out.println(sum);
    }
}