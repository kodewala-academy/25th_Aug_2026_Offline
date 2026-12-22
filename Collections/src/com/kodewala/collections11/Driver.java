package com.kodewala.collections11;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>(); // O(log N)

		set.add("Bangalore");
		set.add("Chennai"); // compoareTo method --> int
		// zero --> same
		// -ve --> first one is smaller 
		// +ve --> first one is large 
		System.out.println(set);

	}

}
