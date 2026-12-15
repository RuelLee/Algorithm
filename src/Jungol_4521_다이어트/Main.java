/*
 Author : Ruel
 Problem : Jungol 4521번 다이어트
 Problem address : https://jungol.co.kr/problem/4521
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_4521_다이어트;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 식재료가 주어진다. 각 식재료는
        // 단백질, 탄수화물, 지방, 비타민, 가격이 주어진다.
        // 기준이 되는 단백질, 탄수화물, 지방, 비타민이 주어질 때
        // 기준 이상이 되는 식재료 조합 중 최소 비용을 고르려 한다.
        // 같은 비용이 여러개인 경우는, 사전 순으로 앞서는 걸 선택한다.
        // 이 때의 비용과 선택한 재료들을 출력하라
        //
        // BFS, 백트래킹 or DP, 비트마스킹
        // BFS 백트래킹을 통해 풀 수도 있고
        // DP 비트마스킹을 통해 풀 수도 있다.
        // 15개의 재료이므로 비트마스킹을 통해 표현할 경우 총 2^15의 개수가 되며, 32000개 정도밖에 안되므로 충분히 가능하다.
        // dp[bitmask][0 ~ 4] = 단 탄 지 비 가격의 합
        // 으로 표현하고, 가격 중 가장 싼 것, 같은 가격이라면 사전 순으로 앞서는 비트를 선택한다.
        // 그 후 가격과 비트를 통해, 답을 출력한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n개의 식재료
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        // 기준 값
        int[] crteria = new int[4];
        for (int i = 0; i < 4; i++)
            crteria[i] = Integer.parseInt(st.nextToken());

        // 식재료들
        int[][] ingredients = new int[n][5];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 5; j++)
                ingredients[i][j] = Integer.parseInt(st.nextToken());
        }

        // dp[bitmask][0 ~ 4] = 단 탄 지 비 가격의 합
        int[][] dp = new int[1 << n][5];
        // 최소 비용
        int min = Integer.MAX_VALUE;
        // 그 때의 비트
        int minBit = 0;
        // 해당 상태가 접근 가능한지 여부
        boolean[] accessible = new boolean[1 << n];
        // 처음 아무 것도 선택하지 않은 상태
        accessible[0] = true;
        for (int i = 0; i < 1 << n; i++) {
            // 접근이 불가능한 경우 건너뜀
            if (!accessible[i])
                continue;

            // 기준 통과 여부
            boolean pass = true;
            for (int j = 0; j < 4; j++) {
                if (dp[i][j] < crteria[j])
                    pass = false;
            }

            // 통과한 경우
            if (pass) {
                // 비용이 최저이라면 값 갱신
                if (dp[i][4] < min) {
                    min = dp[i][4];
                    minBit = i;
                } else if (dp[i][4] == min)     // 동일 비용인 경우, 비트를 비교하여 사전 순으로 앞서는 비트를 기록
                    minBit = bitCompare(minBit, i);
            }

            // 현재 상태에서 아직 추가되지 않은 식재료를 선택 추가
            for (int j = 0; j < ingredients.length; j++) {
                int bit = (i | (1 << j));
                if (!accessible[bit]) {
                    for (int k = 0; k < 5; k++)
                        dp[bit][k] = dp[i][k] + ingredients[j][k];
                    // 다음 상태 접근 가능 체크
                    accessible[bit] = true;
                }
            }
        }

        // 최저 가격이 초기값인 경우. 불가능한 경우.
        if (min == Integer.MAX_VALUE)
            System.out.println(-1);
        else {
            // 답이 있는 경우
            StringBuilder sb = new StringBuilder();
            // 최저 가격
            sb.append(min).append("\n");
            // 비트를 통해 선택한 식재료 리스트 복구
            for (int i = 0; minBit > 0; i++) {
                if ((minBit & 1) == 1)
                    sb.append(i + 1).append(" ");
                minBit >>= 1;
            }
            sb.deleteCharAt(sb.length() - 1);
            // 출력
            System.out.println(sb);
        }
    }

    // 두 비트를 비교해 사전순으로 앞서는 비트를 반환
    static int bitCompare(int a, int b) {
        int tempA = a;
        int tempB = b;
        // 두 비트 모두 0보다 큰 경우
        while (tempA > 0 && tempB > 0) {
            // 가장 작은 비트를 골라냄
            int bitA = tempA & 1;
            int bitB = tempB & 1;

            // A가 1 B가 0인 경우. A가 사전 순으로 앞 섬
            if (bitA > bitB)
                return a;
            else if (bitB > bitA)       // 반대인 경우 B가 앞 섬
                return b;

            // 둘 다 1이거나 인 경우.
            // 다음 비트 비교
            tempA >>= 1;
            tempB >>= 1;
        }
        // 둘 중 하나가 0이 된 경우
        // A가 0이라면 a, b가 0이라면 b를 반환
        return tempA == 0 ? a : b;
    }
}