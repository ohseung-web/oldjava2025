package chapter02_Do;

public class GUGU {

	public static void main(String[] args) {

		int dan = 2;
		int times = 1;
		
		while( dan<=9 ) {
			times = 1; // 반드시 초기화 한다.
			while( times<=9) {
				System.out.println(dan + "x"+ times + "="+ dan*times);
				times ++;
			}
			dan ++ ;
			System.out.println();
		}
		
	}

}
