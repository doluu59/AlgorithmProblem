package JAVA._Practice;

/**
 * [PG] 테이블해시함수 | 연습 · Lv.2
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

public class PG_lv2_연습_테이블해시함수 {

	class Solution {
		public int solution(int[][] data, int col, int row_begin, int row_end) {
			final int targetCol = col - 1;

			Arrays.sort(data, (a, b) -> {
				if (a[targetCol] != b[targetCol]) {
					return Integer.compare(a[targetCol], b[targetCol]);
				}
				return Integer.compare(b[0], a[0]);
			});

			int answer = 0;
			for (int i = row_begin; i <= row_end; i++) {
				int s = 0;
				for (int value : data[i - 1]) {
					s += value % i;
				}
				answer ^= s;
			}

			return answer;
		}
	}

}
