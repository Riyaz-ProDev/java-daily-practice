package oops;

public class abstraction {
  public static void main(String[] args) {
    Horse h=new Horse();
    h.eat();
    h.walk();

    hen m=new hen();
     m.eat();
     m.walk();
  }
}

abstract class Animal{
  void eat(){
    System.out.println("animal eats anything");
  }

  abstract void walk(); //abstraction
}

class Horse extends Animal{
    void walk(){
      System.out.println("walking with 4 legs");
    }
}

class hen extends Animal{
    void walk(){
      System.out.println("walking with 2 legs");
    }
}