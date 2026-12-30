package JAVA.Mathematics;

/**
 * [PG] 콜라 문제 | 연습 · Lv.1
 *
 * @category Mathematics
 * @algorithm Arithmetic Simulation
 *
 * @implNote
 * - 문제 요약   : 빈 병 a개를 콜라 b개로 교환할 때 받을 수 있는 콜라의 총개수 구하기
 * - 풀이 전략   : 현재 빈 병의 개수를 기준으로 교환 가능한 콜라의 개수를 계산하고,
 *                교환 후 남은 빈 병과 새로 받은 콜라의 개수를 합산하여 갱신
 *                더 이상 교환할 수 없을 때까지 반복
 * - 시간 복잡도 : O(N) - N은 최초 빈 병의 개수, 최악의 경우 기준
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/132267">콜라 문제</a>
 */
 
public class PG_lv1_연습_콜라문제 {
	public static void main(String[] args){
	}

	static class Solution {
		public int solution(int a, int b, int n) {
			int answer = 0;

			while (n >= a) {
				int received = (n/a) * b;
				answer += received;
				n = n % a + received;
			}

			return answer;
		}
	}
}
