package com.qsp.student_management_system.controller;

import java.util.List;
import java.util.Scanner;

import com.qsp.student_management_system.dao.StudentDao;
import com.qsp.student_management_system.entity.Student;

public class StudentController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentDao dao = new StudentDao();
		System.err.println("welcome to student managemant system");
		System.out.println();
		System.out.println("----------------------------------------");

		System.out.println("1. INSERT STUDENT RECORD");
		System.out.println("2. FETCH ALL STUDENT RECORD");
		System.out.println("3. FETCH STUDENT BY ID");
		System.out.println("4. UPDATE STUDENT BY ID");
		System.out.println("5. DELETE STUDENT BY ID");
		System.out.println("-------------------------------");
		System.out.println("PLEASE CHOOSE THE OPTION TO PERFORM CRUD OPERATION");

		int choice = sc.nextInt();
		switch (choice) {
		case 1: {
			System.out.println("enter the sid");
			int sid = sc.nextInt();

			System.out.println("enter the name");
			String name = sc.next();

			System.out.println("enter the age");
			int age = sc.nextInt();

			System.out.println("enter the gender");
			String gender = sc.next();

			System.out.println("enter the email");
			String email = sc.next();

			// convert the details into object
			Student std = new Student();
			std.setSid(sid);
			std.setName(name);
			std.setAge(age);
			std.setGender(gender);
			std.setEmail(email);

			boolean res = dao.saveStudent(std);

			if (res)
				System.out.println("data is inserted....");
			else
				System.out.println("data is not inserted");
			break;

		}
		case 2: {
			List<Student> std = dao.getAllStudent();
			for (Student student : std) {
				System.out.println("Sid :" + student.getSid());
				System.out.println("Name :" + student.getName());
				System.out.println("Age :" + student.getAge());
				System.out.println("Gender :" + student.getGender());
				System.out.println("Email :" + student.getEmail());
				System.out.println("--------------------------------");

			}
			break;
		}
		case 5: {
			System.out.println("please enter sid to delete student");
			int sid = sc.nextInt();
			boolean res = dao.deleteStudentByID(sid);
			if (res)
				System.out.println("data is deleted");
			else
				System.err.println("given id is not found");

			break;
		}

		case 4: {
			System.out.println("please enter id for update");
			int sid = sc.nextInt();
			System.out.println("enter email for update");
			String email = sc.next();

			boolean b = dao.updateStudentEmail(sid, email);
			if (b)
				System.out.println("data is updated ....");
			else
				System.out.println("data is not updated");
		}

		case 3: {
			System.out.println("please enter sid to fetch student");
			int sid = sc.nextInt();

			Student student = dao.getStudentById(sid);

			if (student != null) {
				System.out.println("Sid :" + student.getSid());
				System.out.println("Name :" + student.getName());
				System.out.println("Age :" + student.getAge());
				System.out.println("Gender :" + student.getGender());
				System.out.println("Email :" + student.getEmail());
			} else {
				System.out.println("student not found");
			}
			break;
		}

		}

	}
}
