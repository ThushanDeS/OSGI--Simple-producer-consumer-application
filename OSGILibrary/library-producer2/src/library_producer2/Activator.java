package library_producer2;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<AuthorService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        AuthorService authorService = new AuthorServiceImpl();
        registration = context.registerService(AuthorService.class, authorService, null);
        System.out.println("Producer 2: AuthorService registered.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        registration.unregister();
        System.out.println("Producer 2: AuthorService unregistered.");
    }
}
