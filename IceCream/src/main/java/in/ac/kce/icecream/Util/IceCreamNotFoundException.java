package in.ac.kce.icecream.Util;

public class IceCreamNotFoundException extends RuntimeException {
    public IceCreamNotFoundException() {
    }

    public IceCreamNotFoundException(String message) {
        super(message);
    }
}
