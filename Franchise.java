
public class Franchise {
	public Franchise(String name, String location) {
		this.name = name;
		this.location = location;
	}
	protected String name;
	protected  String location;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
}
