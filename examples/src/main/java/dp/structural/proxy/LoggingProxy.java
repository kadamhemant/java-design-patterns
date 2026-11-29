package dp.structural.proxy;

import java.lang.reflect.Proxy;
import java.util.function.Consumer;

/**
 * Modern Java twist: a DYNAMIC PROXY from {@code java.lang.reflect.Proxy}.
 *
 * One generic handler can wrap ANY interface, so you do not hand-write a proxy
 * class per interface. This is the mechanism behind Spring AOP, Hibernate lazy
 * loading and many mocking tools.
 */
public final class LoggingProxy {

    private LoggingProxy() {}

    @SuppressWarnings("unchecked")
    public static <T> T wrap(T target, Class<T> iface, Consumer<String> log) {
        return (T) Proxy.newProxyInstance(
                iface.getClassLoader(),
                new Class<?>[] {iface},
                (proxy, method, args) -> {
                    log.accept("-> " + iface.getSimpleName() + "." + method.getName() + "()");
                    Object result = method.invoke(target, args);
                    log.accept("<- " + result);
                    return result;
                });
    }
}
