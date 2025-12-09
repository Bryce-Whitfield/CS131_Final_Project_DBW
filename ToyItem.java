
public class ToyItem extends Item{
	private int stock;
	public ToyItem(String name, double price) {
		super(name, price);
		this.stock = 100;
	}
	
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		if(stock>=0) {
			this.stock = stock;
		} else {
			this.stock = 0;
		}
	}
}
