package JAVA._Practice;

/**
 * [PG] 우박수열정적분 | 기초 · Lv.2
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

public class PG_lv2_기초_우박수열정적분 {

	class Solution {
		public double[] solution(int k, int[][] ranges) {
			List<Long> seq = new ArrayList<>();
			long cur = k;
			seq.add(cur);
			while (cur > 1) {
				cur = (cur % 2 == 0) ? (cur / 2) : (cur * 3 + 1);
				seq.add(cur);
			}

			int n = seq.size() - 1; // 마지막 x좌표
			double[] prefixSum = new double[n + 1];
			for (int i = 1; i <= n; i++) {
				double area = (seq.get(i - 1) + seq.get(i)) / 2.0; // 밑변 길이 1인 사다리꼴 넓이
				prefixSum[i] = prefixSum[i - 1] + area;
			}

			double[] answer = new double[ranges.length];
			for (int i = 0; i < ranges.length; i++) {
				int start = ranges[i][0];
				int end = n + ranges[i][1];

				if (start > end) {
					answer[i] = -1.0;
				} else if (start == end) {
					answer[i] = 0.0;
				} else {
					answer[i] = prefixSum[end] - prefixSum[start];
				}
			}
			return answer;
		}
	}

}
