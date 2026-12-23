/*
 Author : Ruel
 Problem : Jungol 3798번 말굽 (Horseshoes)
 Problem address : https://jungol.co.kr/problem/3798
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_3798_말굽_Horseshoes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static int n;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        // 연속된 (로 된 문자열과 같은 길이의 연속된 )로 된 문자열로 이루어진 문자열을
        // 완벽하게 균형 잡힌 문자열이라고 부른다.
        // n * n 크기에 ( 혹은 )이 주어진다.
        // 좌측 상단 모서리에서 시작하여, 상하좌우 한 칸씩 이동하며 문자를 줍고, 이를 이어붙였을 때
        // 가질 수 있는 완벽하게 균형 잡힌 문자열의 최대 길이는?
        //
        // 브루트 포스, 백트래킹 문제
        // n이 최대 5로 작게 주어지므로, 직접 모든 경우에 대해 브루트 포스로 구한다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // n * n 크기의 격자
        n = Integer.parseInt(br.readLine());

        // 주어진 맵
        char[][] map = new char[n][];
        for (int i = 0; i < n; i++)
            map[i] = br.readLine().toCharArray();

        int ans = 0;
        // 첫 칸이 (로 시작하는 경우에만 시작.
        if (map[0][0] == '(')
            ans = findAnswer(0, 0, 1, 0, map, new boolean[n][n]);
        System.out.println(ans);
    }

    // 현재 위치 r, c, 초반부 문자열의 길이 startLength, 후반부의 문자열 길이 endLength
    // 맵 map, 방문 체크 visited
    static int findAnswer(int r, int c, int startLength, int endLength, char[][] map, boolean[][] visited) {
        // 초반부와 후반부의 길이가 같아진 경우
        // 해당 길이의 합을 반환
        if (startLength == endLength)
            return startLength + endLength;

        // 방문 체크
        visited[r][c] = true;
        // 현 상태에서 파생될 수 있는 최대 길이를 계산
        int max = 0;
        // 사방탐색
        for (int d = 0; d < 4; d++) {
            int nextR = r + dr[d];
            int nextC = c + dc[d];

            // 맵의 범위를 벗어나지 않고, 미방문 칸인 경우
            if (checkArea(nextR, nextC) && !visited[nextR][nextC]) {
                // 후반부가 시작 안했고, ( 문자인 경우
                // startLength를 증가시키며 초반부를 증가시키는 탐색을 계속.
                // 받아온 리턴값을 max에 반영
                if (endLength == 0 && map[nextR][nextC] == '(')
                    max = Math.max(max, findAnswer(nextR, nextC, startLength + 1, endLength, map, visited));
                else if (map[nextR][nextC] == ')')      // 그 외의 ) 문자인 경우. 후반부를 증가시키는 탐색.
                    max = Math.max(max, findAnswer(nextR, nextC, startLength, endLength + 1, map, visited));
            }
        }
        // 방문 체크 해제
        visited[r][c] = false;
        // 구한 최대 길이 반환
        return max;
    }

    // 범위 체크
    static boolean checkArea(int row, int col) {
        return row >= 0 && row < n && col >= 0 && col < n;
    }
}