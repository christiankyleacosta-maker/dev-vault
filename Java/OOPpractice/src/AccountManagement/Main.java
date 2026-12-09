package AccountManagement;

import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		ArrayList<Account> accounts = new ArrayList<>();
		int choosenFunction = -1;
		String name, department, section, position;
		double grades, salary;
		
		do {
			printMenu();
			System.out.print("Enter: ");
			try {
				choosenFunction = Integer.parseInt(reader.readLine().trim());
				switch (choosenFunction) {
				
				//Create Account
					case 1:
						System.out.print("\nEnter name: ");
						name = reader.readLine().trim();
						System.out.print("Enter department: ");
						department = reader.readLine().trim();
						System.out.print("Enter section: ");
						section = reader.readLine().trim();
						System.out.print("Enter position[Student/Teacher]:");
						position = reader.readLine().trim();
						if(position.equalsIgnoreCase("Student")) {
							System.out.print("Enter grades: ");
							try {
								grades = Double.parseDouble(reader.readLine().trim());
							}catch(NumberFormatException e) {
								System.out.println("Invalid Grades, String variable are invalid for a grade");
							}
						}else if(position.equalsIgnoreCase("Teacher")) {
							System.out.print("Enter Salary: ");
							try {
								salary = Double.parseDouble(reader.readLine().trim());
							}catch(NumberFormatException e) {
								System.out.println("Invalid Grades, String variable are invalid for a salary");
							}
						}else {
							System.out.println("\n[Invalid Input please enter Teacher or Student. Other input will not be accepted.]");
							name = null;
							department = null;
							section = null;
							position = null;
						}
						break;
				}
			}catch(NumberFormatException e) {
				System.out.println("\n!<Invalid Choosen function>!");
				choosenFunction = -1;
			}
		}while(choosenFunction != 0);

	}
	
	private static void printMenu() {
		System.out.println("\n====================");
		System.out.println("Choose a function");
		System.out.println("=====================");
		System.out.println("[0]: Exit Program");
		System.out.println("[1]: Create Account  ");
		System.out.println("=====================");		
		
	}

}
