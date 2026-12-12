package JAVA._Practice;

/**
 * [PG] 체육복 | 연습 · Lv.1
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
 
public class PG_lv1_그리디_체육복 {
	class Solution {
		public int solution(int n, int[] lost, int[] reserve) {
			int[] clothes = new int[n + 1];

			for (int l : lost) {
				clothes[l]--;
			}
			for (int r : reserve) {
				clothes[r]++;
			}

			for (int i = 1; i <= n; i++) {
				if (clothes[i] == -1) {
					if (i > 1 && clothes[i - 1] == 1) {
						clothes[i]++;
						clothes[i - 1]--;
					} else if (i < n && clothes[i + 1] == 1) {
						clothes[i]++;
						clothes[i + 1]--;
					}
				}
			}

			int answer = 0;
			for (int i = 1; i <= n; i++) {
				if (clothes[i] >= 0) {
					answer++;
				}
			}
			return answer;
		}
	}
}
