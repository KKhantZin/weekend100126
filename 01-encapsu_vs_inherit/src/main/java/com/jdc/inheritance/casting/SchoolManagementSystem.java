package com.jdc.inheritance.casting;

public class SchoolManagementSystem {
	public static void main(String[] args) {
		Student s = new Student("Mery", 25, "F001", 3.8);
		Teacher t = new Teacher("Mc Kim", 20, "Java", 2);
		Person p = new Person("Ye Gyi", 23);
		Person p1 = new Teacher("Mya Gyi", 28, "React", 1);

		// Upcasting (implicit)
		byte b = 10;
		int i = 20;
		i = b;

		// Up casting
		Person p2 = s;
		Person p3 = t;
//		System.out.println("===== Upcasting Demo ======");
//		p2.introduce();
//		p3.introduce();
		
		// Down casting
		System.out.println("===== Down casting =====");
		printDetail(s);
		System.out.println("------------------------");
		printDetail(t);
		
		// Wrong casting
		System.out.println("===== Wrong casting =====");
		Person p4 = new Person("Inzali", 25);
		if(p4 instanceof Student) {
			Student s1 = (Student) p4;
			s1.study();
		} else {
			System.err.println("p4 is not a student, can't downcasting.");
		}

	}

	static void printDetail(Person p) {
		p.introduce();

		if (p instanceof Student) {
			Student s = (Student) p;
			System.out.println("Student Id :: " + s.studentId + " GPA : " + s.gpa);
			s.study();
		} else if (p instanceof Teacher) {
			Teacher t = (Teacher) p;
			System.out.println("Subject : " + t.subject + " Experience : " + t.exp);
			t.learn();
		} else {
			System.err.println("Class Cast Exception.");
		}

	}

}
