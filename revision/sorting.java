// package revision;

public class sorting{
  

  //BUBBLE SORT

  public static void bubbleSort(int nums[]){
      for(int turn=0;turn<nums.length-1;turn++){
        for(int j=0;j<nums.length-1-turn;j++){
          if(nums[j]>nums[j+1]){
             int temp=nums[j];
             nums[j]=nums[j+1];
             nums[j+1]=temp;
          }
        }
      }
  }

  //SELECTION SORT

  public static void selectionSort(int nums[]){
       
      for(int i=0;i<nums.length-1;i++){
        int minPos=i;
         for(int j=i+1;j<nums.length;j++){
           if(nums[minPos]>nums[j]){
             minPos=j;
           }
         }
         //swap
         int temp=nums[minPos];
         nums[minPos]=nums[i];
         nums[i]=temp;
         
      }
  }

  //INSERTION SORT

  public static void insertionSort(int nums[]){
      for(int i=0;i<nums.length-1;i++){
        int cur=nums[i];
        int prev=i-1;
        while(prev>=0 && nums[prev]>cur){
          nums[prev+1]=nums[prev];
          prev--;
        }
        nums[prev+1]=cur;
      }
  }
  public static void printArray(int nums[]){
     for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
      }
  }

  public static void countingSort(int nums[]){
    //find largest number in array
    int largest=Integer.MIN_VALUE;
    for(int i=0;i<nums.length;i++){
      largest=Math.max(largest, nums[i]);
    }
    // create array with size large number+1 incluind 0
    int count[]=new int[largest+1];

    //find frequency
    for(int i=0;i<nums.length;i++){
      count[nums[i]]++;
    }

    //sorting
    int index=0;
    for(int i=0;i<count.length;i++){
      while(count[i]>0){
        nums[index]=i;
        index++;
        count[i]--;
      }
    }

  }

  public static void main(String[] args) {
    // int nums[]={5,4,3,2,1};
    int nums[]={5,4,3,2,1,1,2,5,6,5};
    // bubbleSort(nums);
    // selectionSort(nums);
    insertionSort(nums);
    countingSort(nums);
    printArray(nums);
  }
}
