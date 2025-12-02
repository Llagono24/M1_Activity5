/**
 * 
 */
package ph.com.robinsonsbank.hello;

import java.util.Scanner;

/**
 * 
 */
public class JavaBasicActivity1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		String name = "";
		System.out.print("What is your name? ");
		name = input.nextLine();
		input.close();
		System.out.print("Hello, "+name);
	}

}
