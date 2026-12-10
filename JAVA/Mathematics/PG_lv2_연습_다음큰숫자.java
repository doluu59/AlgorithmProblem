package JAVA.Mathematics;

/**
 * [PG] 다음 큰 숫자 | 연습 · Lv.2
 *
 * @category Mathematics
 * @algorithm Brute Force, Binary Conversion
 *
 * @implNote
 * - 문제 요약   : 자연수 n보다 크면서 이진수로 변환했을 때
 *                1의 개수가 동일한 가장 작은 자연수 구하기
 * - 풀이 전략   : n을 이진수 문자열로 변환하여 1의 개수를 계산하고,
 *                n을 1씩 증가시키며 1의 개수가 동일한 숫자를 탐색
 * - 시간 복잡도 : O(K log N) - N은 입력값, K는 탐색 횟수
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/12911">다음 큰 숫자</a>
 */

public class PG_lv2_연습_다음큰숫자 {
	static class Solution {
		public int solution(int n) {
			// n to binary String, count 1
			String nBi = Integer.toBinaryString(n);
			int cnt = countOne(nBi);

			// n 늘리면서 1 개수 세기
			int nextCnt = 0;
			while (cnt != nextCnt && n<=1_000_000) {
				n++;
				String nextBi = Integer.toBinaryString(n);
				nextCnt = countOne(nextBi);
			}

			return n;
		}

		public int countOne(String str) {
			int n=0;

			for (char c : str.toCharArray()) {
				if (c == '1') n++;
			}

			return n;
		}
	}
}
