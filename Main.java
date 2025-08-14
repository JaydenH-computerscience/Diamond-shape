import kareltherobot.*;

public class Main implements Directions{
  public static void main(String[] args) {
    World.setVisible(true);// allows us to see the run

    // The line below creates a Robot that we will refer to as r.  
    // Find out what the numbers and direction do!
    Robot r = new Robot(1,5,East,100);
    World.setSize(9,9);

    World.setDelay(10);
  for (int x = 0; x < 4;x++) {
      r.putBeeper();
      r.move();
      r.turnLeft();
      r.move();
      r.putBeeper();
      for (int i = 0; i < 3; i++) {
      r.turnLeft(); }
      r.move();
      r.turnLeft();
      r.move();
      r.putBeeper();
      r.move();
      for (int i = 0; i < 3; i++) {
      r.turnLeft(); }
      r.move();
      r.putBeeper();
      r.move();
      r.turnLeft();
      r.move();
      r.putBeeper();
    }
  }
}