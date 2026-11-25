package com.kodewala.collections1;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {
		
		// create a container which will hold something(objects)
		
		ArrayList<String> learners = new ArrayList<String>();
		// Storing the data
		learners.add("Gautam"); // Stored first 
		learners.add("Prince");
		learners.add("Aman");
		learners.add("Rohit");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add("Aman");
		learners.add("Rohit");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add("Aman");
		learners.add("Rohit");
		learners.add("Gautam");
		learners.add("Aman");
		learners.add(null);
		learners.add(null);
		// read the data from container / arraylist
		
		System.out.println(learners); // while reading --> Gautam

	}

}
