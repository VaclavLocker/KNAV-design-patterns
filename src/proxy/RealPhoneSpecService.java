package proxy;

import java.util.HashMap;
import java.util.Map;

public final class RealPhoneSpecService implements PhoneSpecService {

    private final Map<String, String> supplierDatabase;
    private int databaseLoadCount;

    public RealPhoneSpecService(Map<String, String> supplierDatabase) {
        this.supplierDatabase = new HashMap<>(supplierDatabase);
    }

    @Override
    public String getSpecs(String model) {
        String specs = supplierDatabase.get(model);
        if (specs == null) {
            throw new IllegalArgumentException("Unknown model: " + model);
        }
        databaseLoadCount++;
        System.out.println("Supplier database: loaded specs for " + model);
        return model + ": " + specs;
    }

    public int getDatabaseLoadCount() {
        return databaseLoadCount;
    }
}
