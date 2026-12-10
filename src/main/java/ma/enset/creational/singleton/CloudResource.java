package ma.enset.creational.singleton;

public class CloudResource {

    private final String resourceId;
    private final String type;
    private final String region;

    public CloudResource(String resourceId, String type, String region) {
        this.resourceId = resourceId;
        this.type = type;
        this.region = region;
    }

    public String getResourceId() {
        return resourceId;
    }

    public String getType() {
        return type;
    }

    public String getRegion() {
        return region;
    }
}
