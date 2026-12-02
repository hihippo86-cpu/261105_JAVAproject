package day13;

public class Vip extends Customer {
	
	private String agentName = "짱아";
	private int agentNum = 1111;
	
	
	public Vip (String customerId, String customerName) {
		super(customerId, customerName);
		super.setGrade("Vip");
		super.setDiscountRatio(0.1);
		super.setPointRatio(0.05);

	}
	 //전담 상담사는 짱아이고, 번호는 1111입니다. <- VIP만 추가

	@Override
	public void printInfo() {
		// TODO Auto-generated method stub
		super.printInfo();
		System.out.println("전담 상담사는 " + agentName + "이고, 번호는 " + agentNum + "입니다.");
	}
			
}
