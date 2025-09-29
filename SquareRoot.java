import java.util.InputMismatchException;
import java.util.Scanner;
public class SquareRoot{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        try {
            double num= sc.nextDouble();
            if (num < 0) {
                System.out.print("Cannot calculate square root of a negative number.");
            }
            else {
                double sq = Math.sqrt(num);
                System.out.println("Square root of " + num + " is " + sq);
}
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            }
            finally{
                sc.close();
            }
    }
}