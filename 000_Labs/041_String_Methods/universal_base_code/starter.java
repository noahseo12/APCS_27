/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.println("Give me a name");
		String word = sc.nextLine();
		System.out.println(word.substring(word.indexOf(" ")));


		
	}
}
