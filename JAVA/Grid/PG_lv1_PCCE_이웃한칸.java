package JAVA.Grid;

/**
 * [PG] 이웃한 칸 | PCCE · Lv.1
 *
 * @category Grid
 * @algorithm Direction Vector, Neighbor Search
 *
 * @implNote
 * - 문제 요약   : 주어진 좌표의 상하좌우에 위치한 칸 중 같은 색상의 칸 개수 구하기
 * - 풀이 전략   : 방향 벡터를 활용하여 인접 좌표를 계산하고,
 *                격자 범위 검사 및 색상 비교를 통해 조건을 만족하는 칸 카운트
 * - 시간 복잡도 : O(1) - 인접한 4개의 칸만 탐색
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/250125">이웃한 칸</a>
 */

public class PG_lv1_PCCE_이웃한칸 {
	static class Solution {
		private int n, m;
		private static final int[][] DELTA = { {0, 1}, {0, -1}, {1, 0}, {-1, 0} };

		public int solution(String[][] board, int h, int w) {
			int answer = 0;
			n = board.length;
			m = board[0].length;

			String color = board[h][w];
			for (int[] d: DELTA) {
				int ni = h + d[0];
				int nj = w + d[1];

				if (!isValid(ni, nj)) continue;		// 맵 범위 체크

				if (color.equals(board[ni][nj])) answer++;	// 같은 색인지 확인
			}

			return answer;
		}

		boolean isValid(int y, int x) {
			return y >= 0 && y < n && x >= 0 && x <m;
		}
	}
}
