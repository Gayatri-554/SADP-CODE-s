interface Shape {
    void draw();
}

class Rectangle implements Shape {
    public void draw() { System.out.println("Inside Rectangle::draw() method."); }
}
class Square implements Shape {
    public void draw() { System.out.println("Inside Square::draw() method."); }
}
class Circle implements Shape {
    public void draw() { System.out.println("Inside Circle::draw() method."); }
}
class RoundedRectangle implements Shape {
    public void draw() { System.out.println("Inside RoundedRectangle::draw() method."); }
}
class RoundedSquare implements Shape {
    public void draw() { System.out.println("Inside RoundedSquare::draw() method."); }
}

// Abstract Factory
abstract class AbstractShapeFactory {
    abstract Shape getShape(String shapeType);
}

class ShapeFactory extends AbstractShapeFactory {
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) return new Rectangle();
        if (shapeType.equalsIgnoreCase("SQUARE"))    return new Square();
        if (shapeType.equalsIgnoreCase("CIRCLE"))    return new Circle();
        return null;
    }
}

class RoundedShapeFactory extends AbstractShapeFactory {
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) return new RoundedRectangle();
        if (shapeType.equalsIgnoreCase("SQUARE"))    return new RoundedSquare();
        return null;
    }
}

// Factory producer
class FactoryProducer {
    static AbstractShapeFactory getFactory(boolean rounded) {
        return rounded ? new RoundedShapeFactory() : new ShapeFactory();
    }
}

public class AbstractFactoryShape {
    public static void main(String[] args) {
        AbstractShapeFactory shapeFactory = FactoryProducer.getFactory(false);
        shapeFactory.getShape("RECTANGLE").draw();
        shapeFactory.getShape("SQUARE").draw();
        shapeFactory.getShape("CIRCLE").draw();

        AbstractShapeFactory roundedFactory = FactoryProducer.getFactory(true);
        roundedFactory.getShape("RECTANGLE").draw();
        roundedFactory.getShape("SQUARE").draw();
    }
}
