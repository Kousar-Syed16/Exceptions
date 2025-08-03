package com.codegnan.exceptions;

public class finallyKeyword {

	public static void main(String[] args) {
		try {
			System.out.println("statement 1");
			System.out.println(10/0);
			System.out.println("statement 3");
		}catch(Exception e) {
			System.out.println("statement 4");
		}finally {
			System.out.println("statement 5");
		}
		System.out.println("statement 6");
	}

}
//no exception 12356 normal termination
//statement 2 exception raised corresponding catch block match 1,4,5,6 normal termination
//statement 2 catch block not matched 1,5
//statement 5 always abnormal termination
