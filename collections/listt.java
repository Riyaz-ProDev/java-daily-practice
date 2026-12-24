package collections;

import java.util.Vector;

public class listt {
  
  public static void main(String[] args) {
     Vector<String> v1=new Vector<>();
     v1.add("riyaz");
     v1.add("imran");
     v1.add("shafi");
     v1.add("fi");
     v1.add("si");
     v1.add("rice");
     
     Vector v2=new Vector<>();
     v2.add("hafeez");
     v2.add("muzeeb");
     v2.add("waste");

    //  for(int i=0;i<v2.size();i++){
    //   v1.add(v2.get(i));
    //  }
    System.out.println(v2.get(1));
    System.out.println(v2);
    System.out.println(v2.remove("waste"));

     System.out.println(v2);
    //  System.out.println(v1.size());
    //  System.out.print(v1.capacity());
    
     
  }
}
