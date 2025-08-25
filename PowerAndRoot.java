import java.util.*;

public class PowerAndRoot {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Enter a number: ");
    int a = scan.nextInt();
    
    PowerAndRoot.displayPowerAndRoot(a);
    
    
    
    
    
  }
  
  
  public static void displayPowerAndRoot(int a){
      System.out.println("Square: " + Math.round(Math.pow(a,2)*100.00)/100.00);
      System.out.println("Cube: " + Math.round(Math.pow(a,3)*100.00)/100.00);
      System.out.println("Square Root: " + Math.round(Math.sqrt(a)*100.00)/100.00);
  }
}
