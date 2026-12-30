package linkedlist;

import collections.se;

public class search {
   
  public static class Node{
        int data;
        Node next;
        public  Node(int data){
           this.data=data;
           this.next=null;
        }
  }
  public static Node head;
  public static Node tail;


public static void insertFirst(int data){
    Node newNode=new Node(data);
    if(head==null){
      head=tail=newNode;
      return;
    }
    newNode.next=head;
    head=newNode;
}      

//printing the elements of ll

public static void printLl(){
   
  if(head==null){
    System.out.println("empty linked list");
    return ;
  }

     Node temp=head;
     while(temp!=null){
       System.out.print(temp.data+"->");
       temp=temp.next;
     }
     System.out.println();
}

//searching in a linked list and return index

public static int searchElement(int key){
   Node temp=head;
   int idx=0;
   while(temp!=null){
     
       if(temp.data==key){
         return idx;
       }

       temp=temp.next;
       idx++;
   }
   return -1;
}

//delete from middle

public static void deletenthElements(int n){
    //first calculate size
    int sz=0;
    Node temp=head;
    while(temp!=null){
        temp=temp.next;
        sz++;
    }
 
    //ll have single node or removing 1st node
    if(n==sz){
      head=head.next;
      return ;
    }
    
    int i=1;
    int itofind=sz-n;
    Node prev=head;

    while(i<itofind){
       prev=prev.next;
       i++;
    }
   
    prev.next=prev.next.next;
    return ;
  }


  public static void main(String[] args) {
    search l1=new search();
    insertFirst(5);
    insertFirst(4);
    insertFirst(3);
    insertFirst(2);
    insertFirst(1);
    l1.printLl();
    // System.out.println(searchElement(4));
    deletenthElements(2);
    l1.printLl();
    // System.out.println(l1);
    
  }
}
