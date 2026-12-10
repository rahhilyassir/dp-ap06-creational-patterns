package ma.enset.creational;

import ma.enset.creational.singleton.CloudResource;
import ma.enset.creational.singleton.ResourceRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SingletonTest {

    private final ResourceRegistry registry = ResourceRegistry.getInstance();

    @BeforeEach
    void clear() {
        registry.clear();
    }

    @Test
    void getInstanceAlwaysReturnsSameObject() {
        assertSame(ResourceRegistry.getInstance(), ResourceRegistry.getInstance());
    }

    @Test
    void registeredResourcesAreShared() {
        registry.register(new CloudResource("vm-1", "VM", "eu-west-1"));
        assertEquals(1, ResourceRegistry.getInstance().size());
        assertEquals("VM", ResourceRegistry.getInstance().find("vm-1").orElseThrow().getType());
    }
}
