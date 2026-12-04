package com.kodewala.collections8;

import java.util.HashSet;
import java.util.Set;

public class Driver3 {
	public static void main(String[] args) {
		Employee e1 = new Employee("Rakeeb", "Kumar");
		Employee e2 = new Employee("Rakeeb", "Kumar");

		System.out.println(e1.equals(e2)); // false ==
		System.out.println(e1.hashCode() + " " + e2.hashCode());
		Set<Employee> set = new HashSet<Employee>();

		set.add(e1);
		set.add(e2);
		
		System.out.println(set.size());
	}
}

class Employee {

	String name;
    String lastName;
	

	public Employee(String name, String lastName) {
		super();
		this.name = name;
		this.lastName = lastName;
	}

	@Override
	public boolean equals(Object e2) {
		System.out.println("Employee.equals().............................");
		Employee emp2 = (Employee) e2; // Object obj = new Employee();
		boolean result = emp2.name.equals(this.name) && emp2.lastName.equals(this.lastName);
		return result;
	}

	@Override
	public int hashCode() {
		
		int hash = this.name.hashCode() + this.lastName.hashCode();
		return hash;
	}

}
