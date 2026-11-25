package com.kodewala.collections3;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) 
	{
		// default capacity : 10
		ArrayList<String> list = new ArrayList<String>(10); // This will grow dynamically
		
		list.add("Bangalore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");

		list.add("Bangalore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");
		
		list.add("jaipur");
		
		System.out.println(list.get(3)); // getting 3rd element.

	}

}
