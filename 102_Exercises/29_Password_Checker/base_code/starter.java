import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
        
		
		String [] passwords = new String[count];
        


        
        int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  
        

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords

        int []strengthLevel1 = new int[count];
        int []strengthLevel2 = new int[count];
        int []strengthLevel3 = new int[count];
        int []strengthLevel0 = new int[count];
        
            for(int j = 0; j<count; j++){
            if((passwords[j].length()>=8)&&(containsSpecial(passwords[j]))&&(containsNumber(passwords[j]))){
                strengthLevel3[j]++;
            }
            else if((passwords[j].length()>=8)&&(containsSpecial(passwords[j]))){
                strengthLevel2[j]++;
            }
            else if(passwords[j].length()>=8){
               strengthLevel1[j]++;

            }
            else{
                strengthLevel0[j]++;
            }
            
           
        }
        int total = 0;
        for(int k = 0; k<count;k++){
            total = strengthLevel1[k]+total;
        }
        System.out.println("There are "+total+" passwords of strength 1 with 8 or more characters.");
        
         int total2 = 0;

        for(int k = 0; k<strengthLevel1.length;k++){
            total2 =strengthLevel2[k]+total2;
        }
        System.out.println("There are "+total2+" passwords of strength 2 with 8 or more characters.");
        
         int total3 = 0;
        for(int k = 0; k<strengthLevel1.length;k++){
            total3 = strengthLevel3[k]+total3;
        }
        System.out.println("There are "+total3+" passwords of strength 3 with 8 or more characters.");
          int total0 = 0;
        for(int k = 0; k<strengthLevel0.length;k++){
            total0 = strengthLevel0[k]+total0;
        }
        System.out.println("There are "+total0+" passwords of strength 0 with 8 or more characters.");
        
        //Reading each line of the file using Scanner class
		
		
	}
    public static boolean containsSpecial(String x){
        if(x.contains("!")){
            return true;
        }
        if(x.contains("@")){
            return true;
        }
        if(x.contains("#")){
            return true;
        }
        if(x.contains("$")){
            return true;
        }
        if(x.contains("^")){
            return true;
        }
        if(x.contains("&")){
            return true;
        }
        if(x.contains("*")){
            return true;
        }
        else{
            return false;
        }
    }
    public static boolean containsNumber(String x){
        if(x.contains("1")){
            if(x.contains("2")){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
}
