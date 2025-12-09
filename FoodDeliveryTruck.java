
public class FoodDeliveryTruck extends DeliveryTruck {
	private FoodFranchise destination;
	private FoodItem item;
	
	public FoodDeliveryTruck(int daysTillArrive, int stock, FoodFranchise destination, FoodItem item) {
		super(daysTillArrive, stock);
		this.destination = destination;
		this.item = item;
	}
	public FoodFranchise getDestination() {
		return destination;
	}
	public void setDestination(FoodFranchise destination) {
		this.destination = destination;
	}
	public FoodItem getItem() {
		return item;
	}
	public void setItem(FoodItem item) {
		this.item = item;
	}
}
