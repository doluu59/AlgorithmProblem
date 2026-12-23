package JAVA._Practice;

/**
 * [PG] 숫자변환하기 | 연습 · Lv.2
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

public class PG_lv2_연습_숫자변환하기 {

	class Solution {
		public int solution(int x, int y, int n) {
			int INF = 1_000_000_000;
			int[] dp = new int[y + 1];
			Arrays.fill(dp, INF);
			dp[x] = 0;

			for (int i = x; i <= y; i++) {
				if (dp[i] == INF) continue;

				if (i + n <= y) {
					dp[i + n] = Math.min(dp[i + n], dp[i] + 1);
				}
				if ((long) i * 2 <= y) {
					dp[i * 2] = Math.min(dp[i * 2], dp[i] + 1);
				}
				if ((long) i * 3 <= y) {
					dp[i * 3] = Math.min(dp[i * 3], dp[i] + 1);
				}
			}

			return dp[y] == INF ? -1 : dp[y];
		}
	}

}
