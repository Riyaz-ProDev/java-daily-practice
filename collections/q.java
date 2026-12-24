package collections;

import java.util.PriorityQueue;

public class q {
  public static void main(String[] args) {
    //Priorityque
    //pripority que not follows sorted order but the head take high priotity always a small number
    PriorityQueue<Integer>pq=new PriorityQueue<>();
    // adding
    pq.add(201);
    pq.offer(1);
    pq.offer(-1);
    pq.offer(202);
    pq.offer(-202);
    pq.offer(203);
    pq.offer(200);

    //retrival for only first head element only
   System.out.println(pq.peek());

   //removal of elements by pool method
   System.out.println(pq.poll());
   System.out.println(pq.poll());

   //checking elemtns by contains method
   System.out.println(pq.contains(202));

  System.out.println(pq);
  }
  
}
