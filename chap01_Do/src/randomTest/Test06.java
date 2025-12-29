package randomTest;
import java.util.*;
public class Test06 {

	public static void main(String[] args) {
		Random ran = new Random();

		int rNum = ran.nextInt(50) + 1;
		System.out.println("¹®Á¦ = " + rNum);
		
		int x = rNum / 10;
		int y = rNum % 10;
		
		int cnt = 0;
		if(x == 3 || x == 6 || x == 9 ) {
			cnt = cnt + 1;
		}
		if(y == 3 || y == 6 || y == 9) {
			cnt = cnt + 1;
		}
		
		if(cnt == 2) {
			System.out.println("Â¦Â¦");
		}else if(cnt == 1) {
			System.out.println("Â¦");
		}else {
			System.out.println(rNum);
		}

		
	}

}
