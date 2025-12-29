package varibleTest;

public class Test01 {

	public static void main(String[] args) {
        byte bDate = -128;
        System.out.println(bDate);
        
        byte bDate2 = 127;
        System.out.println(bDate2);
        
        int a = 1234567890;
     // 정수는 기본적으로 int인 4byte로 저장이되기때문에 컴퓨터에게 long인 8byte로 저장하겠다고 
     // 식별자 L 을 이용하여 알려 주어야 함을 주의하자.   
        long b = 1234567890000000000L; 
        long b2 =1234567890000000000L; 		
        		
	}

}
