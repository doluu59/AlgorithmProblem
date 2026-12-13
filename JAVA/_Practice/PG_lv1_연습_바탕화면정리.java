package JAVA._Practice;

/**
 * [PG] 바탕화면정리 | 연습 · Lv.1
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
 
public class PG_lv1_연습_바탕화면정리 {
	class Solution {
		public int[] solution(String[] wallpaper) {
			int minRow = Integer.MAX_VALUE;
			int minCol = Integer.MAX_VALUE;
			int maxRow = Integer.MIN_VALUE;
			int maxCol = Integer.MIN_VALUE;

			for (int i = 0; i < wallpaper.length; i++) {
				for (int j = 0; j < wallpaper[i].length(); j++) {
					if (wallpaper[i].charAt(j) == '#') {
						minRow = Math.min(minRow, i);
						minCol = Math.min(minCol, j);
						maxRow = Math.max(maxRow, i);
						maxCol = Math.max(maxCol, j);
					}
				}
			}

			return new int[]{minRow, minCol, maxRow + 1, maxCol + 1};
		}
	}
}
