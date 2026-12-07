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


// Spy Number 🕵️
// A number is a Spy Number when:

// Sum of digits = Product of digits


public static boolean isSpyNumber(int n){
    int sum=0;
    int product=1;
    while(n>0){
      int lastDigit=n%10;
      sum+=lastDigit;
      product*=lastDigit;
      n=n/10;
    }
    return sum==product;
}

// Kaprekar Number
// A number is called a Kaprekar Number if its square can be split into two parts whose sum equals the original number.
// 9² = 81 → 8 + 1 = 9 ✅

public static boolean isKaprekarNumber(int n) {
    if(n < 0) return false;

    int original = n;
    long square = (long)n * n;

    int count = 0;
    int temp = n;

    if(temp == 0) count = 1;

    while(temp > 0) {
        count++;
        temp = temp / 10;
    }

    long divisor = 1;

    for(int i = 1; i <= count; i++) {
        divisor*=10;
    }

    long right = square % divisor;
    long left = square / divisor;

    return left + right == original;
}


// Technumber
// A number is called a Tech Number if:
// 1. It has an even number of digits.
// 2. Divide it into two equal parts.
// 3. Add both parts and square the sum.
// 4. If the result equals the original number, it is a Tech Number.

public static boolean isTechNumber(int n){
   int original=n;
   int count=0;
   while(n>0){
      int lastDigit=n%10;
      count++;
      n=n/10;
   }

   if(count%2!=0){
    return false;
   }

   int divisor=1;
   int sum=0;
   for(int i=1;i<=count/2;i++){
    divisor=divisor*10;
   }
      n=original;
       int left=n/divisor;
       int right=n%divisor;
       sum=left+right;
    return sum*sum==original;         

}

// Input: 13
// Reverse: 31
// 13 is prime ✅
// 31 is prime ✅

public static boolean isEmirpNumber(int n){
    int original=n;
    for(int i=2;i<n;i++){
      if(n%i==0){
        return false;
      }
    }
    n=original;
    int reverse=0;
    while(n>0){
      int lastDigit=n%10;
      reverse=reverse*10+lastDigit;
      n=n/10;
    }
    for(int i=2;i<reverse;i++){
      if(reverse%i==0){
        return false;
      }
    }
    return reverse!=original;
}


// GCD (Greatest Common Divisor)
// Definition: GCD is the largest number that divides two given numbers exactly without leaving a remainder.

// Example:

// Input: 12, 18

// Factors:
// - 12 → 1, 2, 3, 4, 6, 12
// - 18 → 1, 2, 3, 6, 9, 18
// Common factors → 1, 2, 3, 6
// Output: 6

public static int gcd(int a, int b){
     int gcd=1;
    for(int i=1;i<=Math.min(a,b);i++){
      if(a%i==0 && b%i==0){
         gcd=i;
      }
    }
    return gcd;
}

// : LCM (Least Common Multiple)
// Definition: LCM is the smallest positive number that is divisible by both given numbers.

// Example:

// Input: 12, 18
// - Multiples of 12: 12, 24, 36, 48...
// - Multiples of 18: 18, 36, 54...



// public static int lcm(int a, int b) {
//     int lcm = Math.max(a, b);

//     while (true) {
//         if (lcm%a==0&&lcm%b==0) {
//             return lcm;
//         }
//         lcm++;
//     }
// }


// Fibonacci Series
// Task: Print the first n terms of the Fibonacci series.

// Input: 7

// Output: 0 1 1 2 3 5 8

public static void FindFibonaci(int n){
    int first=0;
    int second=1;
    for(int i=0;i<n;i++){
      int next=first+second;
      System.out.print(first+" ");
       first=second;
       second=next; 
    }
}

// Power of a Number
// Task: Calculate the power of a number without using Math.pow().

public static int power(int base, int exponent){
  int result=1;
    for(int i=1;i<=exponent;i++){
      result*=base;
    }
    return result;
}

// Product of Digits
// Task: Find the product of all digits in a given number.

// Example:

// Input: 2345

// Calculation:
// \[
// 2 \times 3 \times 4 \times 5 = 120
// \]

public static int productOfDigits(int n){
   int product=1;
   while(n>0){
    int lastDigit=n%10;
    product*=lastDigit;
    n=n/10;
   }
   return product;
}

// //swapping numbers
// with third variable
public static void swap(int a,int b){
     int temp=a;
     a=b;
     b=temp;
     System.out.println("a:"+a);
     System.out.println("b:"+b);
}

// //swapping numbers
// without third variable
public static void swapwithoutvariable(int a,int b){
     a=a+b;
     b=a-b;
     a=a-b;
     System.out.println("a:"+a);
     System.out.println("b:"+b);
}

public static void swapBitwise(int a,int b){
     a=a^b;
     b=a^b;
     a=a^b;
     System.out.println("a:"+a);
     System.out.println("b:"+b);
}

//armstrong number

public static boolean isArmstrong(int n){
     int original=n;
     int count=0;
     while(n>0){
       count++;
       n=n/10;
     }
     n=original;
     int sum=0;
     while(n>0){
      int power=1;
      int lastDigit=n%10;
      for(int i=0;i<count;i++){
       power=power*lastDigit;
      }
      sum+=power;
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

        // int n=5;
        // System.out.println(findFactorial(n));

        //  int n=1124;
        //  System.out.println(isSpyNumber(n));

        // int n=9;
        // System.out.println(isKaprekarNumber(n));

        // int n=2025;
        // System.out.println(isTechNumber(n));

        // int n=13;
        // System.out.println(isEmirpNumber(n));

        // int a=12;
        // int b=18;
        // System.out.println(gcd(a, b));

        // int n=7;
        // FindFibonaci(n);

        // int base=2;
        // int exponent=3;
        // System.out.println(power(base, exponent));

        // int n= 2345;
        // System.out.println(productOfDigits(n));

        swap(25, 50);
        swapBitwise(10, 20);
        swapwithoutvariable(1, 2);
  }
}
