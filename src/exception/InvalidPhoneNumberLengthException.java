package exception;


public class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    /**
     * Phương thức kiểm tra tính hợp lệ của số điện thoại.
     * Ném ra ngoại lệ InvalidPhoneNumberLengthException nếu vi phạm quy tắc.
     */
    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        // Biểu thức chính quy "^[0-9]+$" kiểm tra chuỗi CHỈ chứa toàn các chữ số
        if (!phone.matches("^[0-9]+$")) {
            throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ (chữ, khoảng trắng hoặc ký tự đặc biệt).");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Độ dài không hợp lệ (phải gồm đúng 10 chữ số).");
        }
    }
}

