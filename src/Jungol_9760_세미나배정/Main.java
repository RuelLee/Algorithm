/*
 Author : Ruel
 Problem : Jungol 9760번 세미나 배정
 Problem address : https://jungol.co.kr/problem/9760
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_9760_세미나배정;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // n개의 세미나가 각각 t일 동안 개최된다.
        // 각 세미나마다 외부전문가의 특강이 하루 진행되고, 가능한 날짜들이 n개 주어진다.
        // 이때, 총 기간 동안 몇 회의실을 빌려야 모든 세미나를 진행할 수 있는가?
        //
        // 이분 탐색 문제
        // 먼저 그리디하게, 우선순위큐에 세미나들을 담아가며 최대 회의실의 개수를 찾으려 했지만
        // 4 2
        // 2 3 4 4와 같은 반례에 무너졌다.
        // 그리디하게 담을 경우, 첫번째 회의실에 1 2 그리고 3 4 세미나가 진행되며 남은 4 4를 진행하기 위해
        // 2개의 회의실을 더 빌려 총 3개의 회의실을 사용하게 된다.
        // 하지만 정답은
        // 첫 회의실에 1 2, 그리고 세번째 세미나를 담아 3 4
        // 두번째 회의실에 2 3, 그리고 네번째 세미나를 담아 4 5
        // 총 2개의 회의실로 모든 세미나를 진행할 수 있다.
        // 따라서 이는 그리디 문제로 풀면 안되고 이분탐색을 통해 풀어야한다.
        // 이분 탐색을 통해, 최대 몇 개의 회의실이 필요한지를 따져가며 푼다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 세미나, 각 세미나별 개최 기간 t
        int n = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        // 세미나들
        int[] array = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            array[i] = Integer.parseInt(st.nextToken());
        // 오름차순 정렬
        Arrays.sort(array);

        // 이분 탐색
        int start = 1;
        int end = n;
        while (start < end) {
            int mid = (start + end) / 2;
            // mid개의 회의실에 모든 세미나를 진행할 수 있는가.
            if (possible(mid, array, t))
                end = mid;
            else
                start = mid + 1;
        }
        // 답 출력
        System.out.println(end);
    }

    // rooms개의 회의실로 모든 세미나를 진행할 수 있는지 판별
    static boolean possible(int rooms, int[] array, int t) {
        // 우선순위큐
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int i = 0; i < array.length; i++) {
            // 회의실 비었다면, 우선적으로 모든 세미나를 빈 회의실에 배정
            if (priorityQueue.size() < rooms)
                priorityQueue.offer(Math.max(t, array[i]) + 1);
            else {
                // 이제 모든 회의실이 찼다면, 가장 일찍 끝나는 회의실부터 다시 세미나를 배정
                int min = priorityQueue.poll();
                // 중간에 회의실을 배정하지 못하는 세미나가 생긴다면 false 반환
                if (min > array[i])
                    return false;
                else
                    priorityQueue.offer(Math.max(min + t - 1, array[i]) + 1);
            }
        }
        // 모두 배정할 수 있었다면 true 반환
        return true;
    }
}