/*
 Author : Ruel
 Problem : Jungol 8330번 Grid Coloring
 Problem address : https://jungol.co.kr/problem/8330
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8330_GridColoring;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // n * n 행렬의 첫 열과 첫 행이 주어진다.
        // 빈 칸들은 각 칸의 왼쪽과 윗쪽 중 더 큰 값을 가져온다.
        // 모든 칸에 색이 칠해졌을 때, 가장 많은 색의 종류와 개수를 구하라
        //
        // 애드혹, 두 포인터 문제
        // 행과 열에 대해 최대힙 우선순위큐를 통해, 큰 값을 골라내고, 현재까지 계산된 최대 행과 최대 열을 기준으로
        // 큰 값을 현재 위치로부터 최대 행과 열에 채워나가는 방식으로 풀려했었다.
        // 답 자체는 맞으나 어떻게 최적화를 하더라도 계속 시간 초과가 났다.
        // 결국 솔루션을 참고했는데 정말 생각하지도 못할 방법으로 푸는 것이었다.
        // 먼저, 첫 행과 열에 대해 등장한 수들을 세어준다.
        // 그리고 남은 (n-1) * (n-1) 칸을 채우는 방법을 생각한다.
        // 행이든 열이든, 한 번 큰 값이 등장한다면, 그 이후의 값들은 모두 그 칸 값으로 덮어씌워진다.
        // 따라서 0과 1은 값 자체가 살아남고, 2번부터는 1번부터 시작된 최대값을 계속해서 덮어씌워나간다.
        // 그리고 행과 열에 대한 두 포인터를 가지고서 두 포인터가 끝에 도달하기 전까지
        // 각 행과 열의 첫 숫자가 더 적은 값을 가진 쪽을 반대쪽 기준까지 채워넣는다.
        // 해당 행동을 각 포인터가 끝까지 채워질 때까지 반복한다
        // 예를 들어
        // 5 2 5
        // 5 3 1
        // 즉
        // 5 3 1
        // 2
        // 5     와 같이 주어지면
        // 먼저 일단 각 수를 세어주고, 덮어쓰기를 통해
        // 5 3 3
        // 2
        // 5     로 바뀐다.
        // 그 후, row포인터, col포인터를 각각 1부터 시작하여
        // 먼저, col 포인터를 통해, 2를 픽하고, 이 2를 row포인터가 가르리키는 1 - 1 개만큼 채워넣는다 (안 채워넣는다)
        // 그리고 row 포인터를 통해 다음 큰 수인 3을 픽하고, col 포인터가 가르키는 2 -1 개 만큼 채워넣는다.
        // 5 3 3
        // 2 3
        // 5
        // 그 다음 다시 row포인터로 다음 3을 찾고, col 포인터가 가르키는 2 - 1개만큼 채워넣는다.
        // 5 3 3
        // 2 3 3
        // 5
        // 마지막으로 col포인터로 다음 5를 찾고, row 포인터가 가르키는 3-1개 만큼 채워넣는다.
        // 5 3 3
        // 2 3 3
        // 5 5 5
        // 여기서 매번 1을 빼주는 이유는 각 첫행과 첫 열이 빠지기 때문.
        // 어떻게 이런 생각을 할 수 있는지 감탄스러울 따름.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n * n 크기의 격자
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        // 첫 열의 값
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = Integer.parseInt(st.nextToken());

        // 첫 행의 값
        st = new StringTokenizer(br.readLine());
        int[] b = new int[n];
        for (int i = 0; i < n; i++)
            b[i] = Integer.parseInt(st.nextToken());

        // 값의 범위가 넓으므로 해쉬맵을 통해 센다.
        HashMap<Integer, Long> cnts = new HashMap<>();
        // (0, 0)의 값은 중복이니 한 번만.
        cnts.put(a[0], 1L);
        // 각 첫 행과 첫 열의 값들 세어준다.
        for (int i = 1; i < n; i++) {
            cnts.put(a[i], cnts.getOrDefault(a[i], 0L) + 1);
            cnts.put(b[i], cnts.getOrDefault(b[i], 0L) + 1);
        }
        // 2번부터 값을 받아오며 더 큰 값들만 남긴다.
        for (int i = 1; i < n - 1; i++) {
            a[i + 1] = Math.max(a[i + 1], a[i]);
            b[i + 1] = Math.max(b[i + 1], b[i]);
        }

        // 두 포인터
        int ai = 1;
        int bi = 1;
        while (ai < n || bi < n) {
            // b포인터가 끝에 도달했거나, ai가 더 작은 값을 가르키는 경우
            if (bi == n || (ai < n && (a[ai] < b[bi]))) {
                // a[ai]의 값을 ai번 행에 (bi - 1)개 만큼 채워넣는다.
                cnts.put(a[ai], cnts.get(a[ai]) + bi - 1);
                // ai포인터 증가
                ai++;
            } else {
                // 나머지 경우
                // b[bi] 값을 bi번 열애 (ai - 1)개만큼 채워넣는다.
                cnts.put(b[bi], cnts.get(b[bi]) + ai - 1);
                // bi 증가
                bi++;
            }
        }

        // 가장 많은 색과 그러한 값이 여러개라면 가장 큰 색을 찾는다.
        int maxColor = a[0];
        for (int key : cnts.keySet()) {
            if (cnts.get(key) > cnts.get(maxColor) ||
                    (cnts.get(key).equals(cnts.get(maxColor)) && key > maxColor)) {
                maxColor = key;
            }
        }
        // 해당 색과 등장 횟수 출력
        System.out.println(maxColor + " " + cnts.get(maxColor));
    }
}