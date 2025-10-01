package com.hello;

public class IfExample {

	public static void main(String arg[]) {

		int a = 0;
		if (a >= 0 && a <= 10) {
			System.out.println("Given number is between 0 and 10");

		} else if (a > 10 && a <= 20) {
			 System.out.println("given number is between 11 and 20");

		} else if (a > 20) {
			System.out.println("given number is greater than 20");
		} else {

			System.out.println("given number is less than 0");
		}

	}

}
