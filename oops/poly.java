package oops;

import arrays.arrays2d;

public class poly {
   
  public static void main(String[] args) {
    // Calculator calc=new Calculator();
    // System.out.println(calc.sum(5, 6));
    // System.out.println(calc.sum(2.5f,2.5f));
    // System.out.println(calc.sum(25, 25,25));
    
     Deer hiran=new Deer();
     hiran.eat();

  }
}

//method overloading 
// class Calculator{
//      int sum(int a,int b){
//       return a+b;
//      }

//      float sum(float a,float b){
//       return  a+b;
//      }

//      int sum(int a,int b,int c){
//       return a+b+c;
//      }

//method overring 

class Animal{
    void eat(){
       System.out.println("eats anything");
    }
}

class Deer extends Animal{
    void eat(){
      System.out.println("deer eat grass");
    }
}

