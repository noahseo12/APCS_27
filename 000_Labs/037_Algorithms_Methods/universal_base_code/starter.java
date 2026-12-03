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
		int []number = new int[100];
	for(int i = 0; i<number.length; i++){
		number[i] = (int)(Math.random()*100)+1;
	}
	toStringArray(number);
	System.out.println(getArrayAverage(number));
	System.out.println(getArrayMax(number));
	System.out.println(getArrayMin(number));


		
	}
	public static void toStringArray(int[]x){
		for(int i = 0; i<x.length-1; i++){
		System.out.println(x[i]);
		}
	}
	public static int getArrayAverage(int[]x){
		int temp = 0;
		for(int i = 0; i<x.length-1;i++){
			temp = x[i]+temp;
		}
		return temp/x.length;
	}
	
	public static int getArrayMax(int[]x){
		int max = 0;
		for(int i = 0;i < x.length-1; i++){
			
			if(x[i]>max){
				max = x[i];
			}
		}
		return max;
	}
	
	public static int getArrayMin(int []x){
		int min = 0;
		for(int i = 0;i < x.length-1; i++){
			
			if(x[i]<min){
				min = x[i];
			}
		}
		return min;
	}
	
}
