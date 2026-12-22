package com.kodewala.collections21;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {

	public static void main(String[] args) // will  be executed by main thread
	{
	
		Map<String, Integer> productPriceMap = new HashMap<String, Integer>();
		
		// 200 Threads are reading + Trs1 is trying to update price
		// 20k products(Customer and reseller) 
		productPriceMap.put("iPhone18", 180000); 
		productPriceMap.put("Samsung s20", new Integer(120000));
		productPriceMap.put("LG 24", new Integer(34000));
		productPriceMap.put("Sony 2345", new Integer(200000));

		// reading(   get(productKey)) --> customer thread(Tc1)
		// Writing ---> reseller --> put(productKey , newPrice)
		
		Map<String, Integer> productPriceMapSync = Collections.synchronizedMap(productPriceMap);
		
		productPriceMapSync.put("iPhone18", new Integer(190000)); // updating price 
		productPriceMapSync.get("iPhone18"); // hold till price is update and once updated. 
	}

}
