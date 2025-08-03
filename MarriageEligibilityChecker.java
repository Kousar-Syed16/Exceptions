package com.codegnan.exceptions;

public class MarriageEligibilityChecker {
	
	public void eligibleChecker(int age) throws TooYoungException, TooOldException {
		if(age<18) {
			throw new TooYoungException("Marriage cannot be approved your age is below 18 years");
		}else {
			if(age>60) {
				throw new TooOldException("Marriage cannot be approved your age is above 60 years");
			}else {
				System.out.println("Details are processing you will get best match through emial");
			}
		}
	}

	public static void main(String[] args) {
		MarriageEligibilityChecker checker = new MarriageEligibilityChecker();
		try {
			checker.eligibleChecker(12);
		}catch(TooYoungException | TooOldException e) {
			e.printStackTrace();
		}
	}

}
