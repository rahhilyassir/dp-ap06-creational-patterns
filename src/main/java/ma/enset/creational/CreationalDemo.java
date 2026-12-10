package ma.enset.creational;

import ma.enset.creational.builder.CloudResource;
import ma.enset.creational.builder.CloudResourceDirector;
import ma.enset.creational.prototype.DeploymentSpec;
import ma.enset.creational.prototype.ScalingPolicy;
import ma.enset.creational.singleton.ResourceRegistry;
import ma.enset.creational.util.JsonPrinter;

public class CreationalDemo {

    public static void main(String[] args) {
        System.out.println("=== Singleton ===");
        ResourceRegistry registry1 = ResourceRegistry.getInstance();
        ResourceRegistry registry2 = ResourceRegistry.getInstance();
        System.out.println("Same instance: " + (registry1 == registry2));

        System.out.println("\n=== Builder ===");
        CloudResourceDirector director = new CloudResourceDirector();
        CloudResource production = director.production("vm-prod-01");
        System.out.println(JsonPrinter.toJson(production));
        CloudResource custom = CloudResource.builder()
                .resourceId("vm-dev-02")
                .environment(ma.enset.creational.builder.Environment.STAGING)
                .cpu(4)
                .memoryGb(16)
                .tag("team", "platform")
                .build();
        System.out.println(JsonPrinter.toJson(custom));

        System.out.println("\n=== Prototype ===");
        DeploymentSpec original = new DeploymentSpec("api", 3, new ScalingPolicy(2, 10, 70));
        DeploymentSpec shallow = original.clone();
        shallow.getScalingPolicy().setMaxReplicas(20);
        System.out.println("Shallow shares policy: " + (original.getScalingPolicy() == shallow.getScalingPolicy()));
        DeploymentSpec deep = original.deepClone();
        deep.getScalingPolicy().setTargetCpuPercent(55);
        System.out.println("Deep shares policy: " + (original.getScalingPolicy() == deep.getScalingPolicy()));
        System.out.println("Original CPU target: " + original.getScalingPolicy().getTargetCpuPercent());
    }
}
