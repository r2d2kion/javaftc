import java.util.Scanner;

public class SmartBulbCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = 12;
        int count = 0;
        while (n > 1) {
            n /= 2;
            count++;
        }
        System.out.print(count);
    }
}
