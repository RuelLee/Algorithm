/*
 Author : Ruel
 Problem : Jungol 6244번 정직한 도둑들
 Problem address : https://jungol.co.kr/problem/6244
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_6244_정직한도둑들;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 1 ~ n번까지 번호가 붙은 도둑이 주어지고, 각 도둑이 훔치는 보석의 양이 주어진다.
        // 한 집에 k개의 보석이 있는데, 1번부터 n번까지 차례대로 보석을 훔친다고 한다.
        // n번까지 모두 훔친 경우, 다시 1번부터 시작한다.
        // 각 보석은 자신이 훔치는 보석 양보다 더 적은 양이 남은 경우, 훔치지 않는다고 한다.
        // k개의 보석 중 남는 보석의 개수를 구하라
        //
        // 수학, 큐 문제
        // 간단한 큐 문제
        // 먼저 현재 도둑질이 가능한 모든 도둑의 훔치는 양을 합산한다.
        // 그리고 각 도둑을 살펴보며, 남은 보석에서 합산량을 나머지 처리한다.
        // 그러면 현재 합산량에 포함된 도둑들이 훔칠 수 있는 사이클만큼 제거 된다.
        // 그 후, 현 도둑이 훔칠 수 있다면 훔치고, 현 도둑의 보석을 훔칠 수 있는 양이 k보다 커진다면 제거한다.
        // 위 과정을 합산량이 0이 되는 순간(= 더 이상 어떠한 도둑도 훔칠 수 없는 순간)까지 반복한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n명의 도둑, k개의 보석
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        st = new StringTokenizer(br.readLine());
        // 각 도둑이 훔치는 양
        long[] a = new long[n];
        // 합산량
        long sum = 0;
        int[] next = new int[n];
        for (int i = 0; i < n; i++) {
            sum += a[i] = Long.parseLong(st.nextToken());
            next[i] = i;
        }

        // 도둑의 순서
        int idx = 0;
        while (k > 0 && sum > 0) {
            // 현 도둑부터 사이클이 가능하다면 나머지 연산으로 가능한 사이클만큼 제거
            k %= sum;

            // idx번 도둑이 훔칠 수 있다면 훔치고
            if (k >= a[idx])
                k -= a[idx];

            // 더 이상 훔칠 수 없게되었다면 합산량에서 제거
            // 및 다음 번엔 순서에서 건너뜀
            if (a[idx] > k) {
                sum -= a[idx];
                next[idx] = findNext((idx + 1) % n, next);
            }
            // 다음 순서
            idx = findNext((idx + 1) % n, next);
        }
        // 남은 보석의 양 출력
        System.out.println(k);
    }

    // n 이후로 남아있는 도둑을 가르킨다.
    static int findNext(int n, int[] next) {
        // 자신이 남은 경우, 자신을 가르킴
        if (next[n] == n)
            return n;
        // 아닌 경우, 다음을 가리킴
        return next[n] = findNext(next[n], next);
    }
}