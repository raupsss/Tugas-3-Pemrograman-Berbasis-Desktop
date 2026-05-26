// Custom Exception untuk menangani pesanan yang tidak ada di menu
public class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}