package ifEx;
import java.util.*;
public class IfExample06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int price1 = 8700;
		int price2 = 6200;
		int price3 = 1500;
		
		System.out.println("=== 롯데리아 ===");
		System.out.println("1.불고기 버거 : " + price1 + "원");
		System.out.println("2.새우    버거 : " + price2 + "원");
		System.out.println("3.콜         라 : " + price3 + "원");
		
		System.out.print("메뉴를 선택하세요 : ");
		int choice = scan.nextInt();

		System.out.print("현금을 입력하세요 : ");
		int money = scan.nextInt();
		
		/*
		// 방법1)
		if(choice == 1) {
			
			if(money >= price1) {
				money = money - price1;
				System.out.println("잔돈 : " + money + "원");
			}
			else if(money < price1) {
				System.out.println("현금이 부족합니다.");
			}
		}
		*/

		// 방법2)
				int charge = 0;
				if(choice == 1) { charge = money - price1; }
				if(choice == 2) { charge = money - price2; }
				if(choice == 3) { charge = money - price3; }
				
				if(charge >= 0) {
					System.out.println("잔돈 : " + charge + "원");
				}
				if(charge < 0) {
					System.out.println("현금이 부족합니다.");
				}
		
	}

}
