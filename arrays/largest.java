package arrays;

public class largest {

  public static int findLargest(int nums[]){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
       if(nums[i]>max){
        max=nums[i];
       }
    }
    return max;
  }
  public static void main(String[] args) {
    int nums[]={1,2,6,3,5,100,1};
    System.out.println(findLargest(nums));
  }
}
