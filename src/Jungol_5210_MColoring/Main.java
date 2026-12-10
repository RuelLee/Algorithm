/*
 Author : Ruel
 Problem : Jungol 5210번 M-coloring
 Problem address : https://jungol.co.kr/problem/5210
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_5210_MColoring;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static List<int[]> connections;

    public static void main(String[] args) throws IOException {
        // n개의 노드, m개의 색, k개의 연결 관계가 주어진다.
        // 이 때 연결된 모든 노드가 서로 다른 색인 경우의 수를 구하라.
        //
        // dfs, 백트래킹, 브루트 포스 문제
        // n이 최대 10, m이 최대 5로 그 크기가 작으므로
        // 모든 경우의 수를 따진다면 5^10, 약 천만으로 그리 크지 않으므로 모든 경우를 전수 조사한다.
        // 각 노드에 모든 색을 할당해보며, 연결된 노드들이 전부 다른 색인지 확인한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 노드, m개의 색
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        connections = new ArrayList<>();

        // k개의 연결 관계
        int k = Integer.parseInt(br.readLine());
        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            connections.add(new int[]{Integer.parseInt(st.nextToken()) - 1, Integer.parseInt(st.nextToken()) - 1});
        }

        System.out.println(findAnswer(0, new int[n]));
    }

    // 브루트 포스, 백트래킹
    // idx번째에 색을 할당하며, 현재 색을 할당한 기록이 colored에 기록된다.
    static int findAnswer(int idx, int[] colored) {
        // 모든 색을 칠한 경우
        if (idx == n) {
            // 연결 관계들을 따져가며 연결 노드의 색들이 모두 다른지 확인
            for (int[] c : connections) {
                // 같은 색이 존재한다면 부합하지 않는 경우이므로 0을 반환
                if (colored[c[0]] == colored[c[1]])
                    return 0;
            }
            // 그렇지 않다면, 만족하는 케이스이므로 1을 반환
            return 1;
        }

        // 아직 모든 색을 칠하지 않은 경우
        // idx번째에 m개의 색을 각각 칠한다.
        // 그 때의 합산되는 경우의 수
        int sum = 0;
        for (int i = 0; i < m; i++) {
            colored[idx] = i;
            sum += findAnswer(idx + 1, colored);
        }
        // 찾은 경우의 수 반환
        return sum;
    }
}