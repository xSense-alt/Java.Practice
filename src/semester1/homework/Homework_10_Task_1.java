package semester1.homework;

interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1;

    void scale(double factor);
}

interface Rotatable2D {
    void rotate(double deltaDegrees);

    double getRotationAngle();
}

abstract class AbstractShape2D {
    private final String name;
    private double centerX;
    private double centerY;

    public AbstractShape2D(String name, double centerX, double centerY) {
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public String getName() {
        return name;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public final double getIsoperimetricQuotient() {
        double perimeter = getPerimeter();

        if (perimeter == 0) {
            return 0;
        }

        return 4 * Math.PI * getArea() / (perimeter * perimeter);
    }

    @Override
    public String toString() {
        return String.format(
                "%s['%s', center=(%.1f; %.1f), S=%.2f, P=%.2f, Q=%.4f]",
                getClass().getSimpleName(), name, centerX, centerY,
                getArea(), getPerimeter(), getIsoperimetricQuotient()
        );
    }
}

class CircleShape extends AbstractShape2D implements Scalable2D {
    private double radius;

    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        this.radius = Math.max(radius, Scalable2D.MIN_SCALE_FACTOR);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void scale(double factor) {
        factor = Math.max(factor, MIN_SCALE_FACTOR);
        radius *= factor;
    }

    @Override
    public String toString() {
        return String.format(
                "CircleShape['%s', center=(%.1f; %.1f), r=%.2f | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), radius,
                getArea(), getPerimeter(), getIsoperimetricQuotient()
        );
    }
}

class RectangleShape extends AbstractShape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;

    public RectangleShape(String name, double centerX, double centerY,
                          double width, double height) {
        super(name, centerX, centerY);
        this.width = Math.max(width, MIN_SCALE_FACTOR);
        this.height = Math.max(height, MIN_SCALE_FACTOR);
        this.rotationAngle = 0;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void scale(double factor) {
        factor = Math.max(factor, MIN_SCALE_FACTOR);
        width *= factor;
        height *= factor;
    }

    @Override
    public void rotate(double deltaDegrees) {
        rotationAngle = (rotationAngle + deltaDegrees) % 360;

        if (rotationAngle < 0) {
            rotationAngle += 360;
        }
    }

    @Override
    public double getRotationAngle() {
        return rotationAngle;
    }

    @Override
    public String toString() {
        return String.format(
                "RectangleShape['%s', center=(%.1f; %.1f), %.2fx%.2f, angle=%.1f° | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), width, height,
                rotationAngle, getArea(), getPerimeter(), getIsoperimetricQuotient()
        );
    }
}

final class ImmutableReferenceSquare extends AbstractShape2D {
    private final double side;

    public ImmutableReferenceSquare(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        this.side = Math.max(side, Scalable2D.MIN_SCALE_FACTOR);
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return String.format(
                "ImmutableReferenceSquare['%s', center=(%.1f; %.1f), side=%.2f | S=%.2f, P=%.2f, Q=%.4f]",
                getName(), getCenterX(), getCenterY(), side,
                getArea(), getPerimeter(), getIsoperimetricQuotient()
        );
    }
}

public class Homework_10_Task_1 {

    public static double calculateTotalArea(AbstractShape2D[] shapes) {
        double totalArea = 0;

        for (AbstractShape2D shape : shapes) {
            totalArea += shape.getArea();
        }

        return totalArea;
    }

    public static void transformScene(AbstractShape2D[] shapes,
                                      double scaleFactor, double rotateDeg) {
        for (AbstractShape2D shape : shapes) {
            if (shape instanceof Scalable2D scalable) {
                scalable.scale(scaleFactor);
                System.out.printf("   [Scalable2D] '%s' масштабовано в %.1f разів%n",
                        shape.getName(), scaleFactor);
            }

            if (shape instanceof Rotatable2D rotatable) {
                rotatable.rotate(rotateDeg);
                System.out.printf("   [Rotatable2D] '%s' повернуто на +%.1f° (поточний кут: %.1f°)%n",
                        shape.getName(), rotateDeg, rotatable.getRotationAngle());
            }

            if (!(shape instanceof Scalable2D) && !(shape instanceof Rotatable2D)) {
                System.out.printf("   [Info] '%s' (final class) пропущено — не підтримує трансформації.%n",
                        shape.getName());
            }
        }
    }

    public static void main(String[] args) {
        AbstractShape2D[] shapes = {
                new CircleShape("Коло-Лінза", 0, 0, 5),
                new RectangleShape("Рамка-А", 2, 3, 4, 6),
                new ImmutableReferenceSquare("Еталон-Квадрат", 10, 10, 5)
        };

        System.out.println("================ ПОЛІМОРФНА ГЕОМЕТРІЯ ТА ІНТЕРФЕЙСИ ТРАНСФОРМАЦІЙ ================");
        System.out.println("[СТАН СЦЕНИ ДО ТРАНСФОРМАЦІЇ]:");

        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }

        System.out.printf("Сумарна площа сцени: %.2f кв.од.%n", calculateTotalArea(shapes));

        System.out.println("\n-> Виконуємо пакетну трансформацію (scale x2.0, rotate +45.0°) через instanceof...");
        transformScene(shapes, 2.0, 45.0);

        System.out.println("\n[СТАН СЦЕНИ ПІСЛЯ ТРАНСФОРМАЦІЇ]:");

        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }

        System.out.printf("Нова сумарна площа сцени: %.2f кв.од.%n", calculateTotalArea(shapes));
        System.out.println("==================================================================================");
    }
}
