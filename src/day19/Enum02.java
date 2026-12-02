package day19;

enum Category {
	// 상품 카테고리 (부가세)
	// 상수 + 부가 정보

	FOOD(0.1), CLOTHING(0.08), ELECTRONICS(0.15);

	private final double vatRate;

	Category(double vatRate) {
		this.vatRate = vatRate;

	}

	public double getVatRate() {
		return vatRate;
	}
}
//상품 클래스 : name, category, price and tax
class Product{
	private String name;
	private Category category;
	private int price;
	
	public Product(String name, Category category, int price) {
		this.name = name;
		this.category = category;
		this.price= price;
	}
	
	//부가세 포함 가격 계산 매서드
	public int getPriceWithVat() {
		double vat = category.getVatRate() * price;
		return (int) (price + vat);
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", category=" + category + ", price=" + price + "]";
	}
	
	
}

public class Enum02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Product p = new Product("초밥",Category.FOOD,20000);
		System.out.println(p);
		System.out.println("금액: "+p.getPriceWithVat());

	}

}
