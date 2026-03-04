package Exercises.ex1;

public class Retangle {
private double width ;
private double height;

    public Retangle() {
        width=1;
        height=1;
    }

    public Retangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
public double getArea() {
    return width*height;
}

public double getperimeter(){
    return 2*(width+height);
}

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }





}
