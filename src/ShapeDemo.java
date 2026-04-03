public class ShapeDemo {
    public static Shape findLargest(Shape[] shapes){
        Shape largest=shapes[0];
        for (Shape s:shapes){
            if (s.getArea()>largest.getArea()){
                largest=s;

            }
        }
        return largest;
    }
    public static void main(String[] args){
        Shape[] shapes={
                new Circle("red", 3),
                new Rectangle("blue", 4,5),
                new triangle("green",3,4,5),
                new Circle("yellow",2.5),
                new Rectangle("black",6,3),
                new triangle("white",5,5,6)
        };
        double totalArea=0;
        for (Shape s:shapes){
            s.displayInfo();
            totalArea+=s.getArea();
        }
        Shape largest=findLargest(shapes);
        System.out.println("\nLargest shape:");
        largest.displayInfo();
        System.out.printf("\nTotal area: %.2f\n",totalArea);
    }
}
