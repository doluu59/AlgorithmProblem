package JAVA._Practice;

/**
 * [PG] 더맵게 | 힙 · Lv.2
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

public class PG_lv2_힙_더맵게 {

	class Solution {
		public int solution(int[] scoville, int K) {
			int answer = 0;
			PriorityQueue<Integer> pq = new PriorityQueue<>();
			for(int a : scoville){
				pq.add(a);
			}

			int min = pq.peek();
			while (min < K){
				if(pq.size() >= 2){
					pq.add(pq.poll() + (pq.poll() * 2));
					min = pq.peek();
					answer++;
				}
				else{
					return -1;
				}
			}

			return answer;
		}
	}
}
