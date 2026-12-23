import java.util.Scanner;

public class stringPractice {
  


  //reverse a string
  public static String reverseString(String str){
    StringBuilder sb=new StringBuilder("");
    for(int i=str.length()-1;i>=0;i--){
       char ch=str.charAt(i);
       sb.append(ch);  
    }
   return sb.toString();
  }

  //checking palindrome of a string

  public static boolean isPalindrome(String s){
   
      String reverse="";
      for(int i=s.length()-1;i>=0;i--){
         char ch=s.charAt(i);
         reverse+=ch;
      }
     return reverse.equals(s);
  }

public static void countVowelsConsonants(String s){
     int v_count=0;
     int c_count=0;
     for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        ch = Character.toLowerCase(ch);
        if(ch=='a' || ch=='e' ||ch=='i'||ch=='o' ||ch=='u'){
          v_count++;
        }
        else{
          c_count++;
        }
     }
     System.out.println(v_count);
     System.out.println(c_count);
}

public static int findCount(String str){
     int count=0;
     for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        if(ch==' '){
          count++;
        }
     }
     return count+1;
}

// Remove Spaces from a String

public static String removeSpaces(String str){
  StringBuilder sb=new StringBuilder("");
   for(int i=0;i<str.length();i++){
    char ch=str.charAt(i);
    if(ch!=' '){
      sb.append(ch);
    }
   }
   return sb.toString();
}

// Count Frequency of Each Character

public static void charFrequency(String str) {

    for (int i = 0; i < str.length(); i++) {
        int count = 1;

        for (int j = i + 1; j < str.length(); j++) {
            if (str.charAt(i) == str.charAt(j)) {
                count++;
            }
        }

        System.out.println(str.charAt(i) + " = " + count);
    }
}

public static String removeDuplicates(String str) {
    StringBuilder sb = new StringBuilder("");

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        if (sb.indexOf(String.valueOf(ch)) == -1) {
            sb.append(ch);
        }
    }

    return sb.toString();
}

// two strings are called Anagrams if they contain the same characters with the same frequency, but their order can be different.
     public static boolean isAnagram(String s1, String s2) {

    if (s1.length() != s2.length()) {
        return false;
    }

    s1 = s1.toLowerCase();
    s2 = s2.toLowerCase();

    for (int i = 0; i < s1.length(); i++) {
        char ch = s1.charAt(i);
        int count1 = 0;
        int count2 = 0;

        for (int j=0;j<s1.length();j++) {
            if (s1.charAt(j)==ch) {
                count1++;
            }

            if (s2.charAt(j)==ch) {
                count2++;
            }
        }

        if (count1 != count2) {
            return false;
        }
    }
    
return true;
}

// First Non-Repeating Character
// find the first character that appears only once

public static char firstNonrepeating(String str){
     
    for(int i=0;i<str.length();i++){
       int count=0;
       for(int j=0;j<str.length();j++){
         if(str.charAt(i)==str.charAt(j)){
          count++;
         }
       }
        if(count==1){
        return str.charAt(i);
     }      
    }
  return '\0';
}




  public static void main(String[] args) {
    // String str="hello";
    // System.out.println(reverseString(str));

    // String s="madam";
    // // System.out.println(isPalindrome(s));
    // countVowelsConsonants(s);

    // String str="java is easy to learn";
    // System.out.println(findCount(str));
    // System.out.println(removeSpaces(str));

    // String str="swiss";
    // System.out.println(firstNonrepeating(str));
    Scanner sc=new Scanner(System.in);
    int l=sc.nextInt();
    int arr[]=new int[l];

    for(int i=0;i<arr.length;i++){
      arr[i]=sc.nextInt();
    }
    int largest=Integer.MIN_VALUE;
    int secondLargest=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
       if(arr[i]>largest){
         secondLargest=largest;
          largest=arr[i];     
       }
       else if (arr[i]<largest && arr[i]>secondLargest) {
       secondLargest = arr[i];
}
    }
    System.out.println(secondLargest);
    System.out.println(largest);

  }
}
