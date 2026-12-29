package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) {

		// Find out city name starting with 'B'

		List<List<String>> data = Arrays.asList(Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Mumbai", "Pune"),
				Arrays.asList("Kolkata", "New Delhi", "Ahmedabad", "Jaipur", "Lucknow"),
				Arrays.asList("Bhopal", "Indore", "Kochi", "Coimbatore", "Mysore"),
				Arrays.asList("Visakhapatnam", "Nagpur", "Surat", "Chandigarh", "Thiruvananthapuram"));

		System.out.println(" input "+data);
		// first convert 2D array/list to 1D --> flatMap(2d) --> 1d

		System.out.println(data.stream().flatMap(list -> list.stream()).collect(Collectors.toList()));

	}

}
