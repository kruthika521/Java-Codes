package AJ_Project_1;

import java.io.*;
import java.util.Scanner;

public class Student_Record_Management_console {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("===== Database Management System =====");
		System.out.println("1. Display Student Details");
		System.out.println("2. Display Employee Details");
		System.out.print("Enter your choice: ");

		int choice = sc.nextInt();

		try {

			BufferedReader br;
			String line;

			if (choice == 1) {

				br = new BufferedReader(new FileReader("C:\\AdvanceJava\\students.txt"));

				System.out.println("\n---------------- STUDENT DETAILS ----------------");
				System.out.println("USN\t\tNAME\t\tDOB\t\tBRANCH\tPROJECT\t\t\tCGPA");
				System.out.println(
						"---------------------------------------------------------------------------------------------");

				while ((line = br.readLine()) != null) {

					String data[] = line.split(",");

					System.out.println(data[0] + "\t" + data[1] + "\t" + data[2] + "\t" + data[3] + "\t" + data[4]
							+ "\t" + data[5]);
				}

				br.close();
			}

			else if (choice == 2) {

				br = new BufferedReader(new FileReader("C:\\AdvanceJava\\employees.txt"));

				System.out.println("\n---------------- EMPLOYEE DETAILS ----------------");
				System.out.println("EMP ID\tNAME\t\tAGE\tDESIGNATION\t\tSALARY\tPROJECT");
				System.out.println(
						"-------------------------------------------------------------------------------------");

				while ((line = br.readLine()) != null) {

					String data[] = line.split(",");

					System.out.println(data[0] + "\t" + data[1] + "\t" + data[2] + "\t" + data[3] + "\t" + data[4]
							+ "\t" + data[5]);
				}

				br.close();
			}

			else {

				System.out.println("Invalid Choice");
			}

		} catch (IOException e) {

			System.out.println("Error Reading File");
		}

		sc.close();
	}
}