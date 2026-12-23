
// class Students{
//   String name;
//   int roll_no;
//   int marks;
//   void displayDetails(){
//      System.out.println(name); 
//      System.out.println(roll_no); 
//      System.out.println(marks); 
//     }
// }

//constuctor
class man{
 String name;
    int age;
    int marks;
    man(String name,int age,int marks){
      this.name=name;
      this.age=age;
      this.marks=marks;
    }

    void dis(){
      System.out.println(name);
      System.out.println(age);
      System.out.println(marks);
    }
}
class r {
  public static void main(String[] args) {
      man m1=new man("riyaz",18,80);
      man m2=new man("riy",188,809);
      m1.dis();
      m2.dis();
    // classes and objects
    // Students s1=new Students();
    // s1.name="riyaz";
    // s1.roll_no=201;
    // s1.marks=85;
    // Students s2=new Students();
    // s2.name="rahul";
    // s2.roll_no=202;
    // s2.marks=60;
    // s1.displayDetails();
    // s2.displayDetails();
    
  }
}