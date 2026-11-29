package dp.structural.proxy;

/**
 * AFTER: a VIRTUAL PROXY. It looks exactly like an {@link Image} but only
 * creates the {@link RealImage} the first time {@link #display()} is called,
 * and then reuses it.
 */
public class LazyImageProxy implements Image {

    private final String fileName;
    private RealImage real; // created on demand

    public LazyImageProxy(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String display() {
        if (real == null) {
            real = new RealImage(fileName);
        }
        return real.display();
    }

    public boolean isLoaded() {
        return real != null;
    }
}
