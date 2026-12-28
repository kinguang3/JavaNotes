import java.util.Scanner;
public class TestTriangle {
    public static void main(String[] args) {  
        Scanner input = new Scanner(System.in);
        System.out.print("请输入三角形的三条边长：");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();
        try {
            Triangle triangle = new Triangle(side1, side2, side3);
            System.out.println("三角形创建成功！");
        } 
        catch (IllegalArgumentException e) {
            System.out.println("错误：" + e.getMessage());
        }
    }
}
