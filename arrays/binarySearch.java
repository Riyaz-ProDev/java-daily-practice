package arrays;

public class binarySearch {

  public static int findKey(int nums[],int key){
     int low=0;
     int high=nums.length-1;
     
     while(low<=high){
      int mid=(low+high)/2;
       if(nums[mid]==key){
          return mid;
       }
       if(nums[mid]>key){
        high=mid-1;
       }
       else{
        low=mid+1;
       }
    }
     return -1;
  }
  public static void main(String[] args) {
    int nums[]={2,4,6,8,10,12,14};
    int key=12;
    System.out.println(findKey(nums, key));
  }
}
