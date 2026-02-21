import java.util.Arrays;


class valid_anagram{
  public static boolean Anagram(String s, String t){
     if( s.length() != t.length()){
        return false;

     }else{
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);
     boolean result =  Arrays.equals(a,b);   
        return result ;
          }

        

  }

  public static  void main (String [] args ){

    String s ="listen ";
    String t ="sloient ";
    if (Anagram(s,t)){
        System.out.println(" given string is an anagram  of each other");
    }else{
        System.out.println(" given string is not an anagram  of each other");
  } 




  }
}






