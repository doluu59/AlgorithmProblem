package JAVA._Practice;

/**
 * [PG] 스킬트리 | 연습 · Lv.2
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
 
public class PG_lv2_연습_스킬트리 {
	class Solution {
		public int solution(String skill, String[] skill_trees) {
			int answer = 0;
			String regex = "[^" + skill + "]";

			for (String tree : skill_trees) {
				String filtered = tree.replaceAll(regex, "");
				if (skill.indexOf(filtered) == 0) {
					answer++;
				}
			}
			return answer;
		}
	}
}
