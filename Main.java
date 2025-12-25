import java.util.Scanner;

class Circle {
    private double x;
    private double y;
    private double radius;

    public void init() {
        this.x = 0;
        this.y = 0;
        this.radius = 1;
    }

    public void read() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите координату x: ");
        this.x = scanner.nextDouble();
        System.out.print("Введите координату y: ");
        this.y = scanner.nextDouble();
        System.out.print("Введите радиус: ");
        this.radius = scanner.nextDouble();
    }

    public void display() {
        System.out.println("Окружность: центр(" + x + ", " + y + "), радиус = " + radius);
    }

    public double distanceToOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    public static Circle add(Circle c1, Circle c2) {
        Circle result = new Circle();
        result.x = (c1.x + c2.x) / 2;
        result.y = (c1.y + c2.y) / 2;
        result.radius = c1.radius + c2.radius;
        return result;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

public class Main {
    public static void main(String[] args) {
        Circle circle1 = new Circle();
        Circle circle2 = new Circle();
        Circle circle3 = new Circle();

        circle1.init();
        circle1.display();
        System.out.println("Расстояние до начала координат: " + circle1.distanceToOrigin());

        System.out.println("\nВвод данных для второй окружности:");
        circle2.read();
        circle2.display();
        System.out.println("Расстояние до начала координат: " + circle2.distanceToOrigin());

        circle3 = Circle.add(circle1, circle2);
        System.out.println("\nРезультат сложения окружностей:");
        circle3.display();

        circle1.setRadius(10.5);
        System.out.println("\nНовый радиус первой окружности: " + circle1.getRadius());
    }
}