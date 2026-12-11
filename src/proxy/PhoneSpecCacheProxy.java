package proxy;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class PhoneSpecCacheProxy implements PhoneSpecService {

    private final PhoneSpecService realService;
    private final Map<String, String> cache = new HashMap<>();

    public PhoneSpecCacheProxy(PhoneSpecService realService) {
        this.realService = Objects.requireNonNull(realService, "Real service is required");
    }

    @Override
    public String getSpecs(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model is required");
        }
        String cached = cache.get(model);
        if (cached != null) {
            System.out.println("Cache: returned specs for " + model);
            return cached;
        }
        String specs = realService.getSpecs(model);
        cache.put(model, specs);
        return specs;
    }

    public void clearCache() {
        cache.clear();
        System.out.println("Cache: cleared");
    }
}
