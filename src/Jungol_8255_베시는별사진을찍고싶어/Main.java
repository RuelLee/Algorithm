/*
 Author : Ruel
 Problem : Jungol 8255번 베시는 별 사진을 찍고 싶어!
 Problem address : https://jungol.co.kr/problem/8255
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_8255_베시는별사진을찍고싶어;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // n * n 크기의 사진이 주어진다.
        // 각 칸에는 별 혹은 빈 공간이 표시된다.
        // 일정 시간이 지나 오른쪽으로 a칸, 아래로 b칸씩 별들이 이동하였다. 그 과정에서 몇몇 별은 사라지기도 했다.
        // 이 때의 사진을 찍어, 이전 사진과 겹쳐버렸다.
        // 각 칸은 W, G, B으로 표시되며
        // B는 두 사진에서 별이 찍힌 곳, G는 둘 중 하나만 별이 찍힌 곳, W는 둘 다 빈공간이었던 곳을 나타낸다.
        // 두번째 사진에 새로 찍힌 별은 없다고 한다.
        // 겹쳐진 사진이 주어질 때, 가능한 최소한 별의 개수를 구하라
        //
        // 애드 혹, 그리디 문제
        // 먼저 (i, j)칸에 B가 찍혔다면 반드시, 둘 사진 모두에 (i, j)에 별이 찍혀야한다.
        // 이는 (i-b, j-a)칸에도 별이, (i, j)칸에도 별이 있었음을 의미하다.
        // 만약 (i-b, j-a)가 범위 밖이거나, W로 빈 공간이라면 불가능한 경우임을 뜻한다.
        // 그 후에 G를 살펴본다.
        // (i, j)에 G가 찍힌 경우는 첫사진에 (i-b, j-a)에 있던 별이 이동하여 두번째 사진에 찍힌 경우일 수 있다.
        // 이런 경우 별을 추가하지 않아도 되지만, 만약 (i-b, j-a)가 범위 밖이었다면 불가능하므로
        // 첫번째 사진 (i, j)위치에 반드시 별이 찍혀야한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 테스트케이스의 수
        int t = Integer.parseInt(br.readLine());
        StringTokenizer st;
        char[][] map;
        StringBuilder sb = new StringBuilder();
        for (int testCase = 0; testCase < t; testCase++) {
            st = new StringTokenizer(br.readLine());
            // 사진의 가로 세로 크기 n
            // 별들은 오른쪽으로 a, 아래로 b만큼 이동한다.
            int n = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // 이동 전과 후의 겹쳐진 사진
            map = new char[n][];
            for (int i = 0; i < n; i++)
                map[i] = br.readLine().toCharArray();

            // 별이 반드시 존재하는 곳
            boolean[][] fix = new boolean[n][n];
            boolean possible = true;
            for (int i = 0; i < n && possible; i++) {
                for (int j = 0; j < n && possible; j++) {
                    // B인 곳을 찾는다.
                    if (map[i][j] == 'B') {
                        // 만약 (i-b, j-a)가 범위 밖이거나, W라면 불가능한 경우.
                        // possible을 false 체크
                        if (i - b < 0 || j - a < 0 || map[i - b][j - a] == 'W')
                            possible = false;
                        else {
                            // 그 외의 경우
                            // (i-b, j-a), (i, j) 두 위치 모두 별이 있어야한다.
                            fix[i - b][j - a] = true;
                            fix[i][j] = true;
                        }
                    }
                }
            }

            // 그 다음으로 G의 칸을 찾는다.
            for (int i = 0; i < n && possible; i++) {
                for (int j = 0; j < n; j++) {
                    // G가 적힌 칸이며
                    if (map[i][j] == 'G') {
                        // 만약 (i-b, j-a)가 범위 밖이거나 고정된 별이 찍히지 않았다면
                        // 이동 전 사진의 (i, j) 위치에 별이 있어야한다.
                        if (i - b < 0 || j - a < 0 || !fix[i - b][j - a])
                            fix[i][j] = true;
                    }
                }
            }

            // fix를 보고 별의 개수를 센다.
            int cnt = 0;
            for (int i = 0; i < n && possible; i++) {
                for (int j = 0; j < n; j++)
                    cnt += fix[i][j] ? 1 : 0;
            }
            // 답 기록
            sb.append(possible ? cnt : -1).append("\n");
        }
        // 전체 답 출력
        System.out.print(sb);
    }
}