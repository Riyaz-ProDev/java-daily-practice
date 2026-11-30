package revision;

import java.util.Scanner;

public class loops {

  public static void main(String[] args) {
     int counter=10;
    //  while(counter<100){
    //   System.out.println("hello world "+counter);
    //    counter++;
    //  }
    // while(counter<=10){
    //   System.out.print(counter+" ");
    //   counter++;
    // } 

  //   //using for loop
  //   for(int i=0;i<=10;i++){
  //      System.out.println("hello world ");
  //   }
  

   //print square pattern
    // int n=4;
    // 
    // for(int i=0;i<n;i++){
    //   System.out.println("****");
       
    // int line=1;
    //   while(line<=4){
    //     System.out.println("****");
    //      line++;
    //   }


    //printing sum of n natural numbers
    //  int n=100;
    //  int sum=0;
    //  for(int i=1;i<=n;i++){
    //     sum+=i;
    //  }
    // System.out.println(sum);

    //print reverse of a number
    //  int n=10899;
    //  while(n>0){
    //   int last=n%10;
    //   System.out.print(last);
    //   n=n/10;
    //  }

     //dislplay all nubers entered by user except multiples of 10

     Scanner sc= new Scanner(System.in);
     System.out.println("enter your number");
     int n=sc.nextInt();
     if(n%10==0){
      System.out.println(n);
     }
     else{
      System.out.println("no multiples of 10s");
     }






    } 

}
