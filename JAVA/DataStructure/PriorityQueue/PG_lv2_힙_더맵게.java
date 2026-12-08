package JAVA.DataStructure.PriorityQueue;

/*
 * [PG] 더 맵게 | 힙 · Lv.2
 *
 * @category Data Structure
 * @algorithm Priority Queue (Min Heap)
 *
 * @implNote
 * - 문제 요약   : 모든 음식의 스코빌 지수를 K 이상으로 만들기 위한 최소 혼합 횟수 구하기
 * - 풀이 전략   : 최소 힙을 활용하여 스코빌 지수가 가장 낮은 두 음식을 추출하고,
 *                혼합한 음식의 스코빌 지수를 다시 우선순위 큐에 삽입
 *                최솟값이 K 이상이 될 때까지 반복하며, 혼합이 불가능하면 -1 반환
 * - 시간 복잡도 : O(N log N) - N은 음식의 개수
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/42626">더 맵게</a>
 */

import java.util.*;

public class PG_lv2_힙_더맵게 {
	static class Solution {
		public int solution(int[] scoville, int K) {
			int answer = 0;

			PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> { return a-b; });
			for (int food : scoville) {
				pq.add(food);
			}

			while(pq.peek() < K) {
				// 더 이상 섞을 음식이 없는 경우
				if (pq.size() < 2) return -1;

				// 제일 안매운 음식 2개 섞기
				int mixed = pq.poll() + (pq.poll() * 2);
				pq.add(mixed);
				answer++;
			}

			return answer;
		}
	}
}
