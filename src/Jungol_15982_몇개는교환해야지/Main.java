/*
 Author : Ruel
 Problem : Jungol 15982번 몇 개는 교환해야지
 Problem address : https://jungol.co.kr/problem/15982
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_15982_몇개는교환해야지;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int[] members, parents;

    public static void main(String[] args) throws IOException {
        // n개의 학생과 m개의 친구관계, k개의 포켓몬 버젼이 주어진다.
        // 친구 관계를 통해 k개의 포켓몬 버젼에 있는 고유 포켓몬을 모두 얻고자 할 때
        // 각 학생들에게 가능한 포켓몬 버젼을 할당하라.
        // 여러가지라면 아무 경우 하나를 출력한다.
        //
        // 분리 집합 문제
        // 분리 집합으로 서로 친구 관계에 있는 그룹을 찾고, 그 그룹의 인원이 k 미만인 경우
        // 모두에 k개의 버젼을 나눠줄 수 없으므로 불가능한 경우
        // k이상인 경우
        // 1 ~ k까지를 모두 배정하고, 나머지는 아무거나 배정한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 학생과 m개의 친구관계, k개의 포켓몬 버젼
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // 각 그룹에 속한 인원
        members = new int[n + 1];
        Arrays.fill(members, 1);
        // 그룹의 대표
        parents = new int[n + 1];
        for (int i = 1; i <= n; i++)
            parents[i] = i;

        // m개의 친구 관계
        // a와 b를 한 그룹으로 묶는다.
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            union(a, b);
        }

        // 각 학생들에게 배정되는 버젼
        int[] versions = new int[n + 1];
        // 각 그룹마다 이제 할당할 포켓몬 버젼
        int[] cnts = new int[n + 1];
        // 가능 여부
        boolean possilble = true;
        for (int i = 1; i <= n && possilble; i++) {
            // i번째 학생이 속한 그룹의 인원이 k미만인 경우. 불가능한 경우
            if (members[findParent(i)] < k)
                possilble = false;
            else        // 그 외의 경우는 cnts를 보며 가능한 버젼을 할당
                versions[i] = (cnts[findParent(i)]++) % k;
        }

        // 불가능한 경우
        if (!possilble)
            System.out.println("impossible");
        else {
            // 가능한 경우 답안 작성
            StringBuilder sb = new StringBuilder();
            sb.append(versions[1] + 1);
            for (int i = 2; i <= n; i++)
                sb.append(" ").append(versions[i] + 1);
            // 출력
            System.out.println(sb);
        }
    }

    // a와 b를 한 그룹으로 묶는다.
    static void union(int a, int b) {
        int pa = findParent(a);
        int pb = findParent(b);
        // 서로 같은 그룹은 경우 무시
        if (pa == pb)
            return;

        // 인원 수를 비교하여, 더 적은 인원 수의 그룹을 더 많은 인원의 그룹으로 병합
        if (members[pa] >= members[pb]) {
            parents[pb] = pa;
            members[pa] += members[pb];
        } else {
            parents[pa] = pb;
            members[pb] += members[pa];
        }
    }

    // n이 속한 그룹의 대표를 찾는다.
    static int findParent(int n) {
        if (parents[n] == n)
            return n;
        return parents[n] = findParent(parents[n]);
    }
}