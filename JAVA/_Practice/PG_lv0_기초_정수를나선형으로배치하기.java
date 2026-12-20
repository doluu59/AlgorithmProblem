package JAVA._Practice;

/**
 * [PG] 정수를나선형으로배치하기 | 기초 · Lv.0
 *
 * @category 
 * @algorithm 
 *
 * @implNote
 * - 문제 요약   : 
 * - 풀이 전략   : 
 * - 시간 복잡도 : O()
 * - 탐구 과정 (생략 가능)
 *
 * @author   ysyoo
 * @see      <a href="">Problem Link</a>
 */
 
public class PG_lv0_기초_정수를나선형으로배치하기 {
	class Solution {
		public int[][] solution(int n) {
			int[][] arr = new int[n][n];
			int num = 1;
			int top = 0, bottom = n - 1;
			int left = 0, right = n - 1;

			while (top <= bottom && left <= right) {
				// 1. 왼쪽 -> 오른쪽
				for (int i = left; i <= right; i++) {
					arr[top][i] = num++;
				}
				top++;

				// 2. 위쪽 -> 아래쪽
				for (int i = top; i <= bottom; i++) {
					arr[i][right] = num++;
				}
				right--;

				// 3. 오른쪽 -> 왼쪽 (남은 행이 있을 때만)
				if (top <= bottom) {
					for (int i = right; i >= left; i--) {
						arr[bottom][i] = num++;
					}
					bottom--;
				}

				// 4. 아래쪽 -> 위쪽 (남은 열이 있을 때만)
				if (left <= right) {
					for (int i = bottom; i >= top; i--) {
						arr[i][left] = num++;
					}
					left++;
				}
			}

			return arr;
		}
	}
}
