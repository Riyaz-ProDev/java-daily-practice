package collections;

import java.util.*;
public class linked {
   public static void main(String[] args) {
    ArrayList<String> al=new ArrayList<>();
    al.add("a1");
    al.add("a2");
    al.add("a3");
    LinkedList<String> l1=new LinkedList<>();
    l1.add("y1");
    l1.add("y2");
    l1.add("y3");
    l1.add(0,"y0");
    l1.addAll(al);
    System.out.println(l1);
   }
}
