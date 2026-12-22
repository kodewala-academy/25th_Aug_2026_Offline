package com.kodewala.collections1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver16 {

	public static void main(String[] args) {

		List<String> products = new ArrayList<String>();
		products.add("IPhone18");
		products.add("IPhone19");
		products.add("IPhone17");
		products.add("IPhone10");

		// for loop
		
		for(int index = 0; index < products.size(); index++)
		{
			System.out.println(products.get(index));
		}
		
		System.out.println("for each loop");
		
		// for each loop
		
		for(String product : products)
		{
			System.out.println(product);
		}
		// Using Iterator 
		System.out.println("Using Iterator ");
		
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext()) // check if next element is available or not  --> forward direction 
		{
			String product = itr.next(); // getting the element
			System.out.println(product);
		}
		
	}

}
