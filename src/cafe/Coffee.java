package cafe;

public abstract class Coffee {

	protected String menuName;
	protected int price;
	protected String option;
	protected int optionPrice;
	protected int count;

	public Coffee() {

	}

	public Coffee(String menuName, int price, String option, int optionPrice, int count) {

		this.menuName = menuName;
		this.price = price;
		this.option = option;
		this.optionPrice = optionPrice;
		this.count = count;
	}

	public abstract int getPrice();

	public abstract String getDescription();

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
	}

	public int getOptionPrice() {
		return optionPrice;
	}

	public void setOptionPrice(int optionPrice) {
		this.optionPrice = optionPrice;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public void setPrice(int price) {
		this.price = price;
	}

}
