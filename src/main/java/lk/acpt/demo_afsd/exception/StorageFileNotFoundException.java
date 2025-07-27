package lk.acpt.demo_afsd.exception;

public class StorageFileNotFoundException extends RuntimeException {
    public StorageFileNotFoundException(String message) {
        super(message);

    }
    public StorageFileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
