package linkedlist;

import java.util.LinkedList;

public class basics {

  public static class Node{
     int data;
     Node next;

     public Node(int data){
      this.data=data;
      this.next=null;
     }
  }
     public static Node head;
     public static Node tail;


//adding an elements in first
//step-1 creating a new code
//step-2 newnode next=head
//step-3 head is newNode
public void addFirst(int data){
   //step-1 creating a new code
   Node newNode=new Node(data);

   //if head is null
   if(head==null){
     head=tail=newNode;
     return;
   }

   //step-2 newnode next=head
   newNode.next=head;

   //step-3 head is newNode
   head=newNode;
}

//adding elements at last
// 1 creating a node
// 2 newnode next=tail;
// 3 tail =newnode
public void addLast(int data){
  //
    Node newNode=new Node(data);
    //if(head==null) then head=tail=newnode 
    if(head==null){
      head=tail=newNode;
      return;
    }
    newNode.next=tail;
    tail=newNode;

}

//printing linkedlist using temp

public void  print(){
  //empty linked list
  if(head==null){
    System.out.println("empty linked list");
    return;
  }
    Node temp=head;
    while(temp!=null){
      System.out.print(temp.data+" ");
       temp=temp.next;
    }
    System.out.println();
}

  public static void main(String[] args) {
    basics l1=new basics();
    l1.print();
    l1.addFirst(1);
    l1.addFirst(2);
    l1.addFirst(3);
    l1.print();

    // System.out.println(l1);

    l1.addLast(-1);
    l1.addLast(-2);
    l1.addLast(-3);

    // System.out.println(l1);
    

  }
}
