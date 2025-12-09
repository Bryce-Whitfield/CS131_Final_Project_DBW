
public class ToyFranchise extends Franchise{
	private ToyItem [] storeToys = {};
	public ToyFranchise(String name, String location){
		super(name, location);
	}
	// needs to be tested
	public void addToyItem(String name, double price) {
		ToyItem newItem = new ToyItem(name, price);
		ToyItem [] newToys = new ToyItem[storeToys.length + 1];
		for(int i = 0; i<newToys.length;i++) {
			if(i==newToys.length-1) {
				newToys[i]=newItem;
			} else {
				newToys[i] = storeToys[i];
			}
			storeToys = newToys;
		}
	}
	public ToyItem[] getStoreToys() {
		return storeToys;
	}
	public void setStoreToys(ToyItem[] storeToys) {
		this.storeToys = storeToys;
	}
	public int getStoreToysLength() {
		return storeToys.length;
	}
	public void printDetails() {
		String temp = "--"+getName()+"--";
		temp = temp + "\nLocation: "+getLocation();
		temp = temp + "\n-Toys- ";
		for(int i = 0;i<getStoreToysLength();i++) {
			temp = temp + "\n"+getStoreToys()[i].getName()+": "+getStoreToys()[i].getPrice()+"; "+getStoreToys()[i].getStock()+" remaining";
		}
		System.out.println(temp);
	}
}
