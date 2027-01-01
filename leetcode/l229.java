package leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

public class l229{

public static ArrayList<Integer> findMajarity(int arr[]){
     int n=arr.length;
     ArrayList<Integer> result=new ArrayList<>();
     //count freuncies by hashmap
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int nums:arr){
       map.put(nums,map.getOrDefault(nums,0)+1);
     }

     //traverse the hashmap
     for(Map.Entry<Integer,Integer> entry :map.entrySet()){
       
      int num=entry.getKey();
      int count=entry.getValue();
      if(count>n/3){
        result.add(num);
      }
     }
     Collections.sort(result);
     return result;
}  

  public static void main(String[] args) {
    int arr[]={2,2,3,1,3,2,1,1};
    System.out.println(findMajarity(arr));
    
  }
  
}
