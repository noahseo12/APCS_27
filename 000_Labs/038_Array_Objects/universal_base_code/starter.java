/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[]arr = new Wizard[100];
		for(int i = 0; i<arr.length; i++){
		arr[i]= new Wizard();
		}

		Warrior[]arr2 = new Warrior[100];
		
		for(int i = 0; i<arr2.length;i++){
			arr2[i] = new Warrior();
		}	
		int count = 100;
		int count2=100;
		while(count>0&& count2>0){
			for(int i=0; i<arr.length;i++){
				for(int x = 0; x<arr2.length;x++){

				if(arr2[x].isDead()==false){
					arr[i].attack(arr2[x]);
					if(arr2[x].isDead()){
						count2--;
					}
					break;
				}
				}
			}	
			for(int i=0; i<arr2.length;i++){
				for(int x = 0; x<arr.length;x++){

				if(arr[x].isDead()==false){
					arr2[i].attack(arr[x]);
					if(arr[x].isDead()){
						count--;
					}
					break;
				}
				}
			}
			if(count==0||count2==0){
				break;
			}
			
			
		}
		String win = "";
		if(count>count2){
			win = "Wizard";
			System.out.println(win+ " won with "+count);
		}
		if(count2>count){
			win = "Warrior";
			System.out.println(win+ " won with "+count2);
		}
		
		
		
	}
}
