/*
 Author : Ruel
 Problem : Jungol 3406번 발전소 짓기
 Problem address : https://jungol.co.kr/problem/3406
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3406_발전소짓기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 직선 위에 n개의 도시가 주어지며, 각 인근 도시 간의 거리는 1이다.
        // 각 도시마다 발전소 건설 가능 여부가 주어지며, 건설 위치로부터 거리가 k미만인 도시에 전력을 공급할 수 있다.
        // 필요한 최소 발전소의 수는?
        //
        // 그리디 문제
        // 현재 전력 공급이 안되는 도시를 골라, 해당 도시로부터 k - 1만큼 오른쪽으로 떨어진 도시에서부터
        // 발전소 건설 가능 여부를 따지며 내려온다.
        // 만약 내려가다, 왼쪽으로 (k - 1) 이상 내려가게되면 해당 마을에 전력 공급이 불가능한 경우가 된다.
        // 범위 내에 건설이 가능했다면, 건설하고, 발전소 건설 마을부터 k만큼 떨어진 마을에서부터 다시 탐색한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // n개의 마을, 발전소의 전력 공급 거리 k 미만.
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // 각 마을 발전소 건설 가능 여부
        int[] possible = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            possible[i] = Integer.parseInt(st.nextToken());

        // 현재 위치
        int currentLoc = 0;
        // 발전소의 개수
        int ans = 0;
        // 범위 내에서 계속 반복
        while (currentLoc < n) {
            // currentLoc에 전력을 공급하기 위해선
            // currentLoc - (k - 1)과 current + (k - 1) 범위 내엔 발전소를 건설해야한다.
            // 다음 건설 가능한 최대 위치
            int nextPlant = Math.min(n - 1, currentLoc + k - 1);
            // 발전소가 건설되야하는 최소 위치
            int leftLimit = Math.max(0, currentLoc - (k - 1));
            while (nextPlant >= leftLimit && possible[nextPlant] == 0)
                nextPlant--;
            // 만약 발전소가 최소 건설 위치까지 건설이 안되는 경우. 불가능
            if (nextPlant < leftLimit) {
                ans = -1;
                break;
            }

            // 건설 가능하다면 해당 위치에 발전소 건설
            ans++;
            // 다음 전력 미공급 마을에서 탐색
            currentLoc = nextPlant + k;
        }
        // 발전소 건설 개수 출력
        System.out.println(ans);
    }
}