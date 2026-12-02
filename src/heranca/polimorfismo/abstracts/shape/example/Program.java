package heranca.polimorfismo.abstracts.shape.example;

import heranca.polimorfismo.abstracts.shape.example.entities.Circle;
import heranca.polimorfismo.abstracts.shape.example.entities.Color;
import heranca.polimorfismo.abstracts.shape.example.entities.Rectangle;
import heranca.polimorfismo.abstracts.shape.example.entities.Shape;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Shape> list = new ArrayList<>();

        System.out.print("Enter the number of shapes: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Shape #" +i+ " data:");
            System.out.print("Rectangle or Circle (r/c): ");
            char shape = sc.next().charAt(0);
            System.out.print("Color (BLACK/BLUE/RED): ");
            Color color = Color.valueOf(sc.next().toUpperCase());
            if(shape == 'r') {
                System.out.print("Width: ");
                double w = sc.nextDouble();
                System.out.print("Height: ");
                double h = sc.nextDouble();
                list.add(new Rectangle(w, h));
            } else if (shape == 'c') {
                System.out.print("Radius: ");
                double r = sc.nextDouble();
                list.add(new Circle(r));
            }
        }

        System.out.println("SHAPE AREAS:");
        for(Shape s : list) {
            System.out.printf("%.2f%n", s.area());
        }
    }
}
