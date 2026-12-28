import java.io.PrintWriter;
import java.util.Random;

public class DataCollection {
    public static void main(String[] args) throws Exception {
        String[] ranks = {"assistant", "associate", "full"};
        Random random = new Random();

        try (PrintWriter out = new PrintWriter("Salary.txt")) {
            for (int i = 1; i <= 1000; i++) {
                // 随机选级别：0 assistant，1 associate，2 full
                int index = random.nextInt(3);
                String rank = ranks[index];
                double salary;

                switch (index) {
                    case 0 -> salary = 50000 + random.nextDouble() * (80000 - 50000);
                    case 1 -> salary = 60000 + random.nextDouble() * (110000 - 60000);
                    default -> salary = 75000 + random.nextDouble() * (130000 - 75000);
                }

                String firstName = "FirstName" + i;
                String lastName = "LastName" + i;

                out.printf("%s %s %s %.2f%n",
                        firstName, lastName, rank, salary);
            }
        }

        System.out.println("Salary.txt 创建成功！");
    }
}
