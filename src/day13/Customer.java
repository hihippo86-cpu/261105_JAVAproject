package day13;

public class Customer {
	
	
	private String customerId;
	private String customerName;
	private String grade;
	private int point;
	private double pointRatio;
	private double discountRatio;
	
	
	
	public Customer (String customerId,String customerName) {
		this.customerId =customerId;
		this.customerName = customerName;
		this.point = 0;
		this.pointRatio = 0.01;
		this.discountRatio=0;	
	}

	//포인트 적립 계산 메서드
	public int calculatePoint(int price) {
		
		//포인트 = 금액 * 포인트래시오
		//리턴 =  프라이스 - 디스카운 래시오
		//누적적립 += 사용하기
		
		//포인트 누적적립
		point += (int)(price * pointRatio);
	    // 할인금액
	    int discount = (int)(price * discountRatio);
		System.out.println("할인적용 후 결제 금액은 " + (price - discount) + " 원 입니다.");
		return price - (int)(price * discountRatio);
	}
	
	//출력메서드
//	 * - 홍길동 님은 Gold 고개이며, 현재 포인트는 5000점 입니다.
//	 * - 짱구님은 VIP 고객이며, 현재 포인트는 5000점 입니다.
//	 *   전담 상담사는 짱아이고, 번호는 1111입니다. <- VIP만 추가
	public void printInfo() {
		System.out.println(customerName + " 님은 " + grade + " 고객이며, 현재 포인트는 " + point + "점 입니다.");
		
	}
	
	public double getPointRatio() {
		return pointRatio;
	}


	public void setPointRatio(double pointRatio) {
		this.pointRatio = pointRatio;
	}


	public double getDiscountRatio() {
		return discountRatio;
	}


	public void setDiscountRatio(double discountRatio) {
		this.discountRatio = discountRatio;
	}


	public String getCustomerId() {
		return customerId;
	}


	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}


	public String getCustomerName() {
		return customerName;
	}


	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public String getGrade() {
		return grade;
	}


	public void setGrade(String grade) {
		this.grade = grade;
	}


	public int getPoint() {
		return point;
	}


	public void setPoint(int point) {
		this.point = point;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", grade=" + grade + ", point="
				+ point + ", pointRatio=" + pointRatio + ", discountRatio=" + discountRatio + "]";
	}


	
}
