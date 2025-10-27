package common;

import java.util.Scanner;

public class Utils {
    public static int getIntInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.println(">> Lỗi: Vui lòng nhập một số nguyên. Thử lại.");
            }
        }
    }
}
