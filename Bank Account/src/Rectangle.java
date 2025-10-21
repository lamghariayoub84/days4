public class Rectangle {
    private double length ;
    private double width ;

    public  Rectangle (double length,double width)
    {
        this.length=length;
        this.width=width;
    }
    public  double getLength() {
        return length;
    }
    public void setLength(double length) {
        this.length = length;
    }

    public double calculateArea() {
        double area=length*width;
        return area;
    }

    public void  displayInfo() {
        System.out.println("length: "+length+" width: "+width+" area: "+calculateArea());
    }
}
