/*
 Author : Ruel
 Problem : Jungol 3931번 Bessie Goes Moo
 Problem address : https://jungol.co.kr/problem/3931
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3931_BessieGoesMoo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int[][] counts;

    public static void main(String[] args) throws IOException {
        // B E S I G O M을 포함하는 식
        // (B + E + S + S + I + E) * (G + O + E + S) * (M + O + O) 의 값이 7의 배수인 경우를 찾고자 한다.
        // 각 알파벳에 대응할 수 있는 수가 총 n개 주어진다.
        //
        // 브루트 포스 문제
        // 다만 실제로 값을 모두 대응시키는게 아니라 7로 나눈 나머지로 그 개수를 세어 대응시킨다.
        // 원하는 건 전체 식의 값이 7의 배수인지 여부이기 때문.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n개의 줄
        int n = Integer.parseInt(br.readLine());
        // 각 알파벳에 대응할 수 있는 경우의 수를 7의 나머지로 계산.
        counts = new int[7][7];
        StringTokenizer st;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            // 알파벳
            char c = st.nextToken().charAt(0);
            // 음수의 경우도 있으므로 값을 보정하여, 7로 나눈 나머지를 구한다.
            int v = ((Integer.parseInt(st.nextToken()) % 7) + 7) % 7;

            // 대응하는 위치에 합산
            if (c == 'B')
                counts[0][v]++;
            else if (c == 'E')
                counts[1][v]++;
            else if (c == 'S')
                counts[2][v]++;
            else if (c == 'I')
                counts[3][v]++;
            else if (c == 'G')
                counts[4][v]++;
            else if (c == 'O')
                counts[5][v]++;
            else
                counts[6][v]++;
        }
        // 해당하는 경우의 수 반환
        System.out.println(findAnswer(0, new int[7], 1));
    }

    // B E S I G O M 순서대로 값을 할당.
    // 각 알파벳에 할당된 값 values
    // 현재까지의 경우의 수 cases
    static long findAnswer(int idx, int[] values, long cases) {
        // 모든 알파벳에 값 할당이 끝난 경우
        if (idx == 7) {
            // 식의 값
            int ans = (values[0] + 2 * values[1] + 2 * values[2] + values[3])
                    * (values[4] + values[5] + values[1] + values[2])
                    * (values[6] + 2 * (values[5]));
            // 값이 7의 배수라면 해당하는 경우의 수인 cases를 반환하고
            // 그렇지 않은 경우 0 반환
            return ans % 7 == 0 ? cases : 0;
        }

        long sum = 0;
        // idx번째 알파벳에 수를 할당
        for (int i = 0; i < 7; i++) {
            // idx번째 알파벳에 할당할 수 있는 7로 나눈 나머지의 개수가 0개가 아닌 경우
            if (counts[idx][i] != 0) {
                // 값 할당
                values[idx] = i;
                // idx+1번째로 넘기며, 반환되는 경우의 수를 sum에 합산
                sum += findAnswer(idx + 1, values, cases * counts[idx][i]);
            }
        }
        // sum 반환
        return sum;
    }
}