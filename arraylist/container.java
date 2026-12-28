package arraylist;

import java.util.ArrayList;

public class container{
  
  public static int findWater(ArrayList<Integer> height){
       int maxWater=Integer.MIN_VALUE;
       for(int i=0;i<height.size();i++){
          for(int j=i+1;j<height.size();j++){
              int width=j-i;
              int h=Math.min(height.get(i), height.get(j));
               int curWater=width*h;
               maxWater=Math.max(maxWater, curWater);
          }
       }
       return maxWater;
  }

  //2pointer approach
  public static int optimizedCode(ArrayList<Integer> height){
     int maxStoreWater=Integer.MIN_VALUE;
       int lp=0;
       int rp=height.size()-1;
       while(lp<rp){
          int curHeight=Math.min(height.get(rp),height.get(lp));
          int width=rp-lp;
          int curStorage=curHeight*width;
          
          maxStoreWater=Math.max(maxStoreWater, curStorage);
          if(height.get(lp)<height.get(rp)){
               lp++;
          }
          else{
            rp--;
          }
       }
       return maxStoreWater;
  }
  public static void main(String[] args) {
     ArrayList<Integer> height=new ArrayList<>();

     height.add(1);
     height.add(8);
     height.add(6);
     height.add(2);
     height.add(5);
     height.add(4);
     height.add(8);
     height.add(3);
     height.add(7);
    
     System.out.println(findWater(height));
     System.out.println(optimizedCode(height));


  }
  
}
