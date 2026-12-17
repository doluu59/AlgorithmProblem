package JAVA._Practice;

/**
 * [PG] 달리기경주 | 입문 · Lv.1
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

public class PG_lv1_입문_달리기경주 {
	class Solution {
		public String[] solution(String[] players, String[] callings) {
			Map<String, Integer> rankMap = new HashMap<>();
			for (int i = 0; i < players.length; i++) {
				rankMap.put(players[i], i);
			}

			for (String called : callings) {
				int currentRank = rankMap.get(called);
				String frontPlayer = players[currentRank - 1];

				// 배열에서 앞 선수와 자리 교환
				players[currentRank - 1] = called;
				players[currentRank] = frontPlayer;

				// 맵의 등수 정보도 함께 갱신
				rankMap.put(called, currentRank - 1);
				rankMap.put(frontPlayer, currentRank);
			}

			return players;
		}
	}

}
