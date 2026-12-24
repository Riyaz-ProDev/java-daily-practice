package collections;

import java.util.Enumeration;
import java.util.Vector;

public class eia {

  public static void main(String[] args) {
    //1)enumeration interface
    //introduce for iterating the legacy collection objects contains Hashtable,stack,vector,dictinory and properties

    // 2)Interator interface
    // implenetbed by legacy classes and new classes
    // 2method i.hasNext() i.Next();

    Vector<String> v=new Vector<>();
    v.add("a");
    v.add("b");
    v.add("c");
    v.add("d");
    Enumeration<String> e=v.elements();
    // e.hasMoreElements()
    // e.nextElement()
    while(e.hasMoreElements()){
      System.out.println(e.nextElement());
    }
  }
  
}
