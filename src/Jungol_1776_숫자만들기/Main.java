/*
 Author : Ruel
 Problem : Jungol 1776번 숫자 만들기
 Problem address : https://jungol.co.kr/problem/1776
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_1776_숫자만들기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 50자리 이하의 수 n과 한자리 수 k가 주어진다.
        // n + x의 값 중 최소 어느 한 자리가 k가 되는 x를 구하라.
        //
        // 구현 문제
        // 자릿수가 최대 50자리이니 primitive 타입에 할당할 순 없고
        // int[] 혹은 String, char[] 등에 담아 직접 자릿수의 값을 비교하며 덧셈을 해주면 된다.
        // k가 0 ~ 9 중 하나이므로, x도 0 ~ 9 중 하나의 값이 나온다.
        // 각 자리에서 값이 10이 넘어 가는 경우도 고려해주면 된다.
        // 또는
        // java에서 지원하는 BigInteger를 사용해도 된다. 어차피 BigInteger 또한 내부적으로는 문자열을 사용한다고 한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 테스트 케이스의 수
        int testCase = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        for (int t = 0; t < testCase; t++) {
            st = new StringTokenizer(br.readLine());
            // 주어지는 n과 k
            BigInteger input = new BigInteger(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            // 만약 n이 0라면 x는 k이면 답이 된다.
            int ans = (input.equals(BigInteger.ZERO) ? k : -1);
            // 답을 못 찾은 경우
            // 0 ~ 9까지의 값을 x에 대입해 직접 계산해본다.
            for (int i = 0; i < 10 && ans == -1; i++) {
                // 합
                BigInteger sum = input.add(BigInteger.valueOf(i));
                // 값 중 자릿수에 k가 있는지 확인한다.
                while (sum.compareTo(BigInteger.ZERO) > 0 && ans == -1) {
                    int num = sum.mod(BigInteger.TEN).intValue();
                    if (num == k)
                        ans = i;
                    sum = sum.divide(BigInteger.TEN);
                }
            }
            // 답 기록
            sb.append(ans).append("\n");
        }
        // 전체 답 출력
        System.out.print(sb);
    }
}