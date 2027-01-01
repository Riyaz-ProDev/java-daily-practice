package leetcode;

public class l31 {

public static void findNextpermanation(int arr[]){
   int pivot=-1;
   for(int i=arr.length-2;i>=0;i--){
       if(arr[i]<arr[i+1]){
           pivot=i;
          break;
       }
   }
   if(pivot == -1) {
    reverse(arr,0, arr.length-1);
            return;
        }
   int nextGreather=-1;
   for(int i=pivot+1;i<arr.length;i++){
     if(arr[i]>arr[pivot]&& (nextGreather==-1 || arr[i]<arr[nextGreather]))
        nextGreather=i;
   }

   //swap the both the indexes
     int temp=arr[pivot];
     arr[pivot]=arr[nextGreather];
     arr[nextGreather]=temp;

     reverse(arr,pivot+1,arr.length-1);
}  

//reverse
public static void reverse(int arr[],int start,int end){
      while(start<end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
        start++;
        end--;
      }
  }
  public static void main(String[] args) {
     int arr[]={2,4,1,7,5,0};
     findNextpermanation(arr);
     for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
     }
  }
  
}
