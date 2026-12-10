package ma.enset.creational.prototype;

/**
 * Prototype with a mutable nested object. clone() performs a shallow copy and
 * deepClone() also clones the ScalingPolicy so the copies are independent.
 */
public class DeploymentSpec implements Cloneable {

    private String name;
    private int replicas;
    private ScalingPolicy scalingPolicy;

    public DeploymentSpec(String name, int replicas, ScalingPolicy scalingPolicy) {
        this.name = name;
        this.replicas = replicas;
        this.scalingPolicy = scalingPolicy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getReplicas() {
        return replicas;
    }

    public void setReplicas(int replicas) {
        this.replicas = replicas;
    }

    public ScalingPolicy getScalingPolicy() {
        return scalingPolicy;
    }

    public void setScalingPolicy(ScalingPolicy scalingPolicy) {
        this.scalingPolicy = scalingPolicy;
    }

    @Override
    public DeploymentSpec clone() {
        try {
            return (DeploymentSpec) super.clone();
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }

    public DeploymentSpec deepClone() {
        DeploymentSpec copy = clone();
        if (scalingPolicy != null) {
            copy.scalingPolicy = scalingPolicy.clone();
        }
        return copy;
    }
}
