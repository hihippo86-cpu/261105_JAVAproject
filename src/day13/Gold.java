package day13;

public class Gold extends Customer {
	
	public Gold (String customerId, String customerName) {
		super(customerId, customerName);
		super.setGrade("Gold");
		super.setDiscountRatio(0.05);
		super.setPointRatio(0.03);

	}
}
//적립률 3%, 할인율 5%
