//After learning about common errors, the next step is understanding how to debug your Java code - that is, how to find and fix those errors effectively.
public class Main2{
    public static void main(String[]args){
        int x = 10;
        int y = 0;

     System.out.println("Before division");  // Debug output

     int result = x / y;  // Crashes

     System.out.println("Result: " + result);  // Never runs
    }
}