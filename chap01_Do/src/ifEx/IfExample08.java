package ifEx;
import java.util.*;
public class IfExample08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);

		int myAcc = 1234;
		int myMoney = 8700;
		int yourAcc = 4321;
		int yourMoney = 12000;

		System.out.print("이체할 계좌번호를 입력하세요 : ");
		int transAcc = scan.nextInt();

		if(transAcc == yourAcc) {

			System.out.print("이체금액을 입력하세요 : ");
			int transMoney = scan.nextInt();

			if(transMoney <= myMoney) {
				myMoney = myMoney - transMoney;
				yourMoney = yourMoney + transMoney;
				System.out.println("이체를 완료하였습니다.");
			}else {
				System.out.println("계좌잔액이 부족합니다.");
			}

		}else {
			System.out.println("계좌번호를 확인해주세요.");
		}

		System.out.println("myMoney = " + myMoney + "원");
		System.out.println("yourMoney = " + yourMoney + "원");
	}

}
