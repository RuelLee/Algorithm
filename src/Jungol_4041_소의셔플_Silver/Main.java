/*
 Author : Ruel
 Problem : Jungol 4041번 소의 셔플 (Silver)
 Problem address : https://jungol.co.kr/problem/4041
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_4041_소의셔플_Silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n마리의 소가 주어지며, 각 i위치에 위치한 소는 ai의 위치로 이동한다.
        // 여러 위치의 소들이 같은 위치에 합쳐질 수 있고, 한 번에 이동한다.
        // 매번 이동하는 순간마다 소가 한 마리 이상 존재하는 위치의 수는?
        //
        // dfs, 그래프 탐색, 스택 문제
        // 강한 연결 요소가 떠올랐다.
        // 하지만 간단히 dfs만으로도 가능할 것 같다.
        // 1번부터 순차적으로 ai의 위치로 이동하며, 사이클을 발견하면, 해당 사이클에 포함된 위치들을 꺼내며 세어준다.
        // 사이클이 발생한다 = 항상 그 위치에 소가 존재한다랑 같은 말이 되기 때문.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n마리의 소.
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        // i번 위치의 소는 ai번 위치로 이동한다.
        int[] a = new int[n + 1];
        for (int i = 1; i <= n; i++)
            a[i] = Integer.parseInt(st.nextToken());

        // 방문 체크
        boolean[] visited = new boolean[n + 1];
        // 스택에 포함 여부
        boolean[] stacked = new boolean[n + 1];
        Stack<Integer> stack = new Stack<>();
        // 항상 소가 존재하는 자리의 수.
        int cnt = 0;
        for (int i = 1; i <= n; i++) {
            // 이미 다른 탐색에 의해 방문했다면 건너뛴다.
            if (visited[i])
                continue;

            // i번을 집어넣고, a[stack.peek()]로 계속 이동해나간다.
            stack.push(i);
            stacked[i] = true;
            // 방문했거나, 스택에 담긴 번호를 만날 때까지
            while (!visited[a[stack.peek()]] && !stacked[a[stack.peek()]]) {
                stacked[a[stack.peek()]] = true;
                stack.push(a[stack.peek()]);
            }

            // 만약 방문했던 노드가 아니라 스택에 담긴 번호라면
            // 해당 번호까지의 사이클을 발견.
            if (!visited[a[stack.peek()]]) {
                // to까지 꺼내가며 사이클에 체크
                int to = a[stack.peek()];
                while (stack.peek() != to) {
                    // 방문 체크 및 스택 포함 여부 해제
                    visited[stack.peek()] = true;
                    stacked[stack.pop()] = false;
                    // 개수 정산
                    cnt++;
                }
                // 마지막 to 노드도 계산
                visited[stack.peek()] = true;
                stacked[stack.pop()] = false;
                cnt++;
            }

            // 나머지 노드들은 방문 체크만 하고 제거
            while (!stack.isEmpty())
                visited[stack.pop()] = true;
        }
        // 답 출력
        System.out.println(cnt);
    }
}