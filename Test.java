package com.codegnan.exceptions;

public class Test {

	public static void main(String[] args) {

		try {
			int [] a= {1,2,3,4};
			System.out.println(a[5]);
			String text = null;
			System.out.println(text.length());
			System.out.println(10/0);
		} catch(ArrayIndexOutOfBoundsException | NullPointerException | ArithmeticException e ) {
//			e.printStackTrace();
			System.out.println("Hello");
		}
		finally {
			System.out.println("hi");
		}

	}

}
