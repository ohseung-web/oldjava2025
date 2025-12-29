package operateTest02;

public class Test02 {

	public static void main(String[] args) {

        int num = 15; // 00000101
        System.out.println(num << 1); // 왼쪽으로 1bit 이동한 경우 결과값은 num값의 2를 곱한 값이 출력됨 
        System.out.println(num ); //num값은 변경되지 않음을 주의하자
        //num값을 변경하고 싶다면
       // System.out.println(num <<= 1);
        System.out.println(num << 2);
        System.out.println(num << 3);
        System.out.println(num >>1); // 00000010 num 값을 나누기 2한 값이 출력됨
        System.out.println(num >>2);
	}

}
