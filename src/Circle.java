public class Circle extends GeometricObject{
  private double radius;


  public Circle() {
    radius = 1.0;
  }

  public Circle(double radius) {
    this.radius = radius;
  }

  public double getRadius() {
    return radius;
  }
  public void setRadius(double radius) {
    this.radius = radius;
  }
  public double getArea() {
    return Math.PI * radius * radius;
  }

  public double getPerimeter(){
    return 2 * Math.PI * radius;
  } 

  public double getDiameter() {
    return 2 * radius;
  }

  public static void printCircle(Circle circle){
    System.err.println();
  } 


} 
