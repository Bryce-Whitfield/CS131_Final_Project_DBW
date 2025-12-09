
public class DeliveryTruck {
	private int daysTillArrive;
	private int stock;
	private boolean delivered;
	
	
	public DeliveryTruck(int daysTillArrive, int stock) {
		this.daysTillArrive = daysTillArrive;
		this.stock = stock;
		this.delivered = false;

	}



	public int getDaysTillArrive() {
		return daysTillArrive;
	}

	public void setDaysTillArrive(int daysTillArrive) {
		if(daysTillArrive < 0) {
			this.daysTillArrive = 0;
		}else {
			this.daysTillArrive = daysTillArrive;
		}
	}



	public int getStock() {
		return stock;
	}



	public void setStock(int stock) {
		this.stock = stock;
	}



	public boolean isDelivered() {
		return delivered;
	}



	public void setDelivered(boolean delivered) {
		this.delivered = delivered;
	}

}
