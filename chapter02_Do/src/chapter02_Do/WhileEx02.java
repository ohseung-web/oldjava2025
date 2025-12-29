package chapter02_Do;

public class WhileEx02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 1;
		while(i <= 10) {
			if(5 <= i && i <= 9) {
				System.out.print(i + " ");
			}
			i = i + 1;
		}
		System.out.println("==============");
		// 문제4) 문제2의 조건에 맞는 수들의 개수 출력
				// 정답4) 6
				int cnt = 0;
				i = 1;
				while(i <= 10) {
					if(7 <= i || i < 3) {
						cnt = cnt + 1;
					}
					i = i + 1;
				}
				System.out.println("cnt = " + cnt);
		
		
		
	}

}
