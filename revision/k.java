package revision;

class k {

class Students{
  String name;
  int roll_no;
  int marks;
  void displayDetails(){
     System.out.println(name); 
     System.out.println(roll_no); 
     System.out.println(marks); 
    }
}

  public static void main(String[] args) {

    Students s1=new Students();
    s1.name="riyaz";
    s1.roll_no=201;
    s1.marks=85;
    Students s2=new Students();
    s2.name="rahul";
    s2.roll_no=202;
    s2.marks=60;
    s1.displayDetails();
    s2.displayDetails();
    
  }
}