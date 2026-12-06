package revision;

public class practiceprobelms {
  

  //reverse of a number
  public static int reverseNumbers(int n){
         int reverse=0;
        while(n>0){
          int lastDigit=n%10;
          reverse=reverse*10+lastDigit;
           n=n/10;
        }
        return reverse;
  }

  //palindrome number

  public static boolean palindromeNumber(int n){
        int original=n;
        int reverse=0;
         while (n>0) {
            int lastDigit=n%10;
            reverse=reverse*10+lastDigit;
            n=n/10;
         }
         return reverse==original;
  }

  //sum of digits

  public static int findSum(int n){
       int sum=0;
       while(n>0){
         int lastDigit=n%10;
         sum+=lastDigit;
         n=n/10;
       }
       return sum;
  }

    // Count Digits
  public static int findCount(int n){
       int count=0;
       while(n>0){
         int lastDigit=n%10;
         count++;
         n=n/10;
       }
       return count;
  }

public static boolean ArmstrongNumber(int n) {
    int original=n;
    int count=0;
    while(n>0){
         int lastDigit=n%10;
         count++;
         n=n/10;
       }
       n=original;  
       int total=0;
       while(n>0){
        int lastDigit=n%10;
        int power=1;
        //calculate digit power count
        for(int i=1;i<=count;i++){
          power=lastDigit*power;
        }
        total+=power;
        n=n/10;
       }
      return original==total;
}

//Automorphic Number
// the last digits of the square are equal to the original number.

public static boolean isAutoMorphic(int n){
     int original=n;
     int square=n*n;
     int count=0;
     while(n>0){
      int lastDigit=n%10;
      count++;
      n=n/10;
     }
     int divisor = 1;
     for(int i = 1; i <= count; i++){
       divisor = divisor * 10;
       }
   return square%divisor==original;   
}

// Neon Number
// Input: 9
// Square: 81
// Sum: 8 + 1 = 9
// Output: true

public static boolean isNeon(int n){
     int original=n;
     int square=n*n;
     int sum=0;
    while(square>0){
       int lastDigit=square%10;
       sum+=lastDigit;
       square=square/10;
    }
    return sum==original;
}

// Duck Number 🦆
// A Duck Number contains at least one zero, excluding leading zeros.

public static boolean isDuck(int n){
    int original=n;
    while(n>0){
       int lastDigit=n%10;
       if(lastDigit == 0){
            return true;
        }
       n=n/10;
       
    }
    return false;
}

// Problem 5: Harshad Number
// A Harshad Number is a number that is divisible by the sum of its digits.

public static boolean isArchadnumber(int n){
     int original=n;
     int sum=0;
     while (n>0) {
      int lastDigit=n%10;
         sum+=lastDigit;
         n=n/10;
     }
     return original%sum==0;
}
// Abundant Number
// A number is Abundant if the sum of its proper divisors is greater than the original number.

public static boolean isAbundantnumber(int n){
   int original=n;
   int sum=0;
   for(int i=1;i<n;i++){
     if(n%i==0){
       sum+=i;
     }
   }
   return sum>original;
}

// Deficient Number
// A number is Deficient when the sum of its proper divisors is less than the original number.

public static boolean isDeficientnumber(int n){
   int original=n;
   int sum=0;
   for(int i=1;i<n;i++){
     if(n%i==0){
       sum+=i;
     }
   }
   return sum<original;
}

// Perfect Number
// A number is Perfect if the sum of all its proper divisors equals the original number.
public static boolean isPerfectNumber(int n){
   int original=n;
   int sum=0;
   for(int i=1;i<n;i++){
     if(n%i==0){
       sum+=i;
     }
   }
   return sum==original;
}

//factorial

public static int findFactorial(int n){
   int fact=1;
   for(int i=1;i<=n;i++){
     fact*=i;
   }
   return fact;
}

// Strong Number
// A number is Strong if the sum of the factorials of its digits equals the original number.
public static boolean isStrongNumber(int n){
   int original=n;
   int sum=0;
   while(n>0){
    int fact=1;
     int lastDigit=n%10;
     for(int i=1;i<=lastDigit;i++){
       fact*=i;
     }
    sum+=fact;
     n=n/10;
   }
   return sum==original;
}




  public static void main(String[] args) {
        // int n=12345;
        // System.out.println(reverseNumbers(n));

        // int n=121;
        // System.out.println(palindromeNumber(n));

        // int n=1234;

        // System.out.println(findSum(n));
        // System.out.println(findCount(n));

        // int n=153;
        // System.out.println(ArmstrongNumber(n));
        // int n=25;
        // System.out.println(isAutoMorphic(n));

        // int n=106;
        // System.out.println(isDuck(n));

        // int n=9;
        // System.out.println(isArchadnumber(n));

        // int n=12;
        // System.out.println(isAbundantnumber(n));

        int n=5;
        System.out.println(findFactorial(n));

  }
}
