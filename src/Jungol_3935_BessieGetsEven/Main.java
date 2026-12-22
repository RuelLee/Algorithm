/*
 Author : Ruel
 Problem : Jungol 3935번 Bessie Gets Even
 Problem address : https://jungol.co.kr/problem/3935
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3935_BessieGetsEven;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int[][] words;
    static int[][] counts;

    public static void main(String[] args) throws IOException {
        // 7개의 변수로 이루어진 식이 주어진다.
        // (B + E + S + S + I + E) * (G + O + E + S) * (M + O + O)
        // n개의 변수가 가질 수 있는 값들이 주어진다.
        // 각 변수에 가능한 값은 최소 1개에서 최대 20개 주어진다.
        // 식의 값이 짝수가 되는 경우의 수를 구하라.
        //
        // 브루트 포스 문제
        // 실제로 모두 값을 대입하면 최대 20^7으로 계산하지 못한다.
        // 우리가 구하는 건 식의 2의 배수 여부.
        // 따라서 모든 변수들을 홀짝 여부만 구분해서 정리한 후, 계산한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 각 알파벳을 idx로 매칭
        int[] charToNum = new int[26];
        Arrays.fill(charToNum, -1);
        char[] alphabets = new char[]{'B', 'E', 'S', 'I', 'G', 'O', 'M'};
        for (int i = 0; i < alphabets.length; i++)
            charToNum[(int) alphabets[i] - 65] = i;
        // 각 단어에 포함된 알파벳을 정리
        words = new int[][]{{0, 1, 2, 2, 3, 1}, {4, 5, 1, 2}, {6, 5, 5}};

        // 각 알파벳에 매칭되는 수를 홀짝에 따라 개수 정리
        counts = new int[7][2];
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            counts[charToNum[st.nextToken().charAt(0) - 'A']][(Integer.parseInt(st.nextToken()) + 300) % 2]++;
        }

        // 브루트 포스로 답을 구해 출력
        System.out.println(findAnswer(0, new int[7], 1));
    }

    // idx번째에 홀수 혹은 짝수를 배정하여
    // values에 값을 기록하고, 해당 경우의 수를 cases로 계산해나간다.
    static int findAnswer(int idx, int[] values, int cases) {
        // 모든 알파벳에 수 배정을 마친 경우.
        if (idx == 7) {
            for (int i = 0; i < words.length; i++) {
                // 단어 중 하나라도
                int sum = 0;
                for (int j = 0; j < words[i].length; j++)
                    sum += values[words[i][j]];
                // 짝수라면 현재까지의 경우의 수 반환
                if (sum % 2 == 0)
                    return cases;
            }
            // 아니라면 0 반환
            return 0;
        }

        int sum = 0;
        // idx번째에 정리된 짝수/홀수 변수의 개수를 보고
        for (int i = 0; i < counts[idx].length; i++) {
            // i == 0 짝수, i == 1 홀수
            // 값이 없다면 건너뜀.
            if (counts[idx][i] == 0)
                continue;

            // 짝수 혹은 홀수 대입
            values[idx] = i;
            // 그 때의 개수를 cases에 곱해서 넘긴다.
            // 돌아온 가능한 경우의 수를 sum에 합산
            sum += findAnswer(idx + 1, values, cases * counts[idx][i]);
        }
        // 반환
        return sum;
    }
}