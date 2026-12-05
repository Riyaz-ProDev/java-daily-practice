// package revision;

public class trappingrainWater {

  public static int raining(int height[]){
      int leftMax[]=new int[height.length];
      int rightMax[]=new int[height.length];
      //calculate left max and right max
      // water level is min of leftmax and rightmax
      // trappingrainWater=waterlevel-height
     
     //calculate leftmax
      leftMax[0]=height[0];
      for(int i=1;i<height.length;i++){
          leftMax[i]=Math.max(height[i],leftMax[i-1]);
      }
      //calculaterightmax
      rightMax[height.length-1]=height[height.length-1];
      for(int i=height.length-2;i>=0;i--){
         rightMax[i]=Math.max(height[i],rightMax[i+1]);
      }

      //calculate waterlevel
      int waterlevel;
      int trappedwater=0;
      for(int i=0;i<height.length;i++){
        waterlevel=Math.min(leftMax[i], rightMax[i]);
        trappedwater+=waterlevel-height[i];
      }
   return trappedwater;
  }
  public static void main(String[] args) {
    int height[]={4,2,0,6,3,2,5};
    System.out.println(raining(height));
  }
}
