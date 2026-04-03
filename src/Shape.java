public abstract class Shape {
    protected String color;
    public Shape(String color){
        this.color=color;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo(){
        System.out.printf("%s | color: %s | Area: %.2f | Perimeter: %.2f\n",this.getClass().getSimpleName(),color,getArea(),getPerimeter());
    }
}
