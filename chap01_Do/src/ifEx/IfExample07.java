package ifEx;
import java.util.*;
public class IfExample07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.print("정수1 입력 : ");
		int x = scan.nextInt();
		System.out.print("정수2 입력 : ");
		int y = scan.nextInt();
		System.out.print("정수3 입력 : ");
		int z = scan.nextInt();

		int maxNum = x;
		if(maxNum < y) {
			maxNum = y;
		}
		else if(maxNum < z) {
			maxNum = z;
		}

		System.out.println("최대값 = " + maxNum);
	}

}
