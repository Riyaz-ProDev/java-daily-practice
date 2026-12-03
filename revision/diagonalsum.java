package revision;

public class diagonalsum {
  
  public static int findSum(int matrix[][]){
    int sum=0;
    for(int i=0;i<matrix.length;i++){
      for(int j=0;j<matrix[0].length;j++){
        if(i==j){
          sum+=matrix[i][j];
        }
        else if(i+j==matrix.length-1){
        sum+=matrix[i][j];
      }
      }
    }
    return sum;
  }

  public static int opticode(int matrix[][]){
    int sum=0;
    for(int i=0;i<matrix.length;i++){
      //pd
      sum+=matrix[i][i];

      //sd
      if(i!=matrix.length-1-i){
        sum+=matrix[i][matrix.length-i-1];
      }
    }
    return sum;
  }
  
  //searching in 2d array

  public static boolean searcing(int matrix[][],int key){
     for(int i=0;i<matrix.length;i++){
      for(int j=0;j<matrix[0].length;j++){
        if(matrix[i][j]==key){
          return true;
        }
      }
     }  
    return false;
  }
  public static void main(String[] args) {
    int key=11;
    int matrix[][]={
        {1,2,3,4},
        {5,6,7,8},
        {9,10,11,12},
        {13,14,15,16}
    };
    System.out.println(searcing(matrix, key));
    // System.out.println(findSum(matrix));
  }
  
}
