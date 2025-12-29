package randomTest;
import java.util.*;
public class Test04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int cash = 20000;  
		int balance = 30000; 
		int account  = 11111; 
		int password  = 1234; 
		
		
		System.out.println("===MEGA ATM===");
		System.out.println("1.로그인 2.종료");
		int select = scan.nextInt();
		
		if(select == 1) {
			System.out.println("계좌와 비밀번호를 입력하세요 ");
			int acc = scan.nextInt();
			int pw = scan.nextInt();
			if(acc == account && password == pw) {
				System.out.println("1.입금 2.출금 3.조회");
				select = scan.nextInt();
				if(select == 1) {
					System.out.println("입금할 금액을 입력하세요");
					int deposit = scan.nextInt();
					cash = cash - deposit;
					balance = balance + deposit;
				}else if(select == 2) {
					System.out.println("출금할 금액을 입력하세요");
					int withdraw = scan.nextInt();
					cash = cash + withdraw;
					balance = balance - withdraw;
				}else if(select == 3) {
					System.out.println("조회 : " + balance + "원");
				}
			}
			else {
				System.out.println("아이디와 패스워드를 확인해주세요.");
			}
		}
		else if(select == 2) {
			System.out.println("종료");
		}	


	}

}
