package cafe;

public class Mocha extends Coffee {

	private int extra_price = 1500;
	private boolean extraChoco;

	public Mocha(int count, boolean extraChoco) {
		super("cafeMocha", 3500, "우유+초콜릿", 1500, count);
		this.extraChoco = extraChoco;
	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		int totalPrice = price;
		if (extraChoco == true) {
			totalPrice += extra_price;
		}
		return totalPrice * count;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		if (extraChoco == true) {
			return "초코 추가";
		}
		return "";
	}

}
