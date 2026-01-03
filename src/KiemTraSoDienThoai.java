import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Custom Exception
class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    // Phuong thuc kiem tra so dien thoai
    public static void validate(String phone) throws InvalidPhoneNumberLengthException {
        // Kiem tra ky tu khong hop le (chi cho phep chu so)
        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberLengthException("Chua ky tu khong hop le");
        }

        // Kiem tra do dai (VD: 10 so)
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai do dai (phai du 10 so)");
        }
    }
}

public class KiemTraSoDienThoai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> soHopLe = new ArrayList<>();
        List<String> soKhongHopLe = new ArrayList<>();

        System.out.print("Nhap danh sach so dien thoai (cach nhau boi dau phay): ");
        String input = scanner.nextLine();

        // Tach chuoi theo dau phay
        String[] phones = input.split(",");

        for (String rawPhone : phones) {
            String phone = rawPhone.trim(); // loai bo khoang trang

            try {
                InvalidPhoneNumberLengthException.validate(phone);
                soHopLe.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                soKhongHopLe.add(phone + " -> " + e.getMessage());
            }
        }

        // Hien thi ket qua
        System.out.println("\nDanh sach so dien thoai hop le:");
        for (String p : soHopLe) {
            System.out.println(p);
        }

        System.out.println("\nDanh sach so dien thoai khong hop le:");
        for (String p : soKhongHopLe) {
            System.out.println(p);
        }

        scanner.close();
    }
}
