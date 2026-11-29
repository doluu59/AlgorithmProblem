package JAVA._Practice;

/**
 * [PG] 롤케이크자르기 | 연습 · Lv.2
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
public class PG_lv2_연습_롤케이크자르기 {

	class Solution {
		public int solution(int[] topping) {
			int n = topping.length;
			int[] left = new int[n];
			int[] right = new int[n];

			HashSet<Integer> leftSet = new HashSet<>();
			for (int i = 0; i < n; i++) {
				leftSet.add(topping[i]);
				left[i] = leftSet.size();
			}
			HashSet<Integer> rightSet = new HashSet<>();
			for (int i = n-1; i >= 0; i--) {
				rightSet.add(topping[i]);
				right[i] = rightSet.size();
			}

			int cnt = 0;
			for (int i = 0; i < n-1; i++) {
				if (left[i] == right[i+1]) {
					cnt++;
				}
			}
			return cnt;
		}
	}
}
