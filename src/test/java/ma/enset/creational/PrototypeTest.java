package ma.enset.creational;

import ma.enset.creational.prototype.DeploymentSpec;
import ma.enset.creational.prototype.ScalingPolicy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

class PrototypeTest {

    @Test
    void shallowCopySharesNestedObject() {
        DeploymentSpec original = new DeploymentSpec("api", 2, new ScalingPolicy(1, 5, 60));
        DeploymentSpec copy = original.clone();

        assertNotSame(original, copy);
        assertSame(original.getScalingPolicy(), copy.getScalingPolicy());
    }

    @Test
    void deepCopyClonesNestedObject() {
        DeploymentSpec original = new DeploymentSpec("api", 2, new ScalingPolicy(1, 5, 60));
        DeploymentSpec copy = original.deepClone();

        assertNotSame(original.getScalingPolicy(), copy.getScalingPolicy());
        copy.getScalingPolicy().setMaxReplicas(50);
        assertEquals(5, original.getScalingPolicy().getMaxReplicas());
        assertEquals(50, copy.getScalingPolicy().getMaxReplicas());
    }
}
