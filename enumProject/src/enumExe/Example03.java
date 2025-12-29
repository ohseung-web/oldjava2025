package enumExe;

import java.util.Scanner;

public class Example03 {
	

	// enum은 기본적으로 static final 이다.
    enum Season{
    	// 원하는 값을 괄호안에 적을 수 있다.
    	// 단, 괄호()를 사용하려면 인스턴스 변수와 생성자를 새로 추가해 주어야 한다.
    	SPRING(1),SUMMER(2),FALL(3),WINTER(4),END(9);
    	
    	//변경될 일이 없는 필드는 반드시 FINAL로 선언한다.
    	private final int value;
    	
    	// 열거형의 생성자는 묵시적으로 private이므로 외부에서 객체생성이 불가함을 주의하자.
    	Season(int value){
    		this.value = value;
    	}
    	
    	public int getValue() {
    		return this.value;
    	}
    }
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		Season s = Season.SUMMER;
		int seasonNum = s.getValue();
		boolean run = true;
		
		while(run) {
		   
		   System.out.println("1.SPRING");
		   System.out.println("2.SUMMER");
		   System.out.println("3.FALL");
		   System.out.println("4.WINTER");
		   System.out.println("9.END");
		   System.out.println("Choose a Season ?");
		   int select = scan.nextInt();
		   
		   switch(seasonNum) {
		   case 1:
			    System.out.println("spring(봄)");
			    break;
		   case 2:
			    System.out.println("summer(여름)");
			    break;
		   case 3:
			    System.out.println("fall(가을)");
			    break;
		   case 4:
			    System.out.println("winter(겨울)");
			    break;
		   case 9:
			   run = false;
			   System.out.println("Exit...");
			   break;
		   }
		}

	}

}
