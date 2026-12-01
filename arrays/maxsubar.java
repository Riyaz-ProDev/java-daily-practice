package arrays;
//bruteforce approach
public class maxsubar {
  public static void findMaxSubarray(int nums[]){
    
    int max=Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
      int start=i;
      for(int j=i;j<nums.length;j++){
         int end=j;
         int currSum=0;
       for(int k=start;k<=end;k++){
          currSum+=nums[k];
       }
       System.out.println(currSum);
        if(currSum>max){
          max=currSum;
        }
      }
    }
    System.out.println("max sum "+max);
  }
//prefix sum approach
  public static void optimizecodePrefixSum(int nums[]){
    int maxx=Integer.MIN_VALUE;
   int prefix[]=new int[nums.length];
     //calculate prefix array
     prefix[0]=nums[0];
     for(int i=1;i<nums.length;i++){
        prefix[i]=prefix[i-1]+nums[i];
     }
     int currSum=0;
     for(int i=0;i<nums.length;i++){
       int start=i;
       for(int j=i;j<nums.length;j++){
        int end=j;
         currSum= start==0? prefix[end] : prefix[end]-prefix[start-1];
        if(currSum>maxx){
        maxx=currSum;
       }
      }
     }
     System.out.println(maxx);
  }

  //Kadane algorithm

  public static void kadane(int nums[]){
     int max=Integer.MIN_VALUE;
     int currSum=0;
     for(int i=0;i<nums.length;i++){
       currSum=currSum+nums[i];
       if(currSum<0){
        currSum=0;
       }
       max=Math.max(max, currSum);
     }
     System.out.println(max);
  }
  public static void main(String[] args) {
    // int nums[]={2,4,6,8,10};
  //  findMaxSubarray(nums);
  //  optimizecodePrefixSum(nums);
  // int nums[]={-2,-3,4,-1,-2,1,5,-3};
  int nums[]={-1,-2,-3,-4};
  kadane(nums);
  }
  
}
