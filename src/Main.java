import exception.InvalidPhoneNumberLengthException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- KIỂM TRA TÍNH HỢP LỆ CỦA SỐ ĐIỆN THOẠI ---");
        System.out.println("Nhập danh sách các số điện thoại (ngăn cách nhau bởi dấu phẩy):");
        String input = scanner.nextLine();

        String[] phoneNumbers = input.split(",");

        List<String> validPhones = new ArrayList<>();
        List<String> invalidPhones = new ArrayList<>();

        for (String phone : phoneNumbers) {

            String trimmedPhone = phone.trim();

            if (trimmedPhone.isEmpty()) {
                continue;
            }

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(trimmedPhone);

                validPhones.add(trimmedPhone);

            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhones.add(trimmedPhone + " -> " + e.getMessage());
            }
        }

        System.out.println("\n================ KẾT QUẢ ================");

        System.out.println("[+] Danh sách số điện thoại HỢP LỆ:");
        if (validPhones.isEmpty()) {
            System.out.println("  (Không có số nào hợp lệ)");
        } else {
            for (String validPhone : validPhones) {
                System.out.println("  - " + validPhone);
            }
        }

        System.out.println("\n[-] Danh sách số điện thoại KHÔNG HỢP LỆ:");
        if (invalidPhones.isEmpty()) {
            System.out.println("  (Không có số nào bị lỗi)");
        } else {
            for (String invalidPhone : invalidPhones) {
                System.out.println("  - " + invalidPhone);
            }
        }

        scanner.close();
    }
}