package leetcode;

public class r189{

  public static void rotateRight(int arr[],int k){
     int n=arr.length;
     k=k%n;
     //right rotation
    reverse(arr,0,n-1);
    reverse(arr,0,k-1);
    reverse(arr,k,n-1);

  }

   public static void rotateLeft(int arr[],int k){
     int n=arr.length;
     k=k%n;
     

    //left rotation
    reverse(arr, 0, k-1);
    reverse(arr, k, n-1);
    reverse(arr, 0, n-1);

  }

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
    int arr[]={1,2,3,4,5};
     int k=2;
    //  rotateRight(arr, k); //4,5,1,2,4
    rotateLeft(arr, k);//3,4,5,1,2
     for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
     }
  }
  
}
