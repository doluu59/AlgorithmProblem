package JAVA._Practice;

/**
 * [PG] 연속부분수열합의개수 | 연습 · Lv.2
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
import java.util.*;

public class PG_lv2_연습_연속부분수열합의개수 {

	class Solution {
		public int solution(int[] elements) {
			Set<Integer> sumSet = new HashSet<>();
			int n = elements.length;

			// 1. 부분 수열의 길이 (1 ~ n)
			for (int len = 1; len <= n; len++) {
				// 2. 시작 인덱스 (0 ~ n - 1)
				for (int start = 0; start < n; start++) {
					int sum = 0;
					// 원형 수열 처리를 위해 나머지 연산(%) 사용
					for (int i = 0; i < len; i++) {
						sum += elements[(start + i) % n];
					}
					sumSet.add(sum);
				}
			}

			return sumSet.size();
		}
	}
}
