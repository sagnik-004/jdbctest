package com;

import model.Student;
import exception.InvalidStudentDataException;
import DAO.MySQLStudentDAO;
import DAO.StudentDAO;
import java.util.List;
import java.util.Scanner;

public class App {
	
	private static void validateStudent(Student s) throws InvalidStudentDataException {

		if (s.getName() == null || s.getName().isEmpty() || s.getName().matches("\\d+")) {
			throw new InvalidStudentDataException("Invalid Name!");
		}

		if (!s.getEmail().contains("@")) {
			throw new InvalidStudentDataException("Invalid Email!");
		}

		if (s.getAge() <= 0) {
			throw new InvalidStudentDataException("Age must be positive!");
		}

		if (String.valueOf(s.getMobile()).length()!=10) {
			throw new InvalidStudentDataException("Mobile must be 10 digits!");
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		StudentDAO dao = new MySQLStudentDAO();

		while (true) {

			System.out.println("\n1.Add Student");
			System.out.println("2.View All");
			System.out.println("3.Update Email by Mobile");
			System.out.println("4.Delete by ID");
			System.out.println("5.Exit");

			int choice = sc.nextInt();

			try {
				switch (choice) {

				case 1:
					sc.nextLine();
					System.out.print("Name: ");
					String name = sc.nextLine();

					System.out.print("Email: ");
					String email = sc.nextLine();

					System.out.print("Age: ");
					int age = sc.nextInt();

					sc.nextLine();
					System.out.print("Mobile: ");
					long mobile = sc.nextLong();

					Student student = new Student(name, email, age, mobile);

					validateStudent(student);
					dao.addStudent(student);
					break;

				case 2:
					List<Student> list = dao.viewAllStudents();
					list.forEach(s -> System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " "
							+ s.getAge() + " " + s.getMobile()));
					break;

				case 3:
					sc.nextLine();
					System.out.print("Mobile: ");
					long mob = sc.nextLong();
					sc.nextLine();
					System.out.print("New Email: ");
					String newEmail = sc.nextLine();
					dao.updateEmailByMobile(mob, newEmail);
					break;

				case 4:
					System.out.print("Enter ID: ");
					int id = sc.nextInt();
					dao.deleteStudentById(id);
					break;

				case 5:
					System.out.println("Exiting...");
					System.exit(0);
				}
			} catch (InvalidStudentDataException e) {
				System.out.println("Validation Error: " + e.getMessage());
			} catch (Exception e) {
				System.out.println("Database Error: " + e.getMessage());
			}
		}
	}
}