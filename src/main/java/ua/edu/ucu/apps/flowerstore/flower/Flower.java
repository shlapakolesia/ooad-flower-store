package ua.edu.ucu.apps.flowerstore.flower;

public class Flower {
    private final FlowerType flowerType;
    private double sepalLength;
    private FlowerColor color;
    private double price;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        this.flowerType = flowerType;
    }

    public Flower(Flower other) {
        this(other.flowerType);
        sepalLength = other.sepalLength;
        color = other.color;
        price = other.price;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("Sepal length cannot be negative");
        }
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color == null ? null : color.toString();
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Color is required");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
