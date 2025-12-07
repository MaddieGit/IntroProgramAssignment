import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class MainUtils {

	//USER LIST COLLECTOR 
	private static ArrayList<String> accessLog = new ArrayList<>();
	private static ArrayList<User> userList = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);
	
	
	//WELCOMING THE USER 
	public static void greeting() {
		System.out.println("\n*** Welcome to the User System ***");
	}
	
	//PASSWORD CHECK
	public static boolean passwordCheck(String password) {
		if(password.length() < 4 || password.length() > 12) {
			System.out.println("Too short (minimum 4 and maximum 12 characters)!");
			return false;
		}
		
		//DOES PASSWORD INCLUDE NUMBERS 
		//LOOP THROUGH THE PASSWORD CHARACTERS AND CHECK
		boolean numbers = false;
		for(char c: password.toCharArray()) {
			if(Character.isDigit(c)) {
				numbers = true;
			}
		}
		if(!numbers) {
			System.out.println("Password doesn not contain numbers!");
			return false;
		}
		
		return true;
	}
	
	//ADDING THE USER 
	static void addUser() throws IOException {
		
		//COLLECTING USER CREDENTIALS 
		System.out.print("Enter username: ");
		String name = scanner.nextLine().toLowerCase();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().toLowerCase();

        if(!passwordCheck(password)) {
        	System.out.println("User not added please try again!");
        	return;
        }
        
        System.out.print("Is this user an admin? (yes/no): ");
        String type = scanner.nextLine().toLowerCase();
        
        //USER ROLE VALIDATION 
        if (type.equals("yes")|| type.equals("y")) {
            userList.add(new AdminUser(name, password, true));
            System.out.println("Admin user added: " + name);
        } else {
            userList.add(new User(name, password, true));
            System.out.println("Regular user added: " + name);
        }
        
      //STORING USER FULE
      UsersRecord();
        
	}
	
	//VIEWING THE USER LIST 
	public static void viewUsers() {
        System.out.println("\n*** USER LIST ***");
        
        if (userList.isEmpty()) {
            System.out.println("No users yet.");
        } else {
            for (int user = 0; user < userList.size(); user++) { 
                //System.out.println(user);
                System.out.println(userList.get(user));
            }
        }
    }
	
	//USER SEARCH/NAVIGATION
	public static void searchUser() {
		System.out.println("Enter username to search: ");
		
		String name = scanner.nextLine();
		
		boolean userFound = false;
		
		for (int i = 0; i < userList.size(); i++) {
			User user = userList.get(i);
			
			if(user.get_username().equalsIgnoreCase(name)) {
				System.out.println("Found: "+user);
				userFound = true;
				break;
			}
		}
		
		if(!userFound) {
			System.out.println("User not found!");
		}
	}
	
	//USER SIMULATOR - LOGGING 
	public static void simulateLogin() {
		
		System.out.print("Enter username to log in: ");
        String name = scanner.nextLine().toLowerCase();

        System.out.print("Enter password: ");   // 
        String password = scanner.nextLine().toLowerCase();   // password exists

        boolean found = false;
        
        //CHECKING IF THE USER EXISTS
        for (int i = 0; i < userList.size(); i++) {
            User users = userList.get(i);

            if (users.get_username().equalsIgnoreCase(name) && users.get_password().equalsIgnoreCase(password)) {
                found = true;
                if (users.isRunning()) {
                    System.out.println("Login successful! Welcome " + name);
                    users.printRole();
                } else {
                    System.out.println("User is deactivated. Cannot log in.");
                    accessLog.add("Failed: "+ name);
                }
                break;
            }
        }
        if (!found) {
            System.out.println("User not found.");
        }
		
	}
	
	//REMOVING A USER FROM THE PROGRAM
	public static void deactivateUser() {
        System.out.print("Enter username to deactivate: ");
        String name = scanner.nextLine();

        System.out.println("Enter password to deactivate "+ name+": ");
        String password = scanner.next();

        //IF THE USER EXISTS CHECK AND REMOVE IF THEIR PASSWORD MATCHES 
        for (User user : userList) {
            if(user.get_username().equalsIgnoreCase(name)){
                if (user.get_password().equalsIgnoreCase(password)) {
                user.isNotRunning();
                System.out.println("User '" + name + "' has been deactivated.");
                return;
            }
            }
            
        }
        System.out.println("User not found.");
    }
	
	
	//STORE USER DATA AND SAVE THEM TO A FILE 
	//throwing ioexception was suggested by the eclipse auto correct
	public static void UsersRecord() throws IOException {
		try(PrintWriter writer = new PrintWriter(new FileWriter("UserRecord.txt"))){
			for(int i = 0; i < userList.size(); i++) {
				User user = userList.get(i);
				
				boolean userRole = user instanceof AdminUser;
				
				writer.println(
						user.get_username() + ","+
						user.get_password() + ","+
						userRole + ","+
						user.isRunning()
						);
			}	
		}
		catch(FileNotFoundException e) {
				System.out.println("File not found: " + e.getMessage());
			}
			catch (ArrayIndexOutOfBoundsException e){
				System.out.println("Invalid input!");
			}
	}
	
	//LOADING USERS FROM THE USER RECORD FILE
	public static void loadUsers() {
		File file = new File("UserRecord.txt");
		
		if(!file.exists()) return;
		
		try(Scanner fileScanner = new Scanner(file)){
			while(fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				
				String[] section = line.split(",");
				
				String username = section[0];
				String password = section[1];
				boolean userRole = Boolean.parseBoolean(section[2]);
				boolean isRunning = Boolean.parseBoolean(section[3]);
				
				
				if(userRole) {
					userList.add(new AdminUser(username, password, isRunning));
				}
				else {
					userList.add(new User(username, password, isRunning));
				}
			}
		}
		catch(FileNotFoundException e) {
			System.out.println("The users record file was not found!");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid value found in the uers file!");
		}
		catch(IllegalArgumentException e) {
			System.out.println("Invalid value found in the record!");
		}
	}
	
}
