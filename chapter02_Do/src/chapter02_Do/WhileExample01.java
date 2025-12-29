package chapter02_Do;

public class WhileExample01 {

	public static void main(String[] args) {

	//	int num ;
	//	int sum ; 

		/*
		while(true) {

			sum += num;
			num ++; // 구문이 없으면 무한루프 발생
			break;
		}

		System.out.println("1부터 10까지의 합 : "+sum);


		do {

			sum += num;
			num ++; // 구문이 없으면 무한루프 발생
			
		}while(num <= 10);

		System.out.println("1부터 10까지의 합 : "+sum);
		*/
		
	
		int sum = 0;
		for(int num=1;num<=10;num++) {
			 
			sum += num;
			
		 }
		System.out.println(sum);
	
	}

	 
	
}
