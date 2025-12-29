package enumExe;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		day day1 = day.FRIDAY;
//		System.out.println(day1);
		
//		
//		Unenum unenum1 = new Unenum();
//		
//		int type = unenum1.BANANA;
//		
//		switch (type) {
//        case 1:
//            System.out.println("32 kcal");
//            break;
//        case 2:
//            System.out.println("52 kcal");
//            break;
//        case 3:
//            System.out.println("16 kcal");
//            break;
//    }
	
	  Fruit fruit1 = Fruit.BANANA;
	  
	  switch(fruit1) {
	  case APPLE : System.out.println("32 kcal");
	  case PEACH : System.out.println("52 kcal");
	  case BANANA : System.out.println("16 kcal");

	  }
		
	}
}
