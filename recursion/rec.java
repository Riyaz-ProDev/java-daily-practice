package recursion;

import collections.se;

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
// Find the first occurrence of an element in an array
public static int findFirstoccurance(int arr[],int key,int idx){
      if(arr.length==idx){
        return -1;
      }
      if(arr[idx]==key){
        return idx;
      }

      return findFirstoccurance(arr, key, idx+1);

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

// Find all occurrences of a key

public static void findAlloccurance(int arr[],int key,int idx){
      if(idx==arr.length-1){
        return;
      }
      if(arr[idx]==key){
        System.out.print(idx+" ");
      }
    findAlloccurance(arr,key,idx+1);
}

//find maximun in array by recurssion

public static int findMaxnumber(int arr[],int idx){
     if(arr.length-1==idx){
       return arr[idx];
     }
     int max=findMaxnumber(arr, idx+1);

     if(arr[idx]>max){
        max=arr[idx];
     }
     return max;
}

public static int findOccur(int arr[],int key,int idx){
      if(arr.length==idx){
        return 0;
      }
      int count = findOccur(arr, key, idx+1);
      if(arr[idx]==key){
        count++;
        
      }
      return count;
}
//count even numbers 
public static int findEvenNumbers(int arr[],int idx){
    if(arr.length==idx){
      return 0;
    }
    int count=findEvenNumbers(arr, idx+1);
    if(arr[idx]%2==0){
      count++;
      
    }
    return count;
}

//count even numbers 
public static int findOddNumbers(int arr[],int idx){
    if(arr.length==idx){
      return 0;
    }
    int count=findOddNumbers(arr, idx+1);
    if(arr[idx]%2!=0){
      count++;
      
    }
    return count;
}

//sum of an array elements
public static int findSumArray(int arr[],int idx){
    if(arr.length==idx){
      return 0;
    }
    int sum=findSumArray(arr, idx+1);
       sum+=arr[idx];
    return sum;
}

//product of an array elements

public static int findProduct(int arr[],int idx){
    if(arr.length==idx){
      return 1;
    }
    int product=findProduct(arr, idx+1);
    product*=arr[idx];
    return product;
}


//print an elements in reverse order

public static void reverseArray(int arr[],int idx){
    if(arr.length==idx){
      return;
    }
    reverseArray(arr, idx+1);
    System.out.print(arr[idx]+" ");
}

//check palindrome of string by recursion

public static boolean isPalindrome(String str,int start,int end){
      if(start>=end){
        return true;
      }
      
     if(str.charAt(start)!=str.charAt(end)){
      return false;
     }
     return isPalindrome(str, start+1, end-1);
}

//count digits using recurssion

public static int FindCount(int n){
    if(n==0){
      return 1;
    }
    int count=FindCount(n/10);
    count++;

  return count;
}

//count even digits in a number

public static int FindEven(int n){
     if(n==0){
      return 0;
     }
     int lastDigit=n%10;
     int count=FindEven(n/10);
     if(lastDigit%2==0){
        count++;
     }
     return count;
}

//find sum of even digits
public static int findSumEven(int n){
   if(n==0){
    return 0;
   }
   int lastDigit=n%10;
   int count=findSumEven(n/10);
   if(lastDigit%2==0){
    count+=lastDigit;
   }
   return count;
}
//sum of add digits
public static int findOddSum(int n){
   if(n==0){
    return 0;
   }
   int lastDigit=n%10;
   int count=findOddSum(n/10);
   if(lastDigit%2!=0){
     count+=lastDigit;
   }
   return count;
}

//reverse a number using reccursion

public static void findReverse(int n){
    if(n==0){
      return;
    }
    int lastDigit=n%10;
    System.out.print(lastDigit);
    findReverse(n/10);
}

//finding gcd of two numbers
public static int findGcd(int a,int b){
    if(b==0){
      return a;
    }
    int gcd=findGcd(b, a%b);
    
    return gcd;
}

//count zeros of an digits
public static int findCountDigits(int n){
    if(n==0){
      return 1;
    }
    return findCount(n);
}

public static int findCount(int n){
    if(n==0){
      return 0;
    }

    int lastDigit=n%10;
    int count=findCount(n/10);

    if(lastDigit==0){
      count++;
    }

    return count;
}

//find a largest digit in a numer
public static int findLargest(int n){
     if(n==0){
      return 0;
     }
     int lastDigit=n%10;
     int max=findLargest(n/10);
     if(max<lastDigit){
       max=lastDigit;
     }
     return max;
}

//find a largest digit in a numer
public static int findSmallest(int n){
     if(n==0){
      return 9;
     }
     int lastDigit=n%10;
     int min=findSmallest(n/10);
     if(min>lastDigit){
       min=lastDigit;
       
     }
     return min;
}

//checking prime or not
public static boolean isPrime(int n,int i){
     if(n<=0){
      return false;
     }
     
     if(i*i>n){
      return true;
     }

    if(n%i==0){
      return false;
    }
     return isPrime(n, i+1);
}

  public static void main(String[] args) {


       int n=7;
       System.out.println(isPrime(n, 2));
      //  int a=24;
      //  int b=36;
      //  System.out.println(findGcd(a, b));

      // int n=123456789;
      // System.out.println(findLargest(n));
      // System.out.println(findSmallest(n));

      //  int n=120300;
      //  System.out.println(findCountDigits(n));



      //  int n=12345;
      //  System.out.println(FindCount(n));
      // System.out.println(FindEven(n));
      // System.out.println(findSumEven(n));
      // System.out.println(findOddSum(n));
      // findReverse(n);

      //  String str="madam";
      //  System.out.println(isPalindrome(str, 0, str.length()-1));

            // int arr[]={1,2,3};
            // // System.out.println(findProduct(arr, 0));
            // reverseArray(arr, 0);

        //  int arr[]={1,2,3,4,5,6,7,8,9,10};
        //  System.out.println(findEvenNumbers(arr, 0));
    

        //  int arr[]={1,2,3,4,5};
        //  System.out.println(findSumArray(arr, 0));




      //   int arr[]={2,5,2,7,2};
      //   int key=2;
      //  System.out.println( findOccur(arr, key, 0));
       

      //  int arr[]={9,8,2,8,5,1};
      //  System.out.println(findMaxnumber(arr, 0));
      
      // int arr[]={2,5,2,7,2,9};
      // int key=2;
      // findAlloccurance(arr, key,0);

   

    // int arr[]={1,2,3,5,8,3,6};
    // System.out.println(findFirstoccurance(arr,6, 0));
   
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
    // int arr[]={1,2,3,4,5};
    // System.out.println(findSorting(arr, 0));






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
