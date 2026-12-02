package JAVA.Mathematics;

/**
 * [PG] N개의 최소공배수 | 연습 · Lv.2
 *
 * @category Mathematics
 * @algorithm LCM, GCD (Euclidean Algorithm)
 *
 * @implNote
 * - 문제 요약   : 배열에 포함된 N개의 자연수에 대한 최소공배수 구하기
 * - 풀이 전략   : 유클리드 호제법으로 두 수의 최대공약수를 구하고,
 *                최소공배수와 다음 원소의 최소공배수를 반복적으로 계산
 * - 시간 복잡도 : O(N × log M) - N은 배열 길이, M은 배열 원소의 최댓값
 *                기존 풀이 : O(N × M)
 *
 * - 탐구 과정
 *   : 기존에는 두 수 중 작은 수부터 역순으로 탐색하며 최대공약수를 계산
 *     그러나 최대공약수가 작을수록 불필요한 반복 연산이 증가하는 문제 발생
 *
 *   : 소인수분해 하듯이 두 수의 공통 약수 중 작은 수부터 점차 곱하는 방식으로 구하기
 *
 *   : 유클리드 호제법을 적용하여 최대공약수 계산 과정 최적화
 *     GCD(a, b) = GCD(b, a % b)
 *     나머지가 0이 될 때까지 반복하여 최대공약수를 계산
 *
 *   : 최소공배수 계산 시 a * b / gcd 대신 a / gcd * b를 사용하여
 *     중간 곱셈 연산에서 발생할 수 있는 정수 오버플로우 위험 감소
 *
 * @author   ysyoo
 * @see      <a href="https://school.programmers.co.kr/learn/courses/30/lessons/12953">N개의 최소공배수</a>
 */
 
public class PG_lv2_연습_N개의최소공배수 {
	class Solution {
		public int solution(int[] arr) {
			int lcm = arr[0];

			for (int i = 1; i < arr.length; i++) {
				lcm = getLcm(lcm, arr[i]);
			}

			return lcm;
		}

		// 두 수의 최소공배수 구하기
		public int getLcm(int a, int b) {
			return a / getGcd(a, b) * b;
		}

		// 두 수의 최대 공약수 구하기
		public int getGcd(int a, int b) {
			for (int i = Math.min(a, b); i > 1; i--) {
				if (a%i == 0 && b%i == 0) return i;
			}

			return 1;
		}

		// 유클리드 호제법을 이용한 최대공약수 구하기
//		public int getGcd(int a, int b) {
//			while (b != 0) {
//				int remainder = a % b;
//				a = b;
//				b = remainder;
//			}
//
//			return a;
//		}
	}
}
