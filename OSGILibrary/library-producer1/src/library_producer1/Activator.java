package library_producer1;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<BookService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        BookService bookService = new BookServiceImpl();
        registration = context.registerService(BookService.class, bookService, null);
        System.out.println("Producer 1: BookService registered.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        registration.unregister();
        System.out.println("Producer 1: BookService unregistered.");
    }
}
