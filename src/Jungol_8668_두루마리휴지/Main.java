/*
 Author : Ruel
 Problem : Jungol 8668번 두루마리 휴지
 Problem address : https://jungol.co.kr/problem/8668
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8668_두루마리휴지;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 1 ~ n번까지 n개의 휴지로 구성된 두루마리 휴지가 주어진다.
        // 각 휴지 칸에는 정해진 흡수력이 주어진다. 최대 -10^10부터 10^10으로 주어진다.
        // 1 ~ k까지의 휴지 중 원하는 칸을 선택해 흡수력이 t이상 되게끔 만들고자 한다.
        // 이 때, 사용하는 휴지와 사용하지 않는 휴지 개수 중 더 많은 값의 최솟값은?
        //
        // 우선순위큐 문제
        // 두 개의 우선순위큐를 통해 사용한 휴지와 사용하지 않은 휴지를 관리해야한다.
        // 사용한 휴지들은 최소힙으로 가장 작은 흡수력을 갖는 휴지를 우선적으로 뺄 수 있어야하고
        // 사용하지 않은 휴지들은 최대힙으로 가장 흡수력이 높은 휴지를 우선적으로 뺄 수 있어야한다.
        // 두 우선순위큐를 바탕으로, k개의 휴지들 중 사용한 휴지, 사용하지 않은 휴지의 개수를 균형을 맞춰
        // t이상의 흡수력을 갖는 경우를 찾는다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n칸의 휴지, 원하는 흡수력 t
        int n = Integer.parseInt(st.nextToken());
        long t = Long.parseLong(st.nextToken());
        
        // 각 휴지 칸
        long[] papers = new long[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            papers[i] = Long.parseLong(st.nextToken());

        // 사용한 휴지와 사용하지 않은 휴지
        // 사용한 휴지는 최소힙, 사용하지 않은 휴지는 최대힙
        PriorityQueue<Long> selected = new PriorityQueue<>();
        PriorityQueue<Long> notSelected = new PriorityQueue<>(Comparator.reverseOrder());
        // t이상의 흡수력을 만족하며, 사용한 휴지와 사용하지 않은 휴지 개수 중 더 많은 것의 최솟값
        int ans = Integer.MAX_VALUE;
        // 현재 사용한 휴지의 흡수력 합
        long sum = 0;
        for (int i = 0; i < n; i++) {
            // i번 휴지가 흡수력이 양수인 경우
            if (papers[i] > 0) {
                // 아직 흡수력 합이 t 미만인 경우, 무조건 사용
                if (sum < t) {
                    sum += papers[i];
                    selected.offer(papers[i]);
                } else if (papers[i] > selected.peek()) {
                    // 흡수력이 t이상이지만, 사용한 휴지의 최소 흡수력보다 i번째 휴지가 더 흡수력이 큰 경우
                    // 교체
                    sum += (papers[i] - selected.peek());
                    notSelected.offer(selected.poll());
                    selected.offer(papers[i]);
                } else      // 그 외의 경우는 선택하지 않는다.
                    notSelected.offer(papers[i]);
            } else  // 흡수력이 음수인 경우도 선택하지 않는다.
                notSelected.offer(papers[i]);

            // 사용한 휴지와 사용하지 않은 휴지의 균형을 맞춘다.
            // 사용한 휴지의 개수가 현재 살펴본 전체 크기의 반을 초과하는 경우
            // 사용한 휴지를 줄이더라도 t 이상을 만족할 수 있는지 확인.
            while (selected.size() > (i + 2) / 2 && sum - selected.peek() >= t) {
                sum -= selected.peek();
                notSelected.offer(selected.poll());
            }
            // 사용하지 않은 휴지의 개수가 현재 살펴본 전체 크기의 반을 초과하는 경우
            // 사용하지 않은 휴지를 사용하더라도 t 이상을 만족할 수 있는지 확인
            while (notSelected.size() > (i + 2) / 2 && sum + notSelected.peek() >= t) {
                sum += notSelected.peek();
                selected.offer(notSelected.poll());
            }

            // 흡수력이 t이상인 경우
            // 사용한 휴지와 사용하지 않은 휴지들 중 더 큰 값을 ans와 비교하여 더 적은 값을 남긴다.
            if (sum >= t)
                ans = Math.min(ans, Math.max(selected.size(), notSelected.size()));
        }
        // ans가 초기값인 경우, 불가능하므로 -1을 출력
        // 그 외의 경우 ans 값 출력
        System.out.println(ans == Integer.MAX_VALUE ? -1 : ans);
    }
}