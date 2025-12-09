
public class ToyDeliveryTruck extends DeliveryTruck {
	private ToyFranchise destination;
	private ToyItem item;
	
	public ToyDeliveryTruck(int daysTillArrive, int stock, ToyFranchise destination, ToyItem item) {
		super(daysTillArrive, stock);
		this.destination = destination;
		this.item = item;
	}

	public ToyFranchise getDestination() {
		return destination;
	}

	public void setDestination(ToyFranchise destiation) {
		this.destination = destiation;
	}

	public ToyItem getItem() {
		return item;
	}

	public void setItem(ToyItem item) {
		this.item = item;
	}
}
