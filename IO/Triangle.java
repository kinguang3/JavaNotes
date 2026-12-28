public class Triangle {
    private double side1;
    private double side2;
    private double side3;
    public Triangle(double side1, double side2, double side3) throws IllegalArgumentException {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new IllegalArgumentException("边长必须为正数");
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new IllegalArgumentException("三角形不成立");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
}
