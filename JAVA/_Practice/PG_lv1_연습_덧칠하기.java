package JAVA._Practice;

/**
 * [PG] 덧칠하기 | 연습 · Lv.1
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
public class PG_lv1_연습_덧칠하기 {

	class Solution {
		public int solution(int n, int m, int[] section) {
			int answer = 1;
			// 한 번에 칠할 수 있는 페인트 영역
			int end = section[0] + m - 1;

			for (int point : section) {
				// point가 한 번에 칠할 수 있는 영역보다 크면
				if (point > end) {
					// 한 번더 칠하기
					answer++;
					// 한 번에 칠할 수 있는 영역 갱신
					end = point + m - 1;
				}
			}

			return answer;
		}
	}
}
