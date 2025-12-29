package ifEx;
import java.util.*;
public class IfExample02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner scan = new Scanner(System.in);
        Random ran = new Random();
        
        int com = ran.nextInt(10)+1;
        System.out.println("숫자를 입력하세요 :");
        int me = scan.nextInt();
        
        if(com == me) {
        	System.out.println("Bingo!");
        }else if(me < com) {
        	System.out.println("Up!");
        }else  {
        	System.out.println("Down!");
        }
	} 

}
