package JAVA._Practice;

/**
 * [PG] 124나라의숫자 | 연습 · Lv.2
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
 
public class PG_lv2_연습_124나라의숫자 {
	class Solution {
		public String solution(int n) {
			String[] numbers = {"4", "1", "2"};
			StringBuilder sb = new StringBuilder();

			while (n > 0) {
				int remainder = n % 3;
				if (remainder == 0) {
					n--;
				}
				sb.append(numbers[remainder]);
				n /= 3;
			}

			return sb.reverse().toString();
		}
	}
}
