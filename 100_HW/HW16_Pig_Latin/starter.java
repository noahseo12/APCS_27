/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
		System.out.println(pigLatin("di my name is noah"));
	}
   public static String pigLatin(String x){
      String consonants=("BCDFGHJKLMNPQRSTVWXYZ".toLowerCase());
      String vowels=("aeiouy");
      if(consonants.contains(x.substring(0,1))&& vowels.contains(x.substring(1,2))){
         
         x = x.substring(x.length()-1) + x.substring(1);
         x = x+"ay";
         return x;
      }
      else if(x.substring(0,1).contains(consonants)&&(x.substring(1,2).contains(consonants))){
         /*   x[0]=x.substring(x.length()-2,x.length());
         x = x+"ay";
         return x;*/
      }
      return x;
      
   } 
}
