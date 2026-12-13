/*
 Author : Ruel
 Problem : Jungol 1824번 스도쿠
 Problem address : https://jungol.co.kr/problem/1824
 Git hub : https://github.com/RuelLee
 Mail Address : lunaticmoonlight@gmail.com
*/

package Jungol_1824_스도쿠;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static boolean[][] row, col, box;

    public static void main(String[] args) throws IOException {
        // 가로, 세로 9칸의 스도쿠가 주어진다.
        // 각 가로, 세로, 3 x 3 크기의 박스 내에 1 ~ 9까지가 한번씩만 등장하게끔 하고자 한다.
        // 0 ~ 9까지의 수가 주어지며, 0은 빈 칸을 나타낸다.
        // 빈 칸을 채워 스도쿠를 완성하라
        //
        // 브루트 포스, 백트래킹 문제
        // 각 행, 열, 박스에 등장한 수들을 표시하고,
        // dfs를 통해 백트래킹하며, 세 조건에 부합하는 수들을 담아본다.

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 각 행, 열, 박스에 등장 수를 표시
        row = new boolean[9][10];
        col = new boolean[9][10];
        box = new boolean[9][10];
        StringTokenizer st;
        // 주어지는 스도쿠
        int[][] sudoku = new int[9][9];
        for (int i = 0; i < sudoku.length; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < sudoku[i].length; j++) {
                int area = i / 3 * 3 + j / 3;

                sudoku[i][j] = Integer.parseInt(st.nextToken());
                row[i][sudoku[i][j]] = true;
                col[j][sudoku[i][j]] = true;
                box[area][sudoku[i][j]] = true;
            }
        }

        // idx 0번부터 진행
        findAnswer(0, sudoku);
        // 답 작성
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sudoku.length; i++) {
            sb.append(sudoku[i][0]);
            for (int j = 1; j < sudoku[i].length; j++)
                sb.append(" ").append(sudoku[i][j]);
            sb.append("\n");
        }
        // 출력
        System.out.print(sb);
    }

    // idx번째 차례
    static boolean findAnswer(int idx, int[][] sudoku) {
        // 끝까지 도착했다면 true 반환
        if (idx == 9 * 9)
            return true;

        // 현재 위치 계산
        int r = idx / 9;
        int c = idx % 9;
        int area = r / 3 * 3 + c / 3;
        // 현재 칸이 0이 아닌 경우, 다음 칸으로 진행
        if (sudoku[r][c] != 0)
            return findAnswer(idx + 1, sudoku);

        // 0인 경우, 행, 열, 박스 조건을 살펴보며 부합하는 수를 하나씩 시도
        for (int i = 1; i <= 9; i++) {
            // i가 세 조건에 부합하는 경우
            if (!row[r][i] && !col[c][i] && !box[area][i]) {
                row[r][i] = true;
                col[c][i] = true;
                box[area][i] = true;
                sudoku[r][c] = i;

                // 그리고 파생되는 결과 또한 true가 돌아온다면 true 반환
                if (findAnswer(idx + 1, sudoku))
                    return true;

                // 아닌 경우 등장 여부, 스도쿠 칸 복구
                row[r][i] = false;
                col[c][i] = false;
                box[area][i] = false;
                sudoku[r][c] = 0;
            }
        }
        // 위에서 return true로 탈출하지 못했다면
        // 남은 어떤 수로도 현재는 불가능한 경우. false 반환해 백트래킹한다.
        return false;
    }
}