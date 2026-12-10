package ma.enset.creational.singleton;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Singleton with lazy, thread-safe initialization through a static holder.
 * It centralizes the inventory of provisioned resources, exactly like a
 * single repository shared by every caller.
 */
public final class ResourceRegistry {

    private final Map<String, CloudResource> resources = new LinkedHashMap<>();

    private ResourceRegistry() {
    }

    private static final class Holder {
        private static final ResourceRegistry INSTANCE = new ResourceRegistry();
    }

    public static ResourceRegistry getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized void register(CloudResource resource) {
        if (resources.containsKey(resource.getResourceId())) {
            throw new IllegalArgumentException("Resource already registered: " + resource.getResourceId());
        }
        resources.put(resource.getResourceId(), resource);
    }

    public synchronized Optional<CloudResource> find(String resourceId) {
        return Optional.ofNullable(resources.get(resourceId));
    }

    public synchronized List<CloudResource> findAll() {
        return new ArrayList<>(resources.values());
    }

    public synchronized int size() {
        return resources.size();
    }

    public synchronized void clear() {
        resources.clear();
    }
}
