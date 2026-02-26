public class Triangle extends GeometricObject{
  private double side1;
  private double side2;
  private double side3;

  public Triangle(){
    side1 = 1.0;
    side2 = 2.0;
    side3 = 3.0;
  }

  public Triangle(double side1, double side2, double side3, boolean filled, String color) throws IllegalTriangleException {
    if(!(side1 + side2 > side3)){
      throw new IllegalTriangleException("La suma de los lados 1 y 2 debe ser mayor que el lado 3.");

    }if(!(side1 + side3 > side2)){
      throw new IllegalTriangleException("La suma de los lados 1 y 3 debe ser mayor que el lado 2.");

    }if(!(side2 + side3 > side1)){
      throw new IllegalTriangleException("La suma de los lados 2 y 3 debe ser mayor que el lado 1.");
    }

     


    this.side1 = side1;
    this.side2 = side2;
    this.side3 = side3;
  }

  public double getSide1(){
    return side1;
  }

  public void setSide1(double side1){
    this.side1 = side1;
  }

  public double getSide2(){
    return side2;
  }

  public void setSide2(double side2){
    this.side1 = side2;
  }

  public double getSide3(){
    return side3;
  }

  public void setSide3(double side3){
    this.side3 = side3;
  }

  public double getArea(){
    double s = (side1 + side2 + side3) / 2;
    return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));

  }

  

  public double getPerimeter(){
    return side1 + side2 + side3;
  }

  public String toString(){
        return String.format("Triangulo con lados: %.2f, %.2f, %.2f, Area: %.2f, Perimeter: %.2f, Color: %s, Filled: %b", 
                            getSide1(), getSide2(), getSide3(), getArea(), getPerimeter(), getColor(), isFilled());    
  }


}
