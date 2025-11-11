package library_producer3;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<LibraryService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        LibraryService libraryService = new LibraryServiceImpl();
        registration = context.registerService(LibraryService.class, libraryService, null);
        System.out.println("Producer 3: LibraryService registered.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        registration.unregister();
        System.out.println("Producer 3: LibraryService unregistered.");
    }
}
