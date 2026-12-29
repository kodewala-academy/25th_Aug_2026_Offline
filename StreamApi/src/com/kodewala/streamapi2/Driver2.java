package com.kodewala.streamapi2;

import java.util.Arrays;
import java.util.List;

public class Driver2 {

	public static void main(String[] args) {

		List<String> input = Arrays.asList("Hyderabad", "Mumbai", "Bangalore", "Chennai", "Mysore", "Goa");

		// Remove the duplicate
		// input.stream().distinct().forEach(w -> System.out.println(w));

		// take only first 3 elements

		// input.stream().limit(3).forEach(w -> System.out.println(w));

		// do not take first N element. N = 2

		// input.stream().skip(2).forEach(w -> System.out.println(w));

		// sort the elements

		// input.stream().sorted().forEach(w -> System.out.println(w));

		// sort by length

		input.stream().sorted((a, b) -> b.length() - a.length()).forEach(w -> System.out.println(w));
		
	}

}
