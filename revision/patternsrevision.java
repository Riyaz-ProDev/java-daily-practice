package revision;

public class patternsrevision {
  
  public static void hollow_rectangle(int totRows,int totCols){
      //outer loop
      for(int i=1;i<=totRows;i++){
        //inner loop cols
        for(int j=1;j<=totCols;j++){
            //cell i,j
            if(i==1 || i==totRows || j==totCols|| j==1){
              System.out.print("*");
            }
            else{
              System.out.print(" ");
            }
        }
        System.out.println();
      }
  }
 //inverted and rotated half pyramid

 public static void inverrotpyramid(int n){
    for(int i=1;i<=n;i++){
      for(int j=1;j<=n-i;j++){
         System.out.print(" ");
      }
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      System.err.println();
    }
 }

 public static void halfnumbers(int n){

  for(int i=1;i<=n;i++){
    for(int j=1;j<=n-i+1;j++){
     System.out.print(j);
    }
    System.out.println();
  }
 }

 public static void floydstraingle(int n){
    int counter=1;
     for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        System.out.print(counter+" ");
        counter++;
      }
      System.out.println();
     }

 }

 public static void o1traingle(int n){
   for(int i=1;i<=n;i++){
     for(int j=1;j<=i;j++){
        int sum=i+j;
        if(sum%2==0){
          System.out.print("1");
        }
        else{
          System.out.print("0");
        }
     }
     System.out.println();
   }
 }


 public static void butterfly(int n){
  //upper half
    for(int i=1;i<=n;i++){
      //for left part
      for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      //for middle spaces
      for(int s=1;s<=2*(n-i);s++){
        System.out.print(" ");
      }
     //for right part
     for(int j=1;j<=i;j++){
        System.out.print("*");
      }
      System.out.println();  
    }

    //bottom half
    // Bottom half
for(int i=n-1; i>=1; i--){
    // Left part
    for(int j=1; j<=i; j++){
        System.out.print("*");
    }

    // Middle spaces
    for(int s=1; s<=2*(n-i); s++){
        System.out.print(" ");
    }

    // Right part
    for(int j=1; j<=i; j++){
        System.out.print("*");
    }

    System.out.println();
}
 }


 //solid rhombus

 public static void solidrhomubus(int n){
  for(int i=1;i<=n;i++){
     for(int j=1;j<=(n-i);j++){
      System.out.print(" ");
     }
     for(int j=1;j<n;j++){
      System.out.print("*");
     }
     System.out.println();
  }
 }

 //hollow rhomus

 public static void hollowrhomus(int n){
   for(int i=1;i<=n;i++){
     for(int sp=1;sp<=(n-i);sp++){
      System.out.print(" ");
     }
     for(int s=1;s<=n;s++){
       if(i==1 || s==1 || i==n || s==n){
         System.out.print("*");
       }
       else{
        System.out.print(" ");
       }
     }
     System.out.println();
   }

 }

 //DIAMOND PATTERN

 public static void diamondpattern(int n){
    
   for(int i=1;i<=n;i++){
       for(int sp=1;sp<=(n-i);sp++){
         System.out.print(" ");
       }
       for(int st=1;st<=(2*i-1);st++){
         System.out.print("*");
       }
       System.out.println();
   }

   for(int i=n;i>0;i--){
     for(int sp=1;sp<=(n-i);sp++){
         System.out.print(" ");
       }
       for(int st=1;st<=(2*i-1);st++){
         System.out.print("*");
       }
        System.out.println();
   }
 }

//  solid rectangle pattern



public static void solidRectangle(int n){
   for(int i=1;i<=4;i++){
     for(int j=1;j<=5;j++){
       System.out.print("*");
     }
     System.out.println();
   }
}

//hallow rectangle pattern

public static void hollowRectangle(){
    for(int i=1;i<=4;i++){
      for(int j=1;j<=5;j++){
        if(i==1 || j==1 || i==4||j==5){
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
      }
      System.out.println();
    }
}

public static void invertedPyramid(int n){
  
  for(int i=n;i>0;i--){
    for(int j=1;j<=i;j++){
      System.out.print("*");
    }
    System.out.println();
  }
}
public static void invertedrotatedPyramid(int n){
  
  for(int i=0;i<=n;i++){
    for(int j=1;j<=(2*i-1);j++){
      System.out.print(" ");
    }
    for(int s=1;s<=i;s++){
      System.out.println("*");
    }
    System.out.println();
  }
}

public static void halfPyramidNumbers(int n){
   for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
      System.out.print(j+" ");
    }
    System.out.println();
   }
}
// public static void invertedhalfPyramidNumbers(int n){
//    for(int i=n;i>0;i--){
//     for(int j=1;j<=i;j++){
//       System.out.print(j+" ");
//     }
//     System.out.println();
//    }
// }

public static void floidtraingle(int n){
  int count=1;
   for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
      System.out.print(count+" ");
      count++;
    }
    System.out.println();
   }
}
public static void butterFly(int n){
   for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
       System.out.print("*");
    }
    for(int sp=1;sp<=2*(n-i);sp++){
      System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
       System.out.print("*");
    }
    System.out.println();
}
   for(int i=n;i>0;i--){
    for(int j=1;j<=i;j++){
       System.out.print("*");
    }
    for(int sp=1;sp<=2*(n-i);sp++){
      System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
       System.out.print("*");
    }
    System.out.println();
}
}

public static void solidtiltrhomus(int n){
  for(int i=1;i<=n;i++){
    for(int j=1;j<n-i;j++){
      System.out.print(" ");
    }
    for(int s=1;s<=n;s++){
      System.out.print("*");
    }
  }
}

public static void numberPyramid(int n){
  for(int i=1;i<=n;i++){
    for(int j=1;j<=n-i;j++){
       System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
      System.out.print(i+" ");
    }
    System.out.println();
  }
}

public static void palidrmromicPattern(int n){
  for(int i=1;i<=n;i++){
    //spaces
    for(int sp=1;sp<=(n-i);sp++){
      System.out.print(" ");
    }
    for(int j=i;j>0;j--){
      System.out.print(j);
    }
    for(int j=2;j<=i;j++){
      System.out.print(j);
    }
    System.out.println();
  }
  
}
public static void diamond(int n){
  for(int i=0;i<=n;i++){
    for(int sp=1;sp<=(n-i);sp++){
      System.out.print(" ");
    }
    for(int st=1;st<=(2*i-1);st++){
      System.out.print("*");
    }
    System.out.println();
  }
  for(int i=n;i>0;i--){
    for(int sp=1;sp<=(n-i);sp++){
      System.out.print(" ");
    }
    for(int st=1;st<=(2*i-1);st++){
      System.out.print("*");
    }
    System.out.println();
  }
}


  public static void main(String[] args) {

    //  hollow_rectangle(8, 10);
      // inverrotpyramid(4);
      // halfnumbers(5);
      // floydstraingle(5);
      // o1traingle(5);
      // butterfly(4);
      // solidrhomubus(5);
      // hollowrhomus(11);
      // diamondpattern(4);
        //  solidRectangle(4);
        // hollowRectangle();
        // halfPyramid(4);
        // invertedPyramid(4);
        // inverrotpyramid(4);
        // halfPyramidNumbers(5);
        // invertedhalfPyramidNumbers(5);
        // floidtraingle(5);
        // butterfly(4);
        // butterFly(4);
        // solidrhomubus(5);
        // numberPyramid(5);
        // palidrmromicPattern(5);
        diamond(4);



    //print star pattern
    // int n=10;
    // for(int i=0;i<=n;i++){
    //    for(int j=0;j<i;j++){
    //     System.out.print("*");
    //    }
    //    System.out.println();
    // }

    //inverted star pattern

    //  int n=4;
    //  for(int i=1;i<=n;i++){
    //    for(int j=1;j<=n-i+1;j++){
    //     System.out.print("*");
    //    }
    //    System.out.println();
    //  }
     
    //print half pyramid pattern with numbers

  //   int n=4;
  //   for(int i=1;i<=n;i++){
  //     for(int j=1;j<=i;j++){
  //       System.out.print(j);
  //     }
  //        System.out.println();
  //   }

  // int n=4;
  //   for(int i=1;i<=n;i++){
  //     for(int j=1;j<=i;j++){
  //       System.out.print(i);
  //     }
  //        System.out.println();
  //   }
     
  //print characters

    // Character ch='A';
    // int n=4;
    // for(int i=1;i<=n;i++){
    //   for(int j=1;j<=i;j++){
    //     System.out.print(ch);
    //     ch++;
    //   }
    //   System.out.println();
    // }

    
    




   }
   
}
