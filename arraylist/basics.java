package arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class basics{

   //swap elements in arraylist of 1 and 3 indexes
public static void swap(ArrayList<Integer> list,int idx1,int idx2){
      int temp=list.get(idx1);
      list.set(idx1,list.get(idx2));
      list.set(idx2,temp);

}

  public static void main(String[] args){
   
    //  mulitdimensional Arraylist

    //  ArrayList<ArrayList<Integer>> mainList=new ArrayList<>();
    //  ArrayList<Integer> l1=new ArrayList<>();
    //  l1.add(10);
    //  l1.add(20);
 
    //  mainList.add(l1);

    //  ArrayList<Integer> l2=new ArrayList<>();

    //  l2.add(300);
    //  l2.add(400);

    //  mainList.add(l2);


    //  System.out.println(mainList);

     
    //  }

    ArrayList<ArrayList<Integer>> mainlist=new ArrayList<>();

    ArrayList<Integer> l1=new ArrayList<>();
    ArrayList<Integer> l2=new ArrayList<>();
    ArrayList<Integer> l3=new ArrayList<>();
     
    for(int i=1;i<=5;i++){
       l1.add(i*1);
       l2.add(i*2);
       l3.add(i*3);
    }
    // System.out.println(l1);
    // System.out.println(l2);
    // System.out.println(l3);

     mainlist.add(l1);
     mainlist.add(l2);
     mainlist.add(l3);

    //  System.out.println(mainlist);


     //printing separate lists in main list by 2 nested loops 
     for(int i=0;i<mainlist.size();i++){
      ArrayList<Integer> curList=mainlist.get(i);
      for(int j=0;j<curList.size();j++){
        System.out.print(curList.get(j)+" ");
      }
      System.out.println();
     }
  }



  //    ArrayList<Integer> list=new ArrayList<>();
  //   list.add(10);
  //   list.add(20);
  //   list.add(30);
  //   list.add(40);
  //   list.add(0);
  //   list.add(20);
  //   list.add(10);
  //   list.add(-1);
  // //  int idx1=1,idx2=3;
  // //  swap(list, idx1, idx2);
  // //  System.out.println(list);

  // //to sort an arraylist in built method use Collections.sort(list)
  // Collections.sort(list);
  // System.out.println(list);

  // //in descendong also it follows

  // Collections.sort(list,Collections.reverseOrder());
  // System.out.println(list);


    // ArrayList<Integer> list=new ArrayList<>();
    // list.add(10);
    // list.add(20);
    // list.add(30);
    // list.add(40);

    // System.out.println(list);
    // System.out.println(list.get(3));
    // list.remove(3);
    // System.out.println(list);
    // list.set(2,300);
    // System.out.println(list);
    // System.out.println(list.contains(100));
    // System.out.println(list.containsAll(list));

    // //size of array list

    // System.out.println(list.size());

    //problem reverse of an arraylist elements

    // ArrayList<Integer> list=new ArrayList<>();
    // list.add(10);
    // list.add(20);
    // list.add(30);
    // list.add(40);
    // list.add(50);

    // for(int i=list.size()-1;i>=0;i--){
    //   System.out.print(list.get(i)+" ");
    // }
    // System.out.println();

    //find maximum of an arraylist elemtns
  //   System.out.println(list);
  //   int max=Integer.MIN_VALUE;

  //   for(int i=0;i<list.size();i++){
  //      if(list.get(i)>max){
  //       max=list.get(i);
  //      }
  //   }
  //  System.out.println("maximum element in arraylist : "+max);

  
}

