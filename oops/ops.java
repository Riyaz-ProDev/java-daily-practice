package oops;

public class ops {
  public static void main(String[] args) {
    // Pen p1=new Pen();
    // p1.setColor("blue");
    // System.out.println(p1.getColor());

    // //set tip
    // p1.setTip(5);
    // System.out.println(p1.getTip());


    //  BankAccount ac=new BankAccount();
    //   ac.username="riyaz";
    //   ac.password="123";

    //constructor
    // Student s=new Student("riyaz");
    // System.out.println("constructor is called");
    // System.out.println(s.name);
    // System.out.println(s.age);

    //inheritance
//1 simgle level inheritance
    // Fish shark=new Fish();
    //   shark.eat();
    //   shark.breathe();

//2.multiple level inheritance
    Dog bubby=new Dog();
    bubby.breed="home";
    bubby.legs=4;
    System.out.println(bubby.breed);    
    System.out.println(bubby.legs);    

//3.hiearchical inheritance
   frog f=new frog();
   f.eat();
   f.breathe();    
  }

}

// class BankAccount{
//     public String username;
//     private String password;


// }



class Animal{
   String color;
   void eat(){
     System.out.println("animal eats");
   }

   void breathe(){
    System.out.println("animal breath");
   }
}
//derived classes

class Mammals extends Animal{
   int legs;
}
class frog extends  Animal{
     String water;
}




class Dog extends Mammals{
    String breed;
}


//1 simgle level inheritance
// class Fish extends Animal{
//   int fins;
//   void swin(){
//     System.out.println("fish swims");
//   }
// }


class Student{
  String name;
  int age;
//non parameterized constructor
 Student(){
       System.out.println("parameterized constructor called");
  }
// parameterized constructor
  Student(String name){
       this.name=name;
       
  }

  Student(int age){
      
       this.age=age;
  }
 

}


class Pen{
  private    String color;
  private      int tip;
  
  String getColor(){
    return this.color;
  }
  int getTip(){
    return this.tip;
  }

  void setColor(String newColor){
    this.color=newColor;
  }

  void setTip(int tip){
    this.tip=tip;
  }
}
