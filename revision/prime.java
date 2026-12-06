package revision;

public class prime {
  
public static Boolean isPrime(int n){
  for(int i=2;i<n-1;i++){
    if(n<=1) return false;
    if(n%i==0){
      return false;
    }
  }
  return true;
}

  public static void main(String[] args) {
    System.out.println(isPrime(7));
    System.out.println(isPrime(4));
  }
}
