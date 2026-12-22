package JAVA.Mathematics;

/**
 * [PG] 예상 대진표 | 2017팁스타운 · Lv.2
 *
 * @category Mathematics
 * @algorithm Mathematical Pattern
 *
 * @implNote
 * - 문제 요약   : 토너먼트에서 두 참가자가 서로 만나게 되는 라운드 구하기
 * - 풀이 전략   : 매 라운드마다 참가자 번호가 (번호 + 1) / 2로
 *                변경되는 규칙을 활용하여 두 참가자의 번호가 같아질 때까지 반복
 * - 시간 복잡도 : O(log N) - N은 전체 참가자 수
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/12985">예상 대진표</a>
 */
 
public class PG_lv2_2017팁스타운_예상대진표 {
	public static void main(String[] args){
	}

	static class Solution {
		public int solution(int n, int a, int b) {
			int answer = 0;

			while (a != b) {
				a = (a + 1) / 2;
				b = (b + 1) / 2;
				answer++;
			}

			return answer;
		}
	}
}
