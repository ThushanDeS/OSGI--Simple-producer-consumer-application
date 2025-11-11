package library_producer4;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<UserService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        UserService userService = new UserServiceImpl();
        registration = context.registerService(UserService.class, userService, null);
        System.out.println("Producer 4: UserService registered.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        registration.unregister();
        System.out.println("Producer 4: UserService unregistered.");
    }
}
