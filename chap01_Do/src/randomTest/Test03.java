package randomTest;
import java.util.*;
public class Test03 {

	public static void main(String[] args) {
		Random ran = new Random();
		Scanner scan = new Scanner(System.in);

		int rNum = ran.nextInt(100) + 1;

		System.out.println("문제[ " + rNum + " ]");
		System.out.println("1.홀수");
		System.out.println("2.짝수");

		System.out.print("번호를 선택하세요 : ");
		int choice = scan.nextInt();

		if(choice == 1) {
			if(rNum % 2 == 1) {
				System.out.println("정답!");
			}
			if(rNum % 2 == 0) {
				System.out.println("오답!");
			}
		}
		if(choice == 2) {
			if(rNum % 2 == 0) {
				System.out.println("정답!");
			}
			if(rNum % 2 == 1) {
				System.out.println("오답!");
			}
		}

	}

}
