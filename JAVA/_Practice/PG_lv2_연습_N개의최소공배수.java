package JAVA._Practice;

/**
 * [PG] N개의최소공배수 | 연습 · Lv.2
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
 
public class PG_lv2_연습_N개의최소공배수 {
	class Solution {
		public int solution(int[] arr) {
			int answer = 0;

			if(arr.length == 1) return arr[0];

			int g = gcd(arr[0], arr[1]);
			answer = (arr[0] * arr[1]) / g;
			if(arr.length > 2) {
				for(int i = 2; i < arr.length; i++) {
					g = gcd(answer, arr[i]);
					answer = (answer * arr[i]) / g;
				}
			}

			return answer;
		}

		//최대 공약수
		private static int gcd(int a, int b) {
			int r = a % b;
			if(r == 0) return b;
			else return gcd(b, r);
		}
	}
}
