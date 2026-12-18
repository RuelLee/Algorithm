/*
 Author : Ruel
 Problem : Jungol 25505번 마감일 정하기
 Problem address : https://jungol.co.kr/problem/25505
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_25505_마감일정하기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    static int[] next;

    public static void main(String[] args) throws IOException {
        // n개의 과제에 대해 마감일 d, 점수 s가 주어진다.
        // 가능한 높은 점수를 얻고자할 때, 그 점수는?
        //
        // 그리디, 정렬, 경로 단축 문제
        // 우선순위큐로 가능한 과제들을 관리해나가며 가장 마지막 날부터,
        // 배치 가능한 가장 높은 점수의 과제를 배치해나간다.
        // 혹은
        // 가장 높은 점수의 과제부터 가능한 가장 늦은 날짜에 배치해나간다.
        // 이 때 가장 늦은 날짜는 분리 집합에서의 경로 단축을 사용한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n개의 과제
        int n = Integer.parseInt(br.readLine());
        int[][] homeworks = new int[n][2];
        StringTokenizer st;
        for (int i = 0; i < homeworks.length; i++) {
            st = new StringTokenizer(br.readLine());
            homeworks[i][0] = Integer.parseInt(st.nextToken());
            homeworks[i][1] = Integer.parseInt(st.nextToken());
        }
        // 점수에 따라 정렬
        Arrays.sort(homeworks, Comparator.comparingInt(o -> o[1]));

        // 가능한 날짜.
        // 처음엔 자기 자신을 가르킴
        next = new int[200_001];
        for (int i = 1; i < next.length; i++)
            next[i] = i;

        long sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            // day 이전에 빈 날을 찾는다.
            int day = findNextDay(homeworks[i][0]);
            // 없다면 건너뜀.
            if (day == 0)
                continue;
            // 있다면 해당 과제를 수행
            sum += homeworks[i][1];
            // day는 빈 날이 아니므로, 하나 이른 날을 가르킴
            next[day] = day - 1;
        }
        // 답 출력
        System.out.println(sum);
    }

    // day보다 같거나 이른 비어있는 날을 찾는다.
    static int findNextDay(int day) {
        // day가 비어있는 경우, 해당 값 반환
        if (next[day] == day)
            return day;
        // 안 비어있는 경우, 경로 단축을 해가며, 빈 날을 찾음.
        return next[day] = findNextDay(next[day]);
    }
}