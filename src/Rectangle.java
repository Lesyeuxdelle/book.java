public class Rectangle {

double length;
double width;
String color;

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        r1.setDimensions(3, 5);
        r1.color = "Red";

        Rectangle r2 = new Rectangle();
        r2.setDimensions(7, 7);
        r2.color = "Blue";


        r1.displayInfo();
        r2.displayInfo();

    }

   public void  setDimensions(double l, double w){
length = l;
width = w;
    }

  public double calculateArea(){
        return length * width;

  }

  public double calculatePerimeter(){
        return 2 *(width + length);

    }

    public boolean isSquare(){
        return length == width;

    }

    public void displayInfo(){
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Color: " + color);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
        System.out.println("Is Square: " + isSquare());
    }

}
