// Imports
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    double weight=0, length=0;

    System.out.print("Enter weight in kilograms: ");
    weight=sc.nextFloat();
    System.out.print("Enter length in meters: ");
    length=sc.nextFloat();

    System.out.printf("Your BMI is: %f", weight/(length*length));
  }
}