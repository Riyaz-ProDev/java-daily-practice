package oops;

public class supe{

  public static void main(String[] args){
         
     parrot p=new parrot();
     

  }
}

class Birds{
  Birds(){
    System.out.println("birds can fly");
  }
}

class parrot extends Birds{
  parrot(){
    super();
    System.out.println("parrot can fly");
  }
}