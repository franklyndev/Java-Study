package heranca.polimorfismo.abstracts.shape.example.entities;

import revisao.nivel5.entities.Circulo;

public class Circle extends Shape{

    private Double radius;

    public Circle(Double radius) {
        this.radius = radius;
    }

    @Override
    public Double area() {
        return Math.PI * radius * radius;
    }
}
