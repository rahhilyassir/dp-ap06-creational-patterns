package ma.enset.creational.builder;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Immutable product built step by step. The constructor is private and only
 * the nested builder can create an instance.
 */
public final class CloudResource {

    private final String resourceId;
    private final String region;
    private final int cpu;
    private final int memoryGb;
    private final int storageGb;
    private final Environment environment;
    private final Map<String, String> tags;

    private CloudResource(Builder builder) {
        this.resourceId = builder.resourceId;
        this.region = builder.region;
        this.cpu = builder.cpu;
        this.memoryGb = builder.memoryGb;
        this.storageGb = builder.storageGb;
        this.environment = builder.environment;
        this.tags = Collections.unmodifiableMap(new LinkedHashMap<>(builder.tags));
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getResourceId() {
        return resourceId;
    }

    public String getRegion() {
        return region;
    }

    public int getCpu() {
        return cpu;
    }

    public int getMemoryGb() {
        return memoryGb;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public Map<String, String> getTags() {
        return tags;
    }

    public static final class Builder {

        private String resourceId;
        private String region = "eu-west-1";
        private int cpu = 2;
        private int memoryGb = 4;
        private int storageGb = 20;
        private Environment environment = Environment.DEV;
        private final Map<String, String> tags = new LinkedHashMap<>();

        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder cpu(int cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder memoryGb(int memoryGb) {
            this.memoryGb = memoryGb;
            return this;
        }

        public Builder storageGb(int storageGb) {
            this.storageGb = storageGb;
            return this;
        }

        public Builder environment(Environment environment) {
            this.environment = environment;
            return this;
        }

        public Builder tag(String key, String value) {
            this.tags.put(key, value);
            return this;
        }

        public CloudResource build() {
            if (resourceId == null || resourceId.isBlank()) {
                throw new IllegalStateException("resourceId is required");
            }
            if (cpu <= 0) {
                throw new IllegalStateException("cpu must be positive");
            }
            if (memoryGb <= 0) {
                throw new IllegalStateException("memoryGb must be positive");
            }
            if (storageGb < 0) {
                throw new IllegalStateException("storageGb cannot be negative");
            }
            if (region == null || region.isBlank()) {
                throw new IllegalStateException("region is required");
            }
            return new CloudResource(this);
        }
    }
}
