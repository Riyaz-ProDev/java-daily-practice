package arraylist;

import java.util.ArrayList;

public class pairSum {

public static boolean find(ArrayList<Integer> li ,int target){
    int left=0;
    int right=li.size()-1;
   
    while(left<right){
      int sum=li.get(right)+li.get(left);
      if(sum==target){
        return true;
      }

      if(sum<target){
         left++;
      }
      else{
        right--;
      }

    }
  return false;
}  
  public static void main(String[] args) {
     ArrayList li=new ArrayList<>();
     li.add(1);
     li.add(2);
     li.add(3);
     li.add(4);
     li.add(5);
     
     int target=5;

     System.out.println(find(li, target));
}

}