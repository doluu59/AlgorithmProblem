package JAVA._Practice;

/**
 * [PG] 공원산책 | 연습 · Lv.1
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
 
public class PG_lv1_연습_공원산책 {
	class Solution {
		public int[] solution(String[] park, String[] routes) {
			int h = park.length;
			int w = park[0].length();

			int r = 0;
			int c = 0;

			// 1. 시작 위치 'S' 찾기
			for (int i = 0; i < h; i++) {
				int idx = park[i].indexOf('S');
				if (idx != -1) {
					r = i;
					c = idx;
					break;
				}
			}

			// 2. 명령 수행
			for (String route : routes) {
				String[] parts = route.split(" ");
				char dir = parts[0].charAt(0);
				int dist = Integer.parseInt(parts[1]);

				int dr = 0;
				int dc = 0;
				if (dir == 'N') dr = -1;
				else if (dir == 'S') dr = 1;
				else if (dir == 'W') dc = -1;
				else if (dir == 'E') dc = 1;

				int nr = r;
				int nc = c;
				boolean possible = true;

				// 한 칸씩 이동하며 범위 및 장애물 검사
				for (int step = 0; step < dist; step++) {
					nr += dr;
					nc += dc;

					if (nr < 0 || nr >= h || nc < 0 || nc >= w || park[nr].charAt(nc) == 'X') {
						possible = false;
						break;
					}
				}

				if (possible) {
					r = nr;
					c = nc;
				}
			}

			return new int[]{r, c};
		}
	}
}
