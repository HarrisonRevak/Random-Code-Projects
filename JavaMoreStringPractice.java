import java.util.*;

public class JavaMoreStringPractice {
  public static void main(String[] args) {
    
    String original = "I Love Giraffes";
    
    String word1 = original.substring(0,6);
    String word2 = original.substring(6,10);
    String word3 = original.substring(10);
    String longestString = "";
    
    if(word1.length() > word2.length()){
        if(word1.length()>word3.length()){
            longestString = word1;
            System.out.println("Word 1 has the most characters");
        }
        
        else{
            longestString = word3;
            System.out.println("Word 3 has the most characters");
        }
    }
    
    else if(word2.length()>word1.length()){
        if(word2.length()>word3.length()){
            longestString = word2;
            System.out.println("Word 2 has the most characters");
        }
        else{
            longestString = word3;
            System.out.println("Word 3 has the most characters");
        }
    }
    
    if(word1.compareTo(word2)<0){
        if(word1.compareTo(word3)<0){
            System.out.println("Word 1 comes first");
        }
        
        else{
            System.out.println("word 3 comes first");
        }
    }
    
    else if(word2.compareTo(word1)<0){
        if(word2.compareTo(word3)<0){
            System.out.println("Word 2 comes first");
        }
        else{
            System.out.println("Word 3 comes first");
        }
    }
    
    int a = original.indexOf("I");
    String noX = original.replaceFirst("I", "x");
    System.out.println(noX);
    
    
    
    
  }
}
