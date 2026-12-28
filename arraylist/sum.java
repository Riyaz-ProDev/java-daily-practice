package arraylist;

import java.util.ArrayList;

public class sum {


public static boolean findSum(ArrayList<Integer> list,int target){
   int bp=-1;
   int n=list.size();
    for(int i=0;i<list.size();i++){
      if(list.get(i)>list.get(i+1)){//breakpoint
           bp=i;
          break;
      }
    }
    
    int lp=bp+1;
    int rp=bp;

    while(lp!=rp){
      
      //case-1
      if(list.get(rp)+list.get(lp)==target){
        return true;
      }

      //case-2
       if(list.get(rp)+list.get(lp)<target){
         lp=(lp+1)%n;
      }
      else{
        rp=(rp-1+n)%n;
      }
    }
return false;

}  
  public static void main(String[] args) {
    
    ArrayList list=new ArrayList<>();
    list.add(11);
    list.add(15);
    list.add(6);
    list.add(8);
    list.add(9);
    list.add(10);

    int target=16;

    System.out.println(findSum(list, target));

  }
  
}
