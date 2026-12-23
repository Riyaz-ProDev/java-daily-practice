package oops;

public class encap {
  public static void main(String[] args) {
    Bank b=new Bank();
    b.setBalance(1000);
    System.out.println(b.getBalance());
  }
}
class Bank{
  private int balance;
  public void setBalance(int amount){
    if(amount>0){
      balance=amount;
    }
  }

  public int getBalance(){
    return balance;
  }
}
