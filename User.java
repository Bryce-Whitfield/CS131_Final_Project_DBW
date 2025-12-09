import java.util.Random;
public class User {
	private FoodFranchise[] franchiseListFood = new FoodFranchise[0];
	private ToyFranchise[] franchiseListToy = new ToyFranchise[0];
	private FoodDeliveryTruck[] activeFoodTrucks = new FoodDeliveryTruck[0];
	private ToyDeliveryTruck[] activeToyTrucks = new ToyDeliveryTruck[0];
	
	public User() {
		
	}
	
	public static void clearScreen() {
		for(int i = 0;i<100;i++) {
			System.out.println("");
		}
	}
	

	   /**
     @param int input: identifies the action to execute
     */
	public void executeUserAction(int input) {
		if(input == 0) {
			createFoodFranchise();
		} else if (input == 1) {
			createToyFranchise();
		} else if (input == 2) {
			addMenuItem();
		} else if (input == 3) {
			addToyItem();
		} else if (input == 4) {
			viewFranchiseDetails();
		} else if (input == 5) {
			orderItemStock();
		} else if (input == 6) {
			passDay();
		} else if (input == 7) {
			passWeek();
		} else if (input == 8) {
			checkTrucks();
		}
	}
	

	public void loadUserActions() { 
		int input = 0;
		System.out.println();
		while(input != 10) {
			System.out.println("");
			System.out.println("0 - Create Food Franchise");
			System.out.println("1 - Create Toy Franchise");
			System.out.println("2 - Add Food to Menu");
			System.out.println("3 - Add Toy to Store");
			System.out.println("4 - View Franchise Details");
			System.out.println("5 - Order Item Stock");
			System.out.println("6 - Pass Day");
			System.out.println("7 - Pass Week");
			System.out.println("8 - Check Trucks");
			System.out.println("10 - Quit");
			System.out.println("Choose an action");
			ensureInteger();
			input = Application.scnr.nextInt();
			Application.scnr.nextLine();
			executeUserAction(input);
			
		}
	}
	
	private void orderItemStock() {
		clearScreen();
		System.out.println("0 - Select Food Franchise");
		System.out.println("1 - Select Toy Store");
		ensureInteger();
		int input = Application.scnr.nextInt();
		while((input>1)||(input<0)) {
			System.out.println("Please Enter a Valid Integer");
			ensureInteger();
			input = Application.scnr.nextInt();
		}
		Application.scnr.nextLine();
		if(input == 0) {
			clearScreen();
			if(franchiseListFood.length == 0) {
				System.out.println("No Valid Food Franchises Created");
			} else {
				System.out.println("Select Franchise");
				for(int i = 0;i<franchiseListFood.length;i++) {
					System.out.println(""+i+" - "+franchiseListFood[i].getName()+" at "+
							franchiseListFood[i].getLocation());
				}
				ensureInteger();
				int franchise_index = Application.scnr.nextInt();
				Application.scnr.nextLine();
				FoodFranchise selected_franchise = franchiseListFood[franchise_index];
				clearScreen();
				FoodItem [] items = franchiseListFood[franchise_index].getMenuItems();
				for(int y = 0;y<items.length;y++) {
					System.out.println(""+y+" - "+items[y].getName()+" currently at "+items[y].getStock()+" items in stock");
				}
				ensureInteger();
				int item_index = Application.scnr.nextInt();
				FoodItem selected_item = items[item_index];
				addTruck(new FoodDeliveryTruck(3,50, selected_franchise, selected_item));
				clearScreen();
				System.out.println("Successfully Ordered "+activeFoodTrucks[activeFoodTrucks.length-1].getStock()+
						" units of "+activeFoodTrucks[activeFoodTrucks.length-1].getItem().getName()+
						" to "+activeFoodTrucks[activeFoodTrucks.length-1].getDestination().getName());
			}	
		} else if (input == 1) {
			clearScreen();
			if(franchiseListToy.length == 0) {
				System.out.println("No Valid Toy Franchises Created");
			} else {
				System.out.println("Select Franchise");
				for(int i = 0;i<franchiseListToy.length;i++) {
					System.out.println(""+i+" - "+franchiseListToy[i].getName()+" at "+
							franchiseListToy[i].getLocation());
				}
				ensureInteger();
				int franchise_index = Application.scnr.nextInt();
				Application.scnr.nextLine();
				ToyFranchise selected_franchise = franchiseListToy[franchise_index];
				clearScreen();
				ToyItem [] items = franchiseListToy[franchise_index].getStoreToys();
				for(int y = 0;y<items.length;y++) {
					System.out.println(""+y+" - "+items[y].getName()+" currently at "+items[y].getStock()+" items in stock");
				}
				ensureInteger();
				int item_index = Application.scnr.nextInt();
				ToyItem selected_item = items[item_index];
				addTruck(new ToyDeliveryTruck(3,50, selected_franchise, selected_item));
				clearScreen();
				System.out.println("Successfully Ordered "+activeToyTrucks[activeToyTrucks.length-1].getStock()+
						" units of "+activeToyTrucks[activeToyTrucks.length-1].getItem().getName()+
						" to "+activeToyTrucks[activeToyTrucks.length-1].getDestination().getName());
			}
		}
	}
	
	private void checkTrucks() {
		for(int i = 0;i<activeFoodTrucks.length;i++) {
			System.out.println("" + activeFoodTrucks[i].getDestination().getName()+" " + activeFoodTrucks[i].getItem().getName()+activeFoodTrucks[i].getDaysTillArrive());
		}
	}
	   /**
     @param FoodDeliveryTruck new_truck: truck to add to food trucks list
     */
	private void addTruck(FoodDeliveryTruck new_truck) {
		FoodDeliveryTruck[] newActiveTrucks = new FoodDeliveryTruck[activeFoodTrucks.length + 1];
		for(int i = 0; i<newActiveTrucks.length;i++) {
			if(i==newActiveTrucks.length-1) {
				newActiveTrucks[i]= new_truck;
			} else {
				newActiveTrucks[i] = activeFoodTrucks[i];
			}
		}
		activeFoodTrucks = newActiveTrucks;
	}
	   /**
     @param ToyDeliveryTruck new_truck: truck to add to toy trucks list
     */
	private void addTruck(ToyDeliveryTruck new_truck) {
		ToyDeliveryTruck[] newActiveTrucks = new ToyDeliveryTruck[activeToyTrucks.length + 1];
		for(int i = 0; i<newActiveTrucks.length;i++) {
			if(i==newActiveTrucks.length-1) {
				newActiveTrucks[i]= new_truck;
			} else {
				newActiveTrucks[i] = activeToyTrucks[i];
			}
		}
		activeToyTrucks = newActiveTrucks;
	}
	
	private void passWeek() {
		clearScreen();
		for(int i = 0;i<7;i++) {
			passDay();
		}
	}
	
	private void passDay() {
		clearScreen();
		System.out.println("--Deliveries--");
		for(int d = 0;d<activeFoodTrucks.length;d++) {
			activeFoodTrucks[d].setDaysTillArrive(activeFoodTrucks[d].getDaysTillArrive()-1);
			if(activeFoodTrucks[d].getDaysTillArrive() == 0 && activeFoodTrucks[d].isDelivered() == false) {
				activeFoodTrucks[d].setDelivered(true);
				activeFoodTrucks[d].getItem().setStock(activeFoodTrucks[d].getStock() + activeFoodTrucks[d].getItem().getStock());
				System.out.println("Delivered "+activeFoodTrucks[d].getItem().getName()+" to "+activeFoodTrucks[d].getDestination().getName());
			}
		}
		for(int t = 0;t<activeToyTrucks.length;t++) {
			activeToyTrucks[t].setDaysTillArrive(activeToyTrucks[t].getDaysTillArrive()-1);
			if(activeToyTrucks[t].getDaysTillArrive() == 0 && activeToyTrucks[t].isDelivered() == false) {
				activeToyTrucks[t].setDelivered(true);
				activeToyTrucks[t].getItem().setStock(activeToyTrucks[t].getStock() + activeToyTrucks[t].getItem().getStock());
				System.out.println("Delivered "+activeToyTrucks[t].getItem().getName()+" to "+activeToyTrucks[t].getDestination().getName());
			}
		}
		Random rand = new Random();
		for(int i = 0;i<franchiseListFood.length;i++) {
			for(int g = 0;g<franchiseListFood[i].getMenuLength();g++) {
				int num = rand.nextInt(11) + 10;
				franchiseListFood[i].getMenuItems()[g].setStock(franchiseListFood[i].getMenuItems()[g].getStock() - num);
			}
		}
		for(int h = 0;h<franchiseListToy.length;h++) {
			for(int j = 0;j<franchiseListToy[h].getStoreToysLength();j++) {
				int num = rand.nextInt(11) + 10;
				franchiseListToy[h].getStoreToys()[j].setStock(franchiseListToy[h].getStoreToys()[j].getStock() - num);
			}
		}
		for(int i = 0;i<franchiseListFood.length;i++) {
			franchiseListFood[i].printDetails();
		}
		for(int k = 0;k<franchiseListToy.length;k++) {
			franchiseListToy[k].printDetails();
		}
		System.out.println("Day Successfully Passed, See Above for Details\nPress Enter to Continue.");
		String wait = Application.scnr.nextLine();
		clearScreen();
	}
	
	private void viewFranchiseDetails() { //fully stupid proof 
		clearScreen();
		System.out.println("0 - Select Food Franchise");
		System.out.println("1 - Select Toy Store");
		System.out.println("2 - All Franchises");
		ensureInteger();
		int input = Application.scnr.nextInt();
		while((input>2)||(input<0)) {
			System.out.println("Please Enter a Valid Integer");
			ensureInteger();
			input = Application.scnr.nextInt();
		}
		Application.scnr.nextLine();
		if(input == 0) {
			clearScreen();
			if(franchiseListFood.length == 0) {
				System.out.println("No Valid Food Franchises Created");
			} else {
				System.out.println("Select Franchise");
				for(int i = 0;i<franchiseListFood.length;i++) {
					System.out.println(""+i+" - "+franchiseListFood[i].getName()+" at "+
							franchiseListFood[i].getLocation());
			}
				ensureInteger();
			int franchise_index = Application.scnr.nextInt();
			Application.scnr.nextLine();
			franchiseListFood[franchise_index].printDetails();
			System.out.println("Press Enter to Continue.");
			String wait = Application.scnr.nextLine();
			clearScreen();
			}	
		} else if(input == 1) {
			clearScreen();
			if(franchiseListToy.length == 0) {
				System.out.println("No Valid Toy Franchises Created");
			} else {
				System.out.println("Select Franchise");
				for(int i = 0;i<franchiseListToy.length;i++) {
						System.out.println(""+i+" - "+franchiseListToy[i].getName()+" at "+
								franchiseListToy[i].getLocation());
				}
				ensureInteger();
				int franchise_index = Application.scnr.nextInt();
				Application.scnr.nextLine();
				franchiseListToy[franchise_index].printDetails();
				System.out.println("Press Enter to Continue.");
				String wait = Application.scnr.nextLine();
				clearScreen();
			}
		}
	}
	
	private void ensureInteger() {
		while ((!Application.scnr.hasNextInt())) { 
            System.out.println("Please Enter an Integer.");
            Application.scnr.nextLine();
        }
	}
	private void ensureDouble() {
		while ((!Application.scnr.hasNextDouble())) { 
            System.out.println("Please Enter a Double.");
            Application.scnr.nextLine();
        }
	}
	
	private void addToyItem() {
		clearScreen();
		System.out.println("Select Franchise");
		for(int i = 0;i<franchiseListToy.length;i++) {
				System.out.println(""+i+" - "+franchiseListToy[i].getName()+" at "+
						franchiseListToy[i].getLocation());
		}
		ensureInteger();
		int franchise_index = Application.scnr.nextInt();
		Application.scnr.nextLine();
		ToyFranchise selected_franchise = franchiseListToy[franchise_index];
		System.out.println();
		System.out.println(selected_franchise.getName()+" selected");
		System.out.println("Toy name?: ");
		String name = Application.scnr.nextLine();
		System.out.println("Toy price?: ");
		ensureDouble();
		double price = Application.scnr.nextDouble();
		selected_franchise.addToyItem(name, price);
		clearScreen();
		System.out.println("Successfully added " + selected_franchise.getStoreToys()[selected_franchise.getStoreToysLength()-1].getName()+
				" for " + selected_franchise.getStoreToys()[selected_franchise.getStoreToysLength()-1].getPrice()+
				" to " + selected_franchise.getName());
		System.out.println();
	}
	
	private void addMenuItem() {
		clearScreen();
		System.out.println("Select Franchise");
		for(int i = 0;i<franchiseListFood.length;i++) {
				System.out.println(""+i+" - "+franchiseListFood[i].getName()+" at "+
						franchiseListFood[i].getLocation());
		}
		ensureInteger();
		int franchise_index = Application.scnr.nextInt();
		while(franchise_index>=franchiseListFood.length) {
			System.out.println("Invalid Selection, Please Try Again.");
			franchise_index = Application.scnr.nextInt();
		}
		Application.scnr.nextLine();
		FoodFranchise selected_franchise = franchiseListFood[franchise_index];
		System.out.println();
		System.out.println(selected_franchise.getName()+" selected");
		System.out.println("Item name?: ");
		String name = Application.scnr.nextLine();
		System.out.println("Item price?: ");
		ensureDouble();
		double price = Application.scnr.nextDouble();
		selected_franchise.addMenuItem(name, price);
		clearScreen();
		System.out.println("Successfully added " + selected_franchise.getMenuItems()[selected_franchise.getMenuLength()-1].getName()+
				" for " + selected_franchise.getMenuItems()[selected_franchise.getMenuLength()-1].getPrice()+
				" to " + selected_franchise.getName());
		System.out.println();
	}
	   /**
     @param FoodFranchise new_franchise: franchise to add to food franchise list
     */
	private void addFranchise(FoodFranchise new_franchise) {
		FoodFranchise[] newFranchiseList = new FoodFranchise[franchiseListFood.length + 1];
		for(int i = 0; i<newFranchiseList.length;i++) {
			if(i==newFranchiseList.length-1) {
				newFranchiseList[i]=new_franchise;
			} else {
				newFranchiseList[i] = franchiseListFood[i];
			}
		}
		franchiseListFood = newFranchiseList;
	}
	   /**
     @param ToyFranchise new_franchise: franchise to add to toy franchise list
     */
	private void addFranchise(ToyFranchise new_franchise) {
		ToyFranchise[] newFranchiseList = new ToyFranchise[franchiseListToy.length + 1];
		for(int i = 0; i<newFranchiseList.length;i++) {
			if(i==newFranchiseList.length-1) {
				newFranchiseList[i]=new_franchise;
			} else {
				newFranchiseList[i] = franchiseListToy[i];
			}
		}
		franchiseListToy = newFranchiseList;
	}
	
	private void createFoodFranchise() {
		clearScreen();
		System.out.println("Enter name: ");
		String name = Application.scnr.nextLine();
		System.out.println("Enter location: ");
		String location = Application.scnr.nextLine();
		addFranchise(new FoodFranchise(name, location));
		clearScreen();
		System.out.println("Successfully Created: " + franchiseListFood[franchiseListFood.length-1].getName() + 
				" at " +franchiseListFood[franchiseListFood.length-1].getLocation());
	}
	private void createToyFranchise() {
		clearScreen();
		System.out.println("Enter name: ");
		String name = Application.scnr.nextLine();
		System.out.println("Enter location: ");
		String location = Application.scnr.nextLine();
		addFranchise(new ToyFranchise(name, location));
		clearScreen();
		System.out.println("Successfully Created: " + franchiseListToy[franchiseListToy.length-1].getName() + 
				" at " +franchiseListToy[franchiseListToy.length-1].getLocation());
	}
}
