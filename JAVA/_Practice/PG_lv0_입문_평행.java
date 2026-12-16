package JAVA._Practice;

/**
 * [PG] 평행 | 입문 · Lv.0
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
 
public class PG_lv0_입문_평행 {
	class Solution {
		public int solution(int[][] dots) {
			if (isParallel(dots[0], dots[1], dots[2], dots[3])) return 1;
			if (isParallel(dots[0], dots[2], dots[1], dots[3])) return 1;
			if (isParallel(dots[0], dots[3], dots[1], dots[2])) return 1;
			return 0;
		}

		private boolean isParallel(int[] a, int[] b, int[] c, int[] d) {
			long dy1 = (long) b[1] - a[1];
			long dx1 = (long) b[0] - a[0];
			long dy2 = (long) d[1] - c[1];
			long dx2 = (long) d[0] - c[0];
			return dy1 * dx2 == dy2 * dx1;
		}
	}
}
