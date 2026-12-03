package com.kodewala.collections7;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) 
	{
      Set<String> set = new HashSet<String>();
      
      set.add("BLR"); // set.get("BLR") --> set.contain("BLR")
      set.add("Delhi");
     
      
	System.out.println(set); // no Get 
	}
}
