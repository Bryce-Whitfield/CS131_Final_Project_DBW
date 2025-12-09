
public class FoodFranchise extends Franchise {
	private FoodItem [] menuItems = {};
	public FoodFranchise(String name, String location){
		super(name, location);
	}
	
	public void addMenuItem(String name, double price) {
		FoodItem newItem = new FoodItem(name, price);
		FoodItem [] newMenu = new FoodItem[menuItems.length + 1];
		for(int i = 0; i<newMenu.length;i++) {
			if(i==newMenu.length-1) {
				newMenu[i]=newItem;
			} else {
				newMenu[i] = menuItems[i];
			}
			menuItems = newMenu;
		}
	}

	public FoodItem[] getMenuItems() {
		return menuItems;
	}

	public void setMenuItems(FoodItem[] menuItems) {
		this.menuItems = menuItems;
	}
	public int getMenuLength() {
		return menuItems.length;
	}
	public void printDetails() {
		String temp = "--"+getName()+"--";
		temp = temp + "\nLocation: "+getLocation();
		temp = temp + "\n -Menu- ";
		for(int i = 0;i<getMenuLength();i++) {
			temp = temp + "\n"+getMenuItems()[i].getName()+": "+getMenuItems()[i].getPrice()+"; "+getMenuItems()[i].getStock()+" remaining";
		}
		System.out.println(temp);
	}
}
