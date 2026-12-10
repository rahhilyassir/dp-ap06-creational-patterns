package ma.enset.creational.prototype;

public class ScalingPolicy implements Cloneable {

    private int minReplicas;
    private int maxReplicas;
    private int targetCpuPercent;

    public ScalingPolicy(int minReplicas, int maxReplicas, int targetCpuPercent) {
        this.minReplicas = minReplicas;
        this.maxReplicas = maxReplicas;
        this.targetCpuPercent = targetCpuPercent;
    }

    public int getMinReplicas() {
        return minReplicas;
    }

    public void setMinReplicas(int minReplicas) {
        this.minReplicas = minReplicas;
    }

    public int getMaxReplicas() {
        return maxReplicas;
    }

    public void setMaxReplicas(int maxReplicas) {
        this.maxReplicas = maxReplicas;
    }

    public int getTargetCpuPercent() {
        return targetCpuPercent;
    }

    public void setTargetCpuPercent(int targetCpuPercent) {
        this.targetCpuPercent = targetCpuPercent;
    }

    @Override
    public ScalingPolicy clone() {
        try {
            return (ScalingPolicy) super.clone();
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }
}
