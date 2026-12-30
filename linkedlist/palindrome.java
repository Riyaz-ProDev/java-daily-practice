package linkedlist;

public class palindrome{

  public static class Node{
     int data;
     Node next;

     public Node(int data){
      this.data=data;
      this.next=null;
     }
  }
public static Node tail;
public static Node head;

public  void insertFirst(int data){
    Node newNode=new Node(data);
    
    if(head==null){
      head=tail=newNode;
      return ;
    }       
       newNode.next=head;
       head=newNode;    
}
public void pri(){
   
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

//checking palindrome condition

public Node findMid(Node head){
  //assign bith pointers to head
   Node slow=head;
   Node fast=head;

   while(fast!=null && fast.next!=null){
          slow=slow.next;  //move forwared one 1 step
          fast=fast.next.next; 
          // move forwared one 2 step    
   }
   return slow;

}

//reverse the second half only
public boolean checkPalindrome(){
        
        if(head==null || head.next==null){
            return true;
         }
       
        //step1 find mid
        Node midNode=findMid(head);
        //step2 reverse end half
       
        Node prev=null;
        Node curr=midNode;
        Node next;

        while(curr!=null){
          next=curr.next;
          curr.next=prev;
          prev=curr;
          curr=next;
        }
      Node right=prev;
      Node left=head;

        //step3 check left and right half

        while(right!=null){
          if(left.data!=right.data){
            return false;
          }
          left=left.next;
          right=right.next;
        }
        return true;
} 





  public static void main(String[] args) {
     palindrome ll=new palindrome();
     ll.insertFirst(1);
     ll.insertFirst(2);
     ll.insertFirst(2);
     ll.insertFirst(1);
    //  ll.insertFirst(1);

     ll.pri();

     System.out.println(ll.checkPalindrome());
     
  }
  
}
