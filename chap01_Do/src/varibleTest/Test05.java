package varibleTest;

public class Test05 {

	public static void main(String[] args) {
		
	// 묵시적 형변환 : 작은크기 -> 큰크기, 덜 정밀 --> 더 정밀	
      byte bNum = 10;
      int iNum = bNum;
      
      System.out.println(iNum);
      
      long lNUm = 10;
      float fNUm = lNUm;
      
      System.out.println(fNUm);
      
      double dNum = fNUm + iNum;
      System.out.println(dNum);
	}

}
