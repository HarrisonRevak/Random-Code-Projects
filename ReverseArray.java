import java.util.*;

public class ReverseArray {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    
    System.out.println("How many items do you want in your array? ");
    int a = scan.nextInt();
    int b = 0;
    int temp=0;
    
    int[] firstnums = new int[a];
    
    for(int i =0; i<firstnums.length; i++){
        System.out.println("Enter a number ");
        b = scan.nextInt();
        firstnums[i]=b;
    }
    
    System.out.println("");
    
    for(int i = 0; i<firstnums.length/2; i++){
        temp = firstnums[i];
        firstnums[i]= firstnums[firstnums.length-1-i];
        firstnums[firstnums.length-1-i]=temp;
        
    }
    
    for(int i =0; i<firstnums.length; i++){
        System.out.println(firstnums[i]);
    }
}
}
