package com.kodewala.collections2;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {
		
		// default capacity : 10
		ArrayList<String> list = new ArrayList<String>(); // This will grow dynamically 

		int totalElements = Integer.parseInt(args[0]);

		for (int index = 0; index < totalElements; index++) {
			list.add("someelement_" + index);
		}

		System.out.println(list);
		System.out.println(" Total Elements are : " + list.size());
	}

}
