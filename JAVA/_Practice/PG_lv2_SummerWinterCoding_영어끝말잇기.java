package JAVA._Practice;

/**
 * [PG] 영어끝말잇기 | SummerWinterCoding · Lv.2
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

public class PG_lv2_SummerWinterCoding_영어끝말잇기 {
	static class Solution {
		public int[] solution(int n, String[] words) {
			int[] answer = {0, 0};
			Map<String, Integer> map = new HashMap<>();     	// 단어 중복 체크
			char last = words[0].charAt(0);                   // 마지막 단어

			for (int i=0; i<words.length; i++) {
				// 이미 사용한 단어 or 끝말잇기 실패
				if (words[i].charAt(0) != last || map.containsKey(words[i])) {
					answer[0] = i%n + 1;    // 사람 번호
					answer[1] = i/n + 1;    // 몇 번째 바퀴

					return answer;
				}

				last = words[i].charAt(words[i].length() - 1);  // 끝 단어 업데이트
				map.put(words[i], i%n + 1);                     // 중복 단어 업데이트
			}

			return answer;
		}
	}
}
