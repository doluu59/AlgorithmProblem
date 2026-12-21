package JAVA._Practice;

/**
 * [PG] 공원 | PCCE · Lv.1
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

import java.util.Arrays;
public class PG_lv1_PCCE_공원 {

	class Solution {
		public int solution(int[] mats, String[][] park) {
			int rows = park.length;
			int cols = park[0].length;

			Arrays.sort(mats);

			for (int i = mats.length - 1; i >= 0; i--) {
				int size = mats[i];
				if (size > rows || size > cols) {
					continue;
				}

				for (int r = 0; r <= rows - size; r++) {
					for (int c = 0; c <= cols - size; c++) {
						if (canPlace(park, r, c, size)) {
							return size;
						}
					}
				}
			}

			return -1;
		}

		private boolean canPlace(String[][] park, int startRow, int startCol, int size) {
			for (int r = startRow; r < startRow + size; r++) {
				for (int c = startCol; c < startCol + size; c++) {
					if (!park[r][c].equals("-1")) {
						return false;
					}
				}
			}
			return true;
		}
	}
}
