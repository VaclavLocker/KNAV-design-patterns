package proxy;

import java.util.Map;

public class ProxyDemo {

    public static void main(String[] args) {
        RealPhoneSpecService realService = new RealPhoneSpecService(Map.of(
                "iPhone 16 Pro", "6.3\" display, A18 Pro chip, 128 GB",
                "Galaxy S25", "6.2\" display, Snapdragon 8 Elite, 128 GB"));
        PhoneSpecCacheProxy specs = new PhoneSpecCacheProxy(realService);

        System.out.println(specs.getSpecs("iPhone 16 Pro"));
        System.out.println(specs.getSpecs("iPhone 16 Pro"));
        System.out.println("Database loads after a cache hit: " + realService.getDatabaseLoadCount());

        System.out.println();
        specs.clearCache();
        System.out.println(specs.getSpecs("iPhone 16 Pro"));
        System.out.println("Database loads after clearing the cache: " + realService.getDatabaseLoadCount());
    }
}
