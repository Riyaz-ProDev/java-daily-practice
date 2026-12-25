package recursion;

public class rec{
  
  public static void find(int n){
     if(n==0){
      System.err.println(n);
      return ;
     }
     System.out.print(n+" ");
     find(n-1);
  }

  //find 1 to n numbers using recursion

  public static void PrintIncreasing(int n){
       if(n==1){
        System.out.print(n);
        return ;
       }
 
        PrintIncreasing(n-1);
        System.out.print(n);

  }

  //factorial of n by recusion

  public static int findFactorial(int n){
        if(n==0){
          return 1;
        }
       int fact=n*findFactorial((n-1));
        return fact;
  }

  //print sum of n numbers

  public static int printSum(int n){
    int sum=0;
      if(n==0){
        return 0;
      }
      sum=n+printSum(n-1);
      return sum;
  }

  //fibonaci series of n numbers

  public static int findFibo(int n){
       if(n==0 || n==1){
        return n;
       }

       int fnm1=findFibo(n-1);
       int fnm2=findFibo(n-2);

       int fibo=fnm1+fnm2;
       return fibo;
       
  }
  
  //check sort when array is sorted or not
  public static boolean isSort(int arr[],int i){

     if(i==arr.length-1){
      return true;
     }

       if(arr[i]>arr[i+1]){
        return false;
       }
       return isSort(arr,i+1);
  }

  //to find first occcurence of an element in array with key

  public static int findOccurance(int arr[],int key,int i){
    
      if(i==arr.length-1){
        return -1;
      }
      if(arr[i]==key){
         return i;
      }
      return findOccurance(arr, key, i+1);
  }

   //to find last occcurence of an element in array with key

   public static int findLastOccurance(int arr[],int key,int i){
        if(i==arr.length){
          return -1;
        }

        int isfound=findLastOccurance(arr, key, i+1);
        if(isfound==-1 && arr[i]==key){
          return i;
        }
        return isfound;
  }

  //find power of a number

  public static int power(int x,int n){
      if(n==0){
        return 1;
      }
       int xnm1=power(x,n-1);
       int xn=x*xnm1;
       return xn;
  }

  public static int optiFindpower(int x,int n){
      if(n==0){
        return 1;
      }
      int halfpower=optiFindpower(x, n/2);
      int halfpowersq=halfpower*halfpower;
      if(n%2!=0){
        halfpowersq=x*halfpower;
      }
      return halfpowersq;
  }


// //tiling problem 
// . Problem understanding
// Imagine we have a floor of size 2 × n and tiles of size 2 × 1.

// We need to find how many different ways we can fill the floor using these tiles.
public static int tailingProblem(int n){//2XN floor size
  if(n==1 || n==0){
    return 1;
  }
  //kaam
  //vertical choice
  int verticalTiles=tailingProblem(n-1);

  //horozaontal tiles
  int horizontalTiles=tailingProblem(n-2);

  int totalWays=verticalTiles+horizontalTiles;
  return totalWays;
}

//remove duplicates in a string'
public static void removeDuplicates(String str,int idx, StringBuilder newStr,boolean map[]){
     if(idx==str.length()){
      System.out.println(newStr);
       return;
     }
     char curChar=str.charAt(idx);
     if(map[curChar-'a']==true){
         //dublicate
         removeDuplicates(str, idx+1, newStr, map);
     }
     else{
      map[curChar-'a']=true;
      removeDuplicates(str, idx+1, newStr.append(curChar), map);
     }
      
}

//friend pairing problems
public static int friendPairing(int n){
     //base case
     if(n==0 || n==1){
      return 1;
     }

     int singlePairing=friendPairing(n-1);
    
     int twoPairingremaining=friendPairing(n-2);

     int pairways=(n-1)*twoPairingremaining;
     
     int total=singlePairing+pairways;
     return total;
}

//revision started bro
//print inc order of n numbers
public static void inc(int n){
    if(n==0){
      System.out.println(n);
      return;
    }
     inc(n-1);
     System.out.println(n);
}

//print dec order of n numbers
public static void dec(int n){
   if(n==0){
    System.out.println(n);
    return ;
   }
   System.out.println(n);
   dec(n-1);
}

//sum of n numbers

public static int findSum(int n){
    if(n==0){
      return 0;
    }
     int ntone=findSum(n-1);
     int sum=n+ntone;
     return sum;
}

//factorial of a number

public static int findFact(int n){
   if(n==0 || n==1){
    return 1;
   }
   int fact=n*findFact(n-1);

   return fact;
}

//fibonaci sequence of a number
public static int findFibonaci(int n){
   if(n==0){
    return 0;
   }
   if(n==1){
    return 1;
   }
   int first=findFibonaci(n-1);
   int second=findFibonaci(n-2);

   int fib=first+second;
   return fib;
}

//power of n of a number

public static int findPo(int n,int e){
   if(e==0){
    return 1;
   }
   int power=findPo(n, e-1);
   int result=n*power;
   return result;
}

//optimized code for a power of n of a number

public static int findOpt(int n,int e){
   if(e==0){
    return 1;
   }
   int power=findOpt(n,e/2);
   int result=power*power;
   if(e%2!=0){
      return n*result;
   }
   return result;
}

//checking an array is sorted or not by recursion

public static boolean findSorting(int arr[],int idx){
    if(idx==arr.length-1){
       return true;
    }
    if(arr[idx]>arr[idx+1]){
      return false;
    }
   return findSorting(arr, idx+1);
}

// Find the last occurrence of an element in an array

public static int findlasto(int arr[],int key,int idx){
   if(arr.length==idx){
     return -1;
   }

   int isfound=findlasto(arr, key, idx+1);

   if(isfound!=-1){
    return isfound;
   }
   if(arr[idx]==key){
     return idx;
   }
   
   return -1;
}


  public static void main(String[] args) {

  //  inc(5);
  //  dec(5);
      // System.out.println(findSum(100));
      // System.out.println(findFact(4));
      
    //    int n = 7;

    // for(int i = 0; i < n; i++) {
    //     System.out.print(findFibonaci(i) + " ");
    // }

    // System.out.println(findPo(5, 2)); //25

    // System.out.println(findOpt(5, 2));
    int arr[]={1,2,3,4,5};
    System.out.println(findSorting(arr, 0));






    // int n=10;
    // find(n);
    // int n=5;
    // PrintIncreasing(n);

    // int n=4;
    // System.out.println(findFactorial(n));

    // int n=100;
    // System.out.println(printSum(n));

    // int n=5;
    // for(int i=0;i<n;i++){
    //    System.out.print(findFibo(i));
    // }

    // int arr[]={1,2,3,4,5};
    // System.out.println(isSort(arr, 0));

    // int arr[]={8,3,6,9,3,10,2,5,3};
    // int key=5;
    // System.out.println(findOccurance(arr, key, 0));

      // int x=5;
      // int n=2;
      // System.out.println(power(x, n));
      // System.out.println(optiFindpower(x,n));

      // System.out.println(tailingProblem(5));

      // String str="appnnacollege";
      // removeDuplicates(str, 0,new StringBuilder(),new boolean[26]);

      // System.out.println(friendPairing(3));
  }
  
}
