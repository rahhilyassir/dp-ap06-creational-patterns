package ma.enset.creational.builder;

public class CloudResourceDirector {

    public CloudResource development(String id) {
        return CloudResource.builder()
                .resourceId(id)
                .environment(Environment.DEV)
                .cpu(1)
                .memoryGb(2)
                .storageGb(10)
                .build();
    }

    public CloudResource production(String id) {
        return CloudResource.builder()
                .resourceId(id)
                .environment(Environment.PROD)
                .cpu(8)
                .memoryGb(32)
                .storageGb(500)
                .region("eu-west-3")
                .tag("backup", "daily")
                .build();
    }
}
