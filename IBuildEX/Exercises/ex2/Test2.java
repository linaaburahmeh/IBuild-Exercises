package Exercises.ex2;


import java.util.Scanner;

public class Test2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter side1:");
        double side1 = in.nextDouble();

        System.out.println("enter side2:");
        double side2 = in.nextDouble();

        System.out.println("enter side3:");
        double side3 = in.nextDouble();

        System.out.println("enter color:");
        String color = in.next();

        System.out.println("is filled ?");
        boolean filled = in.nextBoolean();

        Triangle t1 = new Triangle(side1, side2, side3);
        t1.setColor(color);
        t1.setFilled(filled);

        System.out.println("\n" + t1.toString());
        System.out.println("Area : " + t1.getArea() + "\nperimeter : " + t1.getPerimeter() + "\ncolor : " + t1.getColor() + "\nfilled? : " + t1.isFilled());

    }

}
