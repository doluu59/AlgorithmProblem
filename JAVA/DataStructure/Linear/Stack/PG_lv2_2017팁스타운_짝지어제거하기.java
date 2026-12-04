package JAVA.DataStructure.Linear.Stack;

/**
 * [PG] 짝지어 제거하기 | 2017팁스타운 · Lv.2
 *
 * @category Data Structure
 * @algorithm Stack
 *
 * @implNote
 * - 문제 요약   : 문자열에서 인접한 동일 문자 쌍을 반복적으로 제거하여
 *                모든 문자를 제거할 수 있는지 판별
 * - 풀이 전략   : 문자열을 순회하며 스택의 최상단 문자와 현재 문자를 비교
 *                동일하면 pop(), 다르거나 스택이 비어 있으면 push()
 *                순회 종료 후 스택이 비어 있는지 확인
 * - 시간 복잡도 : O(N) - N은 문자열의 길이
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/12973">짝지어 제거하기</a>
 */


import java.util.*;

public class PG_lv2_2017팁스타운_짝지어제거하기 {
	static class Solution {
		public int solution(String s) {
			Deque<Character> stack = new ArrayDeque<>();

			for (int i=0; i<s.length(); i++) {
				char c = s.charAt(i);

				if (stack.isEmpty() || stack.peek() != c) stack.push(c);
				else stack.pop();
			}

			int answer = stack.isEmpty() ? 1 : 0;
			return answer;
		}
	}
}
