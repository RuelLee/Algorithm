/*
 Author : Ruel
 Problem : Jungol 1332번 작명하기
 Problem address : https://jungol.co.kr/problem/1332
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_1332_작명하기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        // 문자열이 주어질 때
        // 접미사와 접두사 같은 길이들을 출력하라
        //
        // KMP
        // kmp 알고리즘을 통해 pi 배열을 구하면, 현재까지의 위치와 접두사 중 일치하는 길이를 통해
        // 문자열 일치 검사를 할 때, 탐색 거리를 줄인다.
        // 문자열의 길이를 n이라고 하자.
        // 모든 문자열은 스스로에 대해 접두사와 접미사가 같다.
        // 다음으로 접두사와 접미사가 같은 길이는 pi[n - 1]의 위치에 기록된다.
        // 마지막 문자가 일치하지 않을 경우, pi[n - 1]번째 문자를 비교하라는 뜻인데, 그 뜻은 앞의 pi[n - 1]개의 문자가 일치한다는 뜻이기 때문.
        // 그 다음은 pi[pi[n - 1] -1]]의 길이다.
        // 처음에 앞과 뒤의 pi[n - 1]개가 일치하는 상황이므로, 이번엔 처음의 pi[n-1]번째 문자 시점으로 돌아가는 거다.
        // 그렇게 계속해서 반복해서 일치하는 길이가 0이 될 때까지 찾아간다.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 주어지는 문자열
        String input = br.readLine();

        // kmp의 pi 배열
        int[] pi = new int[input.length()];
        int j = 0;
        for (int i = 1; i < pi.length; i++) {
            while (j > 0 && input.charAt(i) != input.charAt(j))
                j = pi[j - 1];

            if (input.charAt(i) == input.charAt(j))
                pi[i] = ++j;
        }

        // 스택을 통해 긴 길이부터 역추적
        Stack<Integer> stack = new Stack<>();
        // 처음엔 문자열 전체 길이도 접두사 = 접미사이다.
        stack.push(input.length());
        // 이전 pi 배열의 위치로 찾아나가며 길이를 기록한다.
        while (stack.peek() != 0)
            stack.push(pi[stack.peek() - 1]);
        stack.pop();

        // 스택에서 뽑아가며 답안 작성
        StringBuilder sb = new StringBuilder();
        sb.append(stack.pop());
        while (!stack.isEmpty())
            sb.append(" ").append(stack.pop());
        // 출력
        System.out.println(sb);
    }
}