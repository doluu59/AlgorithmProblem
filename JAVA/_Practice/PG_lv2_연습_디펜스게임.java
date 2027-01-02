package JAVA._Practice;

/**
 * [PG] 디펜스게임 | 연습 · Lv.2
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

public class PG_lv2_연습_디펜스게임 {

	class Solution {
		public int solution(int n, int k, int[] enemy) {
			PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
			int remain = n;
			int card = k;

			for (int i = 0; i < enemy.length; i++) {
				remain -= enemy[i];
				pq.offer(enemy[i]);

				if (remain < 0) {
					if (card > 0 && !pq.isEmpty()) {
						remain += pq.poll();
						card--;
					} else {
						return i;
					}
				}
			}

			return enemy.length;
		}
	}

}
