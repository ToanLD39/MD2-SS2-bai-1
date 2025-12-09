import java.util.Scanner;

public class TinhTong1DenN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, sum = 0;
        
        System.out.print("Nhập số nguyên dương N: ");
        n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Tổng các số từ 1 đến " + n + " là: " + sum);
        }
        
        scanner.close();
    }
}
