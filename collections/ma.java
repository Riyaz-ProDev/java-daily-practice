package collections;

import java.util.*;

public class ma {
  public static void main(String[] args) {
    Map<Integer,String> m=new Hashtable<>();
    m.put(101,"riyaz");
    m.put(128,"sai");
    m.put(124,"mani");
    m.put(132,"loki");

    m.remove(128,"sai");

    System.out.println(m.containsKey(124));
    System.out.println(m.containsKey(1));

    System.out.println(m.containsValue("riyaz"));
    System.out.println(m.containsValue("imran"));

   Collection<String> values= m.values();
   for(String value :values){
    System.out.println(value);
   }

    System.out.println(m);

  }
}
