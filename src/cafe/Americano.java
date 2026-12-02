package cafe;

public class Americano extends Coffee {

	private int extra_price = 500;
	private boolean extraWater;
	
	
    public Americano(int count, boolean extraWater) {

        super("아메리카노", 2000, "물", 500, count);

        this.extraWater = extraWater;
    }


	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		int totalPrice = price;
		if(extraWater == true) {
			totalPrice += extra_price;
		}
		return totalPrice * count;
					
	}


	@Override
	public String getDescription() {
	    if (extraWater == true) {
	    return "물 추가";
		}
	    return "";
	}
}
	

