package Exercises.ex1;


public class Test1 {

    public static void main(String[] args) {
        Retangle rec1 = new Retangle(4, 40);
        Retangle rec2 = new Retangle(3.5, 35.9);

        System.out.println("rectangle 1: ");
        System.out.println("width: " + rec1.getWidth()
                + "\nheight: " + rec1.getHeight() + "\nArea: " + rec1.getArea() + "\nperimeter: " + rec1.getperimeter());
        System.out.println("-----------------------------");
        System.out.println("rectangle 2: ");
        System.out.println("width: " + rec2.getWidth()
                + "\nheight: " + rec2.getHeight() + "\nArea: " + rec2.getArea() + "\nperimeter: " + rec2.getperimeter());
    }

}
