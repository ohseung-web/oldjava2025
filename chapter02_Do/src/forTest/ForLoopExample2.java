package forTest;

import java.util.*;
public class ForLoopExample2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		

		// 3줄 4칸 짜리 별 출력

		for(int i=0; i<3 ; i++) { // 가로
			for(int j=0; j<4; j++) { //세로
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println("==============================");

		//  4줄짜리 직삼각형 별 출력

		for(int i=0; i<5; i++) {
			for(int j=0; j<i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println("==============================");

		// 반대모양 직삼각형 별 출력
		for(int i=0; i<5; i++) {
			for(int k=5;k>i; k--) {
				System.out.print(" ");
			}
			for(int j=0; j<i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}


		// 반대모양 직삼각형 별 출력
		for(int i=1;i<5;i++){
			for(int j=4; j>0; j--) {
				if(i<j) {
					System.out.print(" ");
				}else {
					System.out.print("*");
				}
			}
			System.out.println();
		}

		System.out.println("==============================");

		// 정삼각형 별 출력
		for(int i=0; i<4; i++) {

			for(int k=0; k<3-i; k++) {
				System.out.print(" ");
			}
			for(int j=0; j<2*i+1; j++) {
				System.out.print("*");
			}
			System.out.println();

		}

		System.out.println("==============================");
		// 마름모 모양 별 출력
		for (int i=0;i<9;i++){
			for (int j=0; j<9;j++)
			{
				if (i<=9/2)// 위쪽 영역
				{
					if (i+j<=9/2-1)// 왼쪽 위 공백찍기
						System.out.print(" ");
					else if (j-i>=9/2+1) // 오른쪽 위 공백찍기
						System.out.print(" ");
					else
						System.out.print("*");// *찍기
				}
				else if (i>9/2) //아래쪽 영역
				{
					if (i-j>=9/2+1) //왼쪽 밑 공백
						System.out.print(" ");
					else if (i+j>=9/2*3+1)//오른쪽 밑 공백
						System.out.print(" ");
					else
						System.out.print("*"); // *찍기
				}
			}
			System.out.println();//줄바꿈
		}

		System.out.println("=====================");
		// 마름모
		System.out.println("마름모 사이즈 입력 :");
		int num = scan.nextInt();

		for(int i=0; i<num; i++) {

			for(int k=0; k<(num-1)-i; k++) {
				System.out.print(" ");
			}
			for(int j=0; j<2*i+1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=(num+1); i>0; i--) {

			for(int j=0; j<(num+2)-i; j++) {
				System.out.print(" ");
			}
			for(int k=0; k<i*2-5 ; k++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		

	}
}
