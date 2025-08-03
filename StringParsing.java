package com.codegnan.exceptions;

import java.util.Scanner;

public class StringParsing {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		String input = sc.next();
		try {
			double number = Double.parseDouble(input);
			System.out.println(number);
		}catch(NumberFormatException e){
			System.out.println("Error: Invalid number format");
		}
		sc.close();
	}

}
