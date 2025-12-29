package megabox_Movie;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class PointUseList {
	MemberInfo mi = new MemberInfo();
	DecimalFormat d = new DecimalFormat("#,###p");
	SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	ArrayList<PointUseDTO> pointUseList = new ArrayList<>();
	
	public void showMyInfo() { // 마이페이지에서 포인트 내역을 조회할 때
		
		System.out.println("--------------------------------------------");
		System.out.println("번호\t회원ID\t일자\t\t\t내용\t포인트");
		for(int i=0;i<pointUseList.size();i++) {
			if(pointUseList.get(i).getLog()==mi.log) { // pointUseList에 담긴 내용이 로그인 된 회원의 것이라면 출력
				System.out.print("["+(i+1)+"]\t");
				System.out.print(pointUseList.get(i).getId()+"\t");
				System.out.print(sd.format(pointUseList.get(i).getDate())+"\t");
				System.out.print(pointUseList.get(i).getDetail()+"\t");
				System.out.println(pointUseList.get(i).getPoint());
			}
		}
		System.out.println("--------------------------------------------");
	}
	
	public void addList(PointUseDTO dto) {
		pointUseList.add(dto);
	}
}
