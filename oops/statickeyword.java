package oops;

public class statickeyword {
  public static void main(String[] args) {
    Person riyaz=new Person();
    riyaz.vlg="ammapur";
    Person imran=new Person();
    System.out.println(imran.vlg);

    Person shafi=new Person();
    System.out.println(shafi.vlg);
  }

}



class Person{
     String name;
     int age;

     static String vlg;

     void setName(String name){
      this.name=name;
     }

     String getName(){
      return this.name;
     }
  }

