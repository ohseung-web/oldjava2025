package conditionTest;
import java.util.*;
public class LoginTest01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int dbId = 1234;
		int dbPw = 1111;

		System.out.print("ID 입력 : ");
		int myId = scan.nextInt();
		System.out.print("Pw 입력 : ");
		int myPw = scan.nextInt();

		if(dbId == myId && dbPw == myPw) {
			System.out.println("로그인 성공");
		}
		if(dbId != myId || dbPw != myPw) {
			System.out.println("로그인 실패");
		}
	}

}
