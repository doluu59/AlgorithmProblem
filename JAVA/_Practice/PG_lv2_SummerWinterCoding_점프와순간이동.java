package JAVA._Practice;

/**
 * [PG] 점프와순간이동 | SummerWinterCoding · Lv.2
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

public class PG_lv2_SummerWinterCoding_점프와순간이동 {

	public class Solution {
		public static int solution(int n) {
			int ans = 0;
			while (n > 0) {
				if (n % 2 == 1) {
					ans += 1;
				}
				n /= 2;
			}
			return ans;
		}
	}
}
