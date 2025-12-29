package randomTest;
import java.util.*;
public class Test08 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		
		int x = ran.nextInt(10) + 1;
		int y = ran.nextInt(10) + 1;
		
		int answer = ran.nextInt(4) + 1;

		int z = 0;
		if(answer == 1) {
			z = x + y;
		}else if(answer == 2) {
			z = x - y;
		}else if(answer == 3) {
			z = x * y;
		}else if(answer == 4) {
			z = x % y;
		}
		
		System.out.println(x + " ? " + y + " = " + z);
		System.out.println("1)+ 2)- 3)* 4)%");
		
		System.out.print("번호를 선택하세요 : ");
		int myAnwer = scan.nextInt();
		
		if(answer == myAnwer) {
			System.out.println("정답!");
		}else {
			System.out.println("오답!");
		}
scan.close();
		
	}

}
