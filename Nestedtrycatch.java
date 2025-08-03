package com.codegnan.exceptions;

public class Nestedtrycatch {

	public static void main(String[] args) {
		try {//outer try
			System.out.println("statement 1");
			System.out.println("statement 2");
			System.out.println("statement 3");
			try {//inner try
				System.out.println("statement 4");
				System.out.println("statement 5");
				System.out.println("statement 6");
				
			}catch(ArithmeticException e) {//inner catch
				System.out.println("statement 7");
			}finally {//inner finally
				System.out.println("statement 8");
			}
			System.out.println("statement 9");		
		}catch(Exception e) {//outer catch
			System.out.println("statement 10");
		}finally {//outer finally
			System.out.println("statement 11");
		}
		System.out.println("statement 12");

	}

}
