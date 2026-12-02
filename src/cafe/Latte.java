package cafe;

public class Latte extends Coffee {

	
	private int extra_price = 1000;
	private boolean extraMilk;
	
	
	public Latte (int count, boolean extraMilk) {
		super("cafeLatte", 3000,"우유",1000, count);
	     this.extraMilk = extraMilk;
	}


	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		int totalPrice = price;
		if(extraMilk == true) {
			totalPrice += extra_price;
		}
		return totalPrice * count;
	}


	@Override
	public String getDescription() {
	    if (extraMilk == true) {
	    return "우유 추가";
		}
	    return "";
	}
	
	
}
