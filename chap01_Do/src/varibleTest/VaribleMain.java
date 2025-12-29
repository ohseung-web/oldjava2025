package varibleTest;

public class VaribleMain {

	public static void main(String[] args) {

		int pay = 1000;
		int sarary = pay*12;
		double tax = sarary*0.9;
			
		System.out.println("세후연봉 :"+ tax+"원");
		
		System.out.println("-----------------------------------------------");
		
		int money = 1350;
		int money1 = money/1000;
		int money2 =(money%1000)/100 ;
		int money3 =(money%1000)%100/50 ;
		
		System.out.println("1000원짜리 :"+ money1+"개");
		System.out.println("100원짜리 :"+ money2+"개");
		System.out.println("50원짜리 :"+ money3+"개");
		
		System.out.println("------------------------------------");
		
		int x = 10;
		int y=20;
		int temp =0;
		
		System.out.println("x ="+x+",y="+y);
		temp = x;
		x= y;
		y=temp;
		System.out.println("x ="+x+",y="+y);
	}

}
