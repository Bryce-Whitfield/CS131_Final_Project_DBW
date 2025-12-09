import java.util.Scanner;
public class Application {
	public static Scanner scnr = new Scanner(System.in);
	public static void main(String[] args) {
		User user = new User();
		user.loadUserActions();
	}

}
