package conditionTest;
import java.util.*;
public class ScoreTest {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.print("성적을 입력하세요(0~100) : ");
		int score = scan.nextInt();

		if(60 <= score && score <= 100) {
			System.out.println("합격");
		}

		/*
		 # if문 안의 if문

		if(score >= 60) {
			if(score <= 100) {
				System.out.println("합격");
			}
		}
		 */

		if(0 <= score && score < 60) {
			System.out.println("불합격");
		}

		if(100 < score || score < 0) {
			System.out.println("성적을 잘못 입력했습니다.");
		}

	}

}
