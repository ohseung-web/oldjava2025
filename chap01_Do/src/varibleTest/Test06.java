package varibleTest;

public class Test06 {

	public static void main(String[] args) {
       
		// 명시적 형변환 : 큰 크기 -> 작은 크기, 더 정밀 -> 덜 정밀 
		// 값이 손실될 수 있다.
		
		int iNum = 1000;
		byte bNum = (byte)iNum;
		
		System.out.println(iNum);
		System.out.println(bNum);
		
		double dNum = 3.14;
		iNum = (int)dNum;
		System.out.println(iNum);
		
		float fNum = 0.9F;
		
		int num1 = (int)dNum+(int)fNum;
		int num2 =(int)(dNum+fNum);
		System.out.println(num1);
		System.out.println(num2);
	}

}
