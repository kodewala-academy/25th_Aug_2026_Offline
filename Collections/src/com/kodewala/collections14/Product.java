package com.kodewala.collections14;

// Product's objects are not comparable 
public class Product implements Comparable<Product> {
	String productName;
	String productType;

	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product p) {
	//	System.out.println(" comparing(new) : " + this.productName + " , against(excisting) : " + p.productName);
	//	System.out.println(" result is : "+ this.productName.compareTo(p.productName));
		int result = this.productName.compareTo(p.productName);
		if(result == 0)
		{
			return this.productType.compareTo(p.productType);
		}
		
		return this.productName.compareTo(p.productName);
	}

}
