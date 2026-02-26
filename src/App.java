import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    try {
    System.out.println("Ingrese los 3 lados del triángulo:");
    double side1 = scanner.nextDouble();
    double side2 = scanner.nextDouble();
    double side3 = scanner.nextDouble();

    System.out.println("Ingrese el color del triángulo:");
    String color = scanner.next();
    
    System.out.println("¿El triángulo está relleno? (true/false):");
    boolean filled = scanner.nextBoolean();

    Triangle triangle = new Triangle(side1, side2, side3, filled, color);

    System.out.println(triangle);
    }catch(IllegalTriangleException e) {
      System.out.println("No se pudo crear el triángulo");
   }

    }

    
    




 
}
