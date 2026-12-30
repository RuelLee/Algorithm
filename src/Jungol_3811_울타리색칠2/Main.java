/*
 Author : Ruel
 Problem : Jungol 3811번 울타리 색칠 2
 Problem address : https://jungol.co.kr/problem/3811
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3811_울타리색칠2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 현재 위치는 0이며, n개의 이동이 주어진다
        // a L 혹은 a R로 주어지며, a만큼 L은 왼쪽으로, R은 오른쪽으로 이동한다.
        // 최소 k번 이상 밟은 도로 길이의 합은?
        //
        // 누적합 문제
        // 누적합으로 스위핑하면 되는 문제.
        // 배열로 하면 간단하나, 값이 범위가 최대 10억까지 주어지므로
        // 트리맵을 통해 해결했다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 이동, 도로 길이 계산의 기준 k
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // 현재 위치
        int current = 0;
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            // 이동 거리와 방향
            int fences = Integer.parseInt(st.nextToken());
            char di = st.nextToken().charAt(0);
            // 오른쪽으로 이동
            if (di == 'R') {
                treeMap.put(current, treeMap.getOrDefault(current, 0) + 1);
                current += fences;
                treeMap.put(current, treeMap.getOrDefault(current, 0) - 1);
            } else {        // 왼쪽으로 이동
                treeMap.put(current, treeMap.getOrDefault(current, 0) - 1);
                current -= fences;
                treeMap.put(current, treeMap.getOrDefault(current, 0) + 1);
            }
        }

        // 도로 길이 총합
        int ans = 0;
        // 누적합. 도로의 밟은 횟수
        int sum = 0;
        // 마지막으로 계산된 위치
        int lastCalced = Integer.MIN_VALUE;
        // 트리 맵에서 모두 꺼내가며
        while (!treeMap.isEmpty()) {
            // 밟은 횟수가 k보다 같거나 큰 경우
            // 해당하는 길이를 합산
            if (sum >= k)
                ans += (treeMap.firstKey() - lastCalced - 1);
            // 마지막으로 계산된 위치 갱신
            lastCalced = treeMap.firstKey() - 1;
            // sum에 값을 더하여 현재 위치부터 밟은 횟수 계산.
            sum += treeMap.pollFirstEntry().getValue();
        }
        // 답 출력
        System.out.println(ans);
    }
}