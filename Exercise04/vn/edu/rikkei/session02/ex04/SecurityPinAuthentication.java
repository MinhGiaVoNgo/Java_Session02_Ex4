package vn.edu.rikkei.session02.ex04;

import java.util.Scanner;

public class SecurityPinAuthentication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final String SECRET_PIN = "889900";
        final int MAX_ATTEMPTS = 3;

        int attempts = 0;
        boolean isAuthenticated = false;

        System.out.println("--- CỔNG XÁC THỰC AN TOÀN HỆ THỐNG ---");

        while (attempts < MAX_ATTEMPTS) {
            System.out.printf("[Lần %d/%d] Nhập mã PIN bảo mật: ",
                    attempts + 1, MAX_ATTEMPTS);
            String enteredPin = scanner.nextLine();
            attempts++;

            if (enteredPin.equals(SECRET_PIN)) {
                isAuthenticated = true;
                System.out.println("+-------------------------------------------------------+");
                System.out.println("|  XÁC THỰC THÀNH CÔNG — CHÀO MỪNG QUẢN TRỊ VIÊN!       |");
                System.out.println("+-------------------------------------------------------+");
                break;
            }

            int remainingAttempts = MAX_ATTEMPTS - attempts;
            System.out.printf(
                    " => Mật khẩu không chính xác! Bạn còn %d lần thử.%n",
                    remainingAttempts);
        }

        if (!isAuthenticated) {
            System.out.println("+-------------------------------------------------------+");
            System.out.println("| TÀI KHOẢN ĐÃ BỊ KHÓA DO NHẬP SAI MÃ PIN QUÁ 3 LẦN!     |");
            System.out.println("+-------------------------------------------------------+");
        }

        scanner.close();
    }
}
