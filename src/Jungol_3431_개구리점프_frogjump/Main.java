/*
 Author : Ruel
 Problem : Jungol 3431번 개구리 점프(frogjump)
 Problem address : https://jungol.co.kr/problem/3431
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3431_개구리점프_frogjump;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    static int[] parents, ranks;

    public static void main(String[] args) throws IOException {
        // n개의 통나무가 수평 방향으로 떠있다.
        // 각 통나무의 시작 x1, 끝 x2, 그리고 높이 y가 주어진다.
        // 개구리는 x좌표가 겹치는 통나무들 사이에 점프로 이동할 수 있다고 한다.
        // q개의 쿼리가 a b 형태로 주어질 때
        // a통나무에서 b통나무로 이동가능한지 여부를 출력하라
        //
        // 정렬, 분리 집합 문제
        // 통나무에서 -> 다른 통나무로 이동가능하다는 것이 앞으로든 뒤로든 상관없기 때문에
        // 서로 이동가능한 통나무들끼리 묶어 집합으로 만들어주면 된다.
        // 먼저 x의 시작점을 기준으로 정렬하여, 각 그룹의 마지막 x점을 기준으로 그룹에 포함시키며 x점을 갱신해나간다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 통나무, q개의 쿼리
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        // 통나무 정보들
        int[][] logs = new int[n][4];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++)
                logs[i][j] = Integer.parseInt(st.nextToken());
            // 원래 번호
            logs[i][3] = i + 1;
        }
        // 정렬
        Arrays.sort(logs, Comparator.comparingInt(o -> o[0]));

        // 분리집합을 위한 초기화
        parents = new int[n + 1];
        ranks = new int[n + 1];
        for (int i = 1; i < parents.length; i++)
            parents[i] = i;

        // 현재 그룹의 최대 x 끝점
        int maxX = -1;
        for (int i = 0; i < n; i++) {
            // 끝점 내에 시작점이 포함됐다면 이전 통나무와 같은 그룹으로 묶는다.
            if (logs[i][0] <= maxX)
                union(logs[i - 1][3], logs[i][3]);
            // 묶였건 안 묶였건, 이번 통나무의 끝점을 maxX에 반영한다.
            // 안 묶였다면 새로운 그룹의 끝점 기준이 될테고, 묶였다면 기존 그룹의 새로운 끝점 기준이 된다.
            maxX = Math.max(maxX, logs[i][1]);
        }

        // q개의 쿼리 처리
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());
            // a와 b를 하나의 그룹인지 확인한다.
            // 하나의 그룹이라면 서로 이동 가능하다.
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // 같은 그룹이라면 1 아니라면 0을 기록
            sb.append(findParent(a) == findParent(b) ? 1 : 0).append("\n");
        }
        // 전체 답 출력
        System.out.print(sb);
    }

    // a와 b를 하나의 집합으로 묶는다.
    static void union(int a, int b) {
        int pa = findParent(a);
        int pb = findParent(b);

        if (ranks[pa] >= ranks[pb]) {
            parents[pb] = pa;
            if (ranks[pa] == ranks[pb])
                ranks[pa]++;
        } else
            parents[pa] = pb;
    }

    // n이 속한 그룹의 대표를 찾는다.
    static int findParent(int n) {
        if (parents[n] == n)
            return n;
        return parents[n] = findParent(parents[n]);
    }
}