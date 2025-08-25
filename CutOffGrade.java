import java.util.*;

public class CutOffGrade {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    
    int b=0;
    int countabove=0;
    int count=0;
    
    System.out.println("Enter a cutoff grade: ");
    int a = scan.nextInt();
    
    while(b >=0){
        System.out.println("enter a grade: ");
        b=scan.nextInt();
        
        if(b>a){
            countabove++;
            count++;
        }
        else{
            count++;
        }
    }
    
    System.out.println("The passing percent is: ");
    System.out.println((double)countabove/count);
    
    
}
}
