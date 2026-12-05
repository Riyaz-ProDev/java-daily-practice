package oops;

public class interf{
   public static void main(String[] args) {
      // Queen q=new Queen();
      // q.steps();

      Bear balu=new Bear();
      balu.eatAnimals();
      balu.eatPlants();
   }

}

interface ChessPlayer{
   void steps();
}

class Queen implements  ChessPlayer{
   public void steps(){
    System.out.println("up down left ,right in all directions");
   }
}

class Elephant implements  ChessPlayer{
   public void steps(){
    System.out.println("up down left ,right");
   }
}

class King implements  ChessPlayer{
   public void steps(){
    System.out.println("up down left ,right in all directions with only one step");
   }
}

//multple inheritance

/**
 * Innerinterf
 */
interface herbivore{
   void eatPlants();
}

interface carnivore{
   void eatAnimals();
}

class Bear implements herbivore,carnivore{
     public   void eatAnimals(){
      System.out.println("bear eats animal ");

    }
    public   void eatPlants(){
      System.out.println("bear eats plants");
    }


}