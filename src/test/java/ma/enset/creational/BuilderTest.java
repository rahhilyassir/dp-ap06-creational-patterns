package ma.enset.creational;

import ma.enset.creational.builder.CloudResource;
import ma.enset.creational.builder.CloudResourceDirector;
import ma.enset.creational.builder.Environment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BuilderTest {

    @Test
    void builderAppliesDefaults() {
        CloudResource resource = CloudResource.builder().resourceId("vm-1").build();
        assertEquals("eu-west-1", resource.getRegion());
        assertEquals(2, resource.getCpu());
        assertEquals(4, resource.getMemoryGb());
        assertEquals(Environment.DEV, resource.getEnvironment());
    }

    @Test
    void directorCreatesProductionPreset() {
        CloudResource resource = new CloudResourceDirector().production("prod-1");
        assertEquals(Environment.PROD, resource.getEnvironment());
        assertEquals(8, resource.getCpu());
        assertEquals("daily", resource.getTags().get("backup"));
    }

    @Test
    void buildRejectsMissingId() {
        assertThrows(IllegalStateException.class, () -> CloudResource.builder().build());
    }
}
