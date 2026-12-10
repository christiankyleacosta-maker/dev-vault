package AccountManagement;

import java.io.*;
import java.util.*;

public class Main {
	
	private static int choosenFunction = -1, idNumber;
	private static String name, department, section, position;
	private static double digit;

	public static void main(String[] args) throws IOException {
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		ArrayList<Account> accounts = new ArrayList<>();
		
		do {
			printMenu();
			System.out.print("Enter: ");
			try {
				choosenFunction = Integer.parseInt(reader.readLine().trim());
				switch (choosenFunction) {
				//Exit the program
					case 0:
						System.out.println("\nExiting System...");
						break;
				
				//Create Account
					case 1:
						System.out.print("\nEnter name: ");
						name = reader.readLine().trim().toUpperCase();
						System.out.print("Enter department: ");
						department = reader.readLine().trim().toUpperCase();
						System.out.print("Enter section: ");
						section = reader.readLine().trim().toUpperCase();
						System.out.print("Enter idNumber: ");
						try {	
							idNumber = Integer.parseInt(reader.readLine().trim());
						}catch(NumberFormatException e) {	
							System.out.println("\n[Invalid input please enter an integer. Other input is will not be accepted]");
							break;
						}
						System.out.print("Enter position[Student/Teacher]:");
						position = reader.readLine().trim().toUpperCase();
						if(position.equalsIgnoreCase("Student")) {
							System.out.print("Enter grades: ");
							try {
								digit = Double.parseDouble(reader.readLine().trim());
							}catch(NumberFormatException e) {
								System.out.println("\n[Invalid Grades, String variable are invalid for a grade]");
								break;
							}
						}else if(position.equalsIgnoreCase("Teacher")) {
							System.out.print("Enter Salary: ");
							try {
								digit = Double.parseDouble(reader.readLine().trim());
							}catch(NumberFormatException e) {
								System.out.println("\n[Invalid Grades, String variable are invalid for a salary]");
								break;
							}
						}else {
							System.out.println("\n[Invalid Input please enter Teacher or Student. Other input will not be accepted.]");
							name = null;
							department = null;
							section = null;
							position = null;
							idNumber = 0;
							break;
						}
						Account newAccount = new Account(name,department,section,position,idNumber,digit);
						accounts.add(newAccount);
						break;
						
					//Delete a account
						case 2:
							int tempChoosen;
							System.out.println("\n====================");
							System.out.println("Deleting Account");
							System.out.println("====================");
							System.out.println("[0]: Return ");
							System.out.println("[1]: Coordinate Delete");
							System.out.println("[2]: Delete Previous");
							System.out.println("====================");
							System.out.print("Enter: ");
							try {
								tempChoosen = Integer.parseInt(reader.readLine().trim());
								switch(tempChoosen) {
								
								//Return to the program
									case 0:
										System.out.println("\nReturning to program...");
										break;
								//Targeted Delete
									case 1:
										System.out.print("Enter Index: ");
										try {
											int index = Integer.parseInt(reader.readLine().trim());
											if(accounts.isEmpty()) {
												System.out.println("\n[List is empty: Can't delete on empty list]");
												break;
											}else if(index < 0 || index > accounts.size() || index > accounts.size() - 1) {
												System.out.println("\n[Invalid Input: Integer must not be less than 0 or greater than or equal to the size of the list]");
												break;
											}else{
												Account remove = accounts.remove(index);
												System.out.println("\nTargeted Account: " + remove.getName());
												System.out.println("Removed Successfully");
											}
										}catch(NumberFormatException e) {
											System.out.print("\n[Invalid input please enter an integer. Other input is will not be accepted]");
											break;
										}
										break;
								//Default Delete
									case 2:
										int index = accounts.size() - 1;
										Account removed = accounts.remove(index);
										System.out.println("\nRemoved Successfully");
										System.out.println("Account: " + removed.getName());
										break;
								}
							}catch(NumberFormatException e) {
								System.out.println("Invalid input: Please enter a corresponding option.");
								break;
							}
							break;
				}
			}catch(NumberFormatException e) {
				System.out.println("\n!<Invalid Choosen function>!");
				choosenFunction = -1;
			}
		}while(choosenFunction != 0);

	}
	
	//Print Menu
	private static void printMenu() {
		System.out.println("\n====================");
		System.out.println("Main Menu");
		System.out.println("=====================");
		System.out.println("[0]: Exit Program");
		System.out.println("[1]: Create Account  ");
		System.out.println("[2]: Delete Account ");
		System.out.println("[3]: View Account");
		System.out.println("=====================");		
	}

}
