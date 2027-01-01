/*
 Author : Ruel
 Problem : Jungol 6327번 스택 수열
 Problem address : https://jungol.co.kr/problem/6327
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_6327_스택수열;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 수가 주어진다.
        // 순서대로 스택에 담거나 꺼내, 오름차순으로 정렬할 수 있다면
        // 스택에 한 연산들을, 그렇지 못한다면 -1을 출력한다.
        //
        // 스택 문제
        // 매 글자마다, 스택에 담고, 꺼낼 차례인 수가 최상단에 왔는지를 계속 비교해주면 된다.
        // 마지막에 도달했음에도 스택이 비어있지 않다면 불가능한 경우.
        // 스택이 비어있다면 차례대로 한 행동들을 출력한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 주어지는 n개의 수
        int n = Integer.parseInt(br.readLine());

        int[] a = new int[n];
        String s = br.readLine();
        for (int i = 0; i < n; i++)
            a[i] = s.charAt(i) - '0';

        // 스택
        Stack<Integer> stack = new Stack<>();
        // 꺼낼 순서
        int order = 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length; i++){
            // 일단 스택에 담고
            sb.append("push").append("\n");
            stack.push(a[i]);
            // 스택 최상단의 수가 꺼낼 차례의 수가 왔는지 확인.
            while (!stack.isEmpty() && stack.peek() == order) {
                // 왔다면 꺼내주며 order 증가
                sb.append("pop").append("\n");
                stack.pop();
                order++;
            }
        }
        // 최종적으로 스택이 비었다면, 정렬이 완료됐으므로 해당 행동들을 출력
        // 그렇지 않다면 -1을 출력
        System.out.println(stack.isEmpty() ? sb : -1);
    }
}