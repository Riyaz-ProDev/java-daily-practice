import java.util.*;

public class str {
  
  public static void printLetters(String Fullname){
    for(int i=0;i<Fullname.length();i++){
      System.out.println(Fullname.charAt(i));
    }
  }

  //palindrome of a string

  public static boolean palindrome(String str){
     int first=0;
     int last=str.length()-1;
     while(first<last){
       if(str.charAt(first)!=str.charAt(last)){
          return false;
       }
          first++;
          last--;
     }
     return true;
  }

  public static boolean isPalindrome(String str){
      for(int i=0;i<str.length()/2;i++){
        if(str.charAt(i)!=str.charAt(str.length()-1-i)){
          return false;
        }
      }
      return true;
  }

  //shorted distance problem

  public static float findDistance(String path){
    int x=0;
    int y=0;
    for(int i=0;i<path.length();i++){
       if(path.charAt(i)=='E'){
           x++;
       }
       else if(path.charAt(i)=='W'){
         x--;
       }
       else if(path.charAt(i)=='N'){
            y++;
       }
       else{
        y--;
       }
      
    }
     int x2=x*x;
      int y2=y*y;
    float distance=(float)Math.sqrt(x2+y2);
    return  distance;
  }


public static String convert(String greet){
    StringBuilder sb=new StringBuilder("");
     char first = Character.toUpperCase(greet.charAt(0));
        sb.append(first);
   
    for(int i=1;i<greet.length();i++){
       if(greet.charAt(i)==' '&& i<greet.length()-1){
         sb.append(greet.charAt(i));
         i++;
         sb.append(Character.toUpperCase(greet.charAt(i)));
       }
       else{
         sb.append(greet.charAt(i));
       }
    }
  return sb.toString();

}

//STRING COMPRESSION
public static String stringCompression(String s){

     String newStr="";

     for(int i=0;i<s.length();i++){
      Integer count=1;
      while(i<s.length()-1 && s.charAt(i)==s.charAt(i+1)){
          count++;
          i++;
      }
      newStr+=s.charAt(i);

      if(count>1){
        newStr+=count;
      }
     }
   return newStr;
}

//by using string builder

public static String builder(String s){
  StringBuilder sb=new StringBuilder("");
  for(int i=0;i<s.length();i++){
    int count=1;
    while(i<s.length()-1 && s.charAt(i)==s.charAt(i+1)){
       count++;
       i++;
    }
    sb.append(s.charAt(i));
    if(count>1){
      sb.append(count);
    }
  }
  return sb.toString();
}



  public static void main(String[] args) {
    String s="aaabbcccdd";
    System.out.println(builder(s));
    // System.out.println(stringCompression(s));

    // String greet="hi, iam riyaz";
  //  System.out.println(convert(greet));
    // String path="WNEENESENNN";
    // System.out.println(findDistance(path));
    String str="racecar";
    // System.out.println(palindrome(str));
    // System.out.println(isPalindrome(str));
    // char arr[]={'a','b','c','d'};
    // String str="abcd";
    // String str2=new String("xyx");

    // //strings are immuatle never changes

    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter your name");
    // String name=sc.next();
    // System.out.println("your name is "+name);
    // int length=name.length();
    // System.out.println(length);

    // //concatation
    // String firstName="abdul";
    // String lastName="riyaz";
    // String Fullname=firstName+" "+lastName;
    // System.out.println(Fullname);
    // System.out.print(name.charAt(4));
    // System.out.print(name.charAt(0));
    // System.out.print(name.charAt(1));
    // System.out.print(name.charAt(2));
    // System.out.print(name.charAt(3));
    // System.out.print(name.charAt(4));
    // printLetters(Fullname);
  }
}
