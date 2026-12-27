package backtracking;

public class practice {
 
  public static void generateBinary(String str,int n){
     if(str.length()==n){
      System.out.println(str);
      return ;
     }
      
      generateBinary(str+"0", n);
      generateBinary(str+"1", n);

  }

  public static void changeArray(int arr[],int idx,int value){
        //base case
        if(arr.length==idx){
          printArray(arr);
          return ;
        }

        //recrrsive condition
         arr[idx]=value;
         changeArray(arr, idx+1, value+1);

         arr[idx]=arr[idx]-2;
  }

  public static void printArray(int arr[]){
     for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
     }
     System.out.println();
  }

  public static void findSubsets(String str, String result,int idx){
        if(idx==str.length()){
           if(result.length()==0){
            System.out.println("null");
           }
           else{
            System.out.print(result+" ");
           }
           return ;
        }
     

        // recursive functions

        //yes choice
        findSubsets(str, result+str.charAt(idx), idx+1);

        //no choice

        findSubsets(str, result, idx+1);
        
  }

public  static void findPermutation(String str,String result){
    if(str.length()==0){
       System.out.println(result);
       return ;
    }

      //kam
      for(int i=0;i<str.length();i++){
         char ch=str.charAt(i);

         String newStr=str.substring(0, i)+str.substring(i+1);

         findPermutation(newStr, result+ch);
      }
}

public static int findFactorial(int n){
    if(n==0){
      return 1;
    }
    int fact=n*findFactorial(n-1);

    return fact;
}


  public static void main(String[] args) {

        int n=4;
        System.out.println(findFactorial(n));
      // String str="abc";
      // findSubsets(str,"", 0);

      // String str="abc";
      // findPermutation(str, "");

  
      
      //  generateBinary("", 2);
      // int arr[]=new int[5];
      // changeArray(arr, 0, 1);
      // printArray(arr);
  }
  
}
