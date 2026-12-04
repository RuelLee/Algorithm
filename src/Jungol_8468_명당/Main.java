/*
 Author : Ruel
 Problem : Jungol 8468번 명당
 Problem address : https://jungol.co.kr/problem/8468
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8468_명당;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException {
        // 일직선으로 늘어선 n개의 구역의 각각 높이가 주어진다.
        // 최대, 최소 높이 차이가 k이하인 연속한 구간을 명당으로 부를 때
        // 명당의 최대 길이는?
        //
        // 트리 맵 문제
        // 트리 맵을 통해, 연속한 구간의 최대, 최소 높이와 그 개수를 관리하며
        // 최대 길이를 찾는다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 구역, 명당의 기준 높이 차 k
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // 각 구역의 높이
        int[] heights = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            heights[i] = Integer.parseInt(st.nextToken());

        // 트리 맵으로 최대 최소 높이와 개수 관리
        TreeMap<Integer, Integer> cnts = new TreeMap<>();
        cnts.put(heights[0], 1);
        // 최대 길이
        int max = 0;
        // i는 앞부분, j는 뒷부분 포인터
        int i = 0;
        // j를 하나씩 전진시키며, k이내의 범위가 될 때까지 i를 앞으로 옮긴다.
        for (int j = 1; j < n; j++) {
            // j번째 높이 추가
            cnts.put(heights[j], cnts.getOrDefault(heights[j], 0) + 1);
            // 최대 최소 높이 차이가 k 초과인 경우
            // i를 하나씩 앞으로 전진시키며 범위에서 제거시킨다.
            while (cnts.lastKey() - cnts.firstKey() > k) {
                cnts.put(heights[i], cnts.get(heights[i]) - 1);
                i++;

                while (cnts.firstEntry().getValue() == 0)
                    cnts.pollFirstEntry();
                while (cnts.lastEntry().getValue() == 0)
                    cnts.pollLastEntry();
            }
            // 위 반복문을 마친 경우, i ~ j까지의 범위가 k 이내로 맞춰진 경우
            // max에 해당 길이 반영
            max = Math.max(max, j - i + 1);
        }
        // 답 출력
        System.out.println(max);
    }
}