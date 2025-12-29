package enumExe;

// EAST = 0, WEST = 1, SOUTH = 2, NORTH = 3이다.
// 기본으로 0부터 숫자로 지정된다.
enum Direction { EAST, WEST, SOUTH, NORTH; }

public class Example02 {

	public static void main(String[] args) {
		
          Direction d1 = Direction.EAST;
          // valueof("WEST") : 해당 이름을 가진 열거형 상수 가져오기
          Direction d2 = Direction.valueOf("WEST");
          Direction d3 = Enum.valueOf(Direction.class, "EAST");
          System.out.println("d1="+d1);
          System.out.println("d2="+d2);
          System.out.println("d3="+d3);
          
          System.out.println("d1 == d2 ?" + (d1 == d2));
          System.out.println("d1 == d3 ?" + (d1 == d3));
          System.out.println("d1.equels(d3) ?" + (d1.equals(d3)));
          // enum은 비교연산자 사용불가함을 반드시 주의하자.
          // System.out.println("d1 >= d3 ?"+ (d1 >= d3)) => 에러남 
          // compareTo() : 값이 같으면 -> 0, 왼쪽이 크면 -> 양수, 오른쪽이 크면 -> 음수 출력됨
          System.out.println("d1.compareTo(d3) ?" + d1.compareTo(d3));
          // EAST = 0이고 WEST = 1이다, 고로 오른쪽의 값이 더크기때문에 음수인 -1이 출력된다. 
          System.out.println("d1.compareTo(d2) ?" + d1.compareTo(d2));
          
          System.out.println("===============");
          // switch를 이용하는 방법
          switch(d1) {
          case EAST:
        	  System.out.println("The direction is EAST.");break;
          case WEST:
        	  System.out.println("The direction is WEST.");break;
          case SOUTH:
        	  System.out.println("The direction is SOUTH.");break;
          case NORTH:
        	  System.out.println("The direction is NORTH.");break;	  
          }
          
          System.out.println("===============");
          // 열거형의 모든 상수를 배열로 변환하는 방법
          Direction[] darr = Direction.values();
          for(Direction d : darr) {
        	  // d.name() : 열거형 상수의 이름을 문자열로 반환
        	  // d.ordinal() : 열거형 상수가 정의된 순서를 반환(0부터 시작)
        	  System.out.printf("%s=%d%n", d.name(),d.ordinal());
          }
          
	}

}
