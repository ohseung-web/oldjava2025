package randomTest;
import java.util.*;
public class Test02 {

	public static void main(String[] args) {
		Random ran = new Random();
		Scanner scan = new Scanner(System.in);
		int coin = ran.nextInt(2);

		/*if(coin == 0) {
			System.out.println("치트키 = 앞면");
		}
		if(coin == 1) {
			System.out.println("치트키 = 뒷면");
		}*/

		System.out.print("동전의 앞면(0), 뒷면(1) 입력 : ");
		int me = scan.nextInt();
		if(coin == me) {
			System.out.println("정답!");
		}
		if(coin != me) {
			System.out.println("땡!");
		}
	}

}
