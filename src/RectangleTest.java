public class RectangleTest{
    public static void main(String[] args){
        Rectangle rect = new Rectangle();
        rect.setLength(5.5);
        rect.setWidth((4.0));

        System.out.println("Length: "+ rect.getLength());
        System.out.println(("Width: "+rect.getWidth()));

        System.out.println("Area: "+ rect.calculateArea());
        System.out.println(("Perimeter: "+ rect.calculatePerimeter()));
    }
}

