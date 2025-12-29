package randomTest;
import java.util.*;
public class Test01 {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
	Random   ran = new Random();
	Scanner scan = new Scanner(System.in);

	int  num1 = ran.nextInt(10)+1;
	int  num2 = ran.nextInt(10)+1;

	int  num3 = ran.nextInt(4)+1;
	/* System.out.println(num);
        for(int i=0;i<num;i++) {
        	System.out.println(i);
        }
        System.out.println("=======================");
        System.out.println("[문제 :"+num+"]");
        int select = 0;
        System.out.println("1.홀수");
        System.out.println("2.짝수");
        System.out.println("번호를 입력하세요 :");
        select = scan.nextInt();
        if(select == 1) {
        	if(num % 2 != 0) {
        		System.out.println("정답");
        	}else {
        		System.out.println("오답");
        	}
        }else {
        	if(num % 2 == 0) {
        		System.out.println("정답");
        		}else {
        			System.out.println("오답");
        		}
        }
        System.out.println("=======================");
        System.out.println("[문제 ="+num+"]");
        System.out.println("가운데 숫자를 입력하세요 :");
        int number = scan.nextInt();
        int number2 = num % 100 / 10;
        if(number2 == number) {
        	System.out.println("정답");
        }else {
        	System.out.println("오답");
        }

        System.out.println("=======================");
        System.out.println("[문제 ="+num+"]");
        int num3 = num % 10;
        int num4 = num / 10;
        int count = 0;
        if(num4 == 3 || num4 == 6 || num4 == 9) {
        	count += 1;
        }
        if(num3 == 3 || num3 == 6 || num3 == 9) {
        	count += 1;
        }
        if(count == 2) {
        	System.out.println("짝짝");
        }else if(count ==1) {
        	System.out.println("짝");
        }else {
        	System.out.println(num);
        }

		System.out.println("=======================");
		System.out.println("이용할 정거장 수를 입력하세요 :");
		int station = scan.nextInt();
		int money= 0;

		if(station >= 1 && station <= 5) {
			money = 500;
		}else if(station >= 6 && station <= 10) {
			money = 600;
		}else {
			if(station %  2 == 0 ) {
				money = 600;
				int add = ((station - 10) / 2) * 50;
				money =money + add;
			}else {
				money = 600;
				int add = ((station - 10) / 2) * 50;
				money =money + add+50;
			}
		}

		System.out.println("요금 :"+ money +"원");

	 */
	System.out.println("=======================");
	int answer = scan.nextInt();
	int num4 = 0;

	if(answer == 1) {
		num4 = num1 + num2;
	}else if(answer == 2) {
		num4 = num1 - num2;
	}else if(answer == 3) {
		num4 = num1 * num2;
	}else if(answer == 4) {
		num4 = num1 % num2;
	}

	System.out.println(num1 + "?"+ num2+"="+num4);
	System.out.println("1)+  2)-  3)*  4)%");
	System.out.println("번호를 선택하세요 :");
	if(num3 == answer) {
		System.out.println("정답");
	}else {
		System.out.println("오답");
	}
}
}