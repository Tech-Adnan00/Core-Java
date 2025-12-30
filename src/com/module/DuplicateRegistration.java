package com.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Employee {
	private String email;
	private String name;

	public Employee(String email, String name) {
		this.email = email;
		this.name = name;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Employee employee = (Employee) o;
		return Objects.equals(email, employee.email);

	}

	@Override
	public int hashCode() {
		return Objects.hash(email);
	}

	@Override
	public String toString() {
		return "Employee{name='" + name + "', email='" + email + "'}";
	}
}

class UserWithNullHashCode {
	private String email;
	private String name;

	public UserWithNullHashCode(String email, String name) {
		this.email = email;
		this.name = name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email);
	}

	@Override
	public String toString() {
		return "User{name='" + name + "', email='" + email + "'}";
	}
}

public class DuplicateRegistration {
	public static void main(String[] args) {

		System.out.println("=== CASE 1: Employee objects in List ===");
		List<Employee> list1 = new ArrayList<>();
		list1.add(new Employee("addu@.com", "John"));
		list1.add(new Employee("addu@.com", "Johnny Duplicate"));

		System.out.println("Employees in List1:");
		for (Employee e : list1) {
			System.out.println(e);
		}

		System.out.println("CASE 2: UserWithNullHashCode objects in List");
		List<UserWithNullHashCode> list2 = new ArrayList<>();
		list2.add(new UserWithNullHashCode("adnan@.com", "ahmad"));
		list2.add(new UserWithNullHashCode("adnan@.com", "ahmad Duplicate"));

		System.out.println("Users in List2");
		for (UserWithNullHashCode u : list2) {
			System.out.println(u);
		}
	}
}
