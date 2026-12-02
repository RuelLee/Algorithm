/*
 Author : Ruel
 Problem : Jungol 14675번 DA 정렬
 Problem address : https://jungol.co.kr/problem/14675
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_14675_DA정렬;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // p개의 테스트 케이스가 주어진다.
        // 각 케이스마다 케이스의 번호 k와 수열의 크기 n이 주어진다.
        // 그리고 수열이 주어진다.
        // 각 수열에서 연산을 통해
        // 한 원소를 선택 -> 제거 -> 가장 끝에 추가를 할 수 있다.
        // 행렬을 정렬하는데 필요한 최소 연산의 수는?
        //
        // 스택 문제
        // 연산을 통해 큰 값들을 순서에 따라 뒤에 보내며 정렬할 수 있다.
        // 그렇다면 연산을 하지 않아도 되는 수를 골라야한다.
        // 수를 뒤로만 보낼 수 있으므로,
        // 앞에서부터 수들을 살펴보며, 스택에 단조 증가 스택으로 채운다.
        // 단 한 번 버렸던 수들 중 최솟값을 기록하고, 그 수보다 더 큰 수가 스택 안에 올 수는 없다.
        // 한 번 버린 수는 이미 뒤로 가 있기 때문에 한 번 버린 수보다 더 큰 수들은 반드시 연산을 해야한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // p개의 테스트 케이스
        int p = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        for (int testCase = 0; testCase < p; testCase++) {
            st = new StringTokenizer(br.readLine());
            // 케이스 번호 k, 수열의 크기 n
            int k = Integer.parseInt(st.nextToken());
            int n = Integer.parseInt(st.nextToken());

            // 스택
            Stack<Integer> stack = new Stack<>();
            // 한 번 버린 수들 중 최솟값
            int discardMin = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                // 10개마다 수를 끊어 입력 받는다.
                if (i % 10 == 0)
                    st = new StringTokenizer(br.readLine());
                // 입력받은 수
                int num = Integer.parseInt(st.nextToken());
                // 버린 수보다 더 큰 경우, 무조건 연산을 해야하므로 제외
                if (discardMin < num)
                    continue;

                // num보다 더 큰 수가 스택에 있는지 보며, 최솟값 갱신
                while (!stack.isEmpty() && stack.peek() > num)
                    discardMin = Math.min(discardMin, stack.pop());
                // 해당 수를 스택에 추가.
                stack.push(num);
            }

            // 스택에 들어있는 수들을 제외한 나머지 수들을 한 번씩 뽑아가며 연산해야한다.
            sb.append(k).append(" ").append(n - stack.size()).append("\n");
        }
        System.out.print(sb);
    }
}