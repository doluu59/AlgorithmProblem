package JAVA._Practice;

/**
 * [PG] 할인행사 | 연습 · Lv.2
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

public class PG_lv2_연습_할인행사 {

	class Solution {
		public int solution(String[] want, int[] number, String[] discount) {
			int answer = 0;
			int days = 10;

			Map<String, Integer> map = new HashMap<>();

			for(int i = 0; i < want.length; i++){
				map.put(want[i], number[i]);
			}

			for(int i = 0; i < discount.length - days + 1; i++){
				Map<String, Integer> dMap = new HashMap<>();

				for(int j = 0; j < days; j++){
					dMap.put(discount[i + j], dMap.getOrDefault(discount[i + j], 0) + 1);
				}

				Boolean isIdentical = true;

				for(String key : map.keySet()){
					if(map.get(key) != dMap.get(key)){
						isIdentical = false;
						break;
					}
				}

				answer += isIdentical ? 1 : 0;
			}

			return answer;
		}
	}
}
