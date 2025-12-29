package enumExe;

public class Example01 {
	// enum은 기본적으로 static final 이다.
    enum Season{
    	// 원하는 값을 괄호안에 적을 수 있다.
    	// 단, 괄호()를 사용하려면 인스턴스 변수와 생성자를 새로 추가해 주어야 한다.
    	SPRING("봄"),SUMMER("여름"),FALL("가울"),WINTER("겨울");
    	
    	//변경될 일이 없는 필드는 반드시 FINAL로 선언한다.
    	private final String name;
    	
    	// 열거형의 생성자는 묵시적으로 private이므로 외부에서 객체생성이 불가함을 주의하자.
    	Season(String name){
    		this.name = name;
    	}
    	
    	public String getName() {
    		return this.name;
    	}
    }


 public static void main(String[] args) {
     Season season = Season.SPRING;
     System.out.println("season ="+ season);
     System.out.println("season.getName() =" + season.getName());
 }

}

