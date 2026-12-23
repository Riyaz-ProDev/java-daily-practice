package exception;

public class base {
   
  static void checkAge(int age){
    if(age<18){
      throw new ArithmeticException("not eligible to vote");
    }
    System.out.println("eligible for vote");
  }

  public static void main(String[] args) {
    // try{
    //  int a=10/0;
    // }
    // catch(ArithmeticException e){
    //   System.out.println(e.getMessage());
    // }
    // finally{
    //   System.out.println("final block always exceutes bro");
    // }
    checkAge(18);
  }
  
}
