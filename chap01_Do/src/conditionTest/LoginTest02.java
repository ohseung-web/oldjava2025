package conditionTest;
import java.util.*;
public class LoginTest02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
				
		int dbId1= 0;
		int dbPw1 = 0;
		
		System.out.println("=== 회원가입 ===");
		System.out.print("가입할 Id를 입력하세요 : ");
		dbId1 = scan.nextInt();
		System.out.print("가입할 Pw를 입력하세요 : ");
		dbPw1 = scan.nextInt();
		System.out.println("가입을 축하합니다.");
		System.out.println("=== 로그인 ===");
		System.out.print("ID 입력 : ");
		int myId1 = scan.nextInt();
		System.out.print("Pw 입력 : ");
		int myPw1 = scan.nextInt();
		
		if(dbId1 == myId1 && dbPw1 == myPw1) {
			System.out.println("로그인 성공");
		}
		if(dbId1 != myId1 || dbPw1 != myPw1) {
			System.out.println("로그인 실패");
		}
	}

}
