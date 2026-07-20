package ws.its.ethix.core.kyc;

/**
 * KYC UBO migrator from legacy Finacle to ETHIX.
 * Related: KAN-61 — 12,400 corporate customers missing UBO data.
 */
public class UboMigrator {

    /**
     * BUG (KAN-61): assumes CORP_UBO_DTL has one UBO per row.
     * Finacle actually stores multiple UBOs delimited by "|" in a single row.
     */
    public void migrate(FinacleCorporate corp) {
        String uboString = corp.getUboDetail();
        // TODO: split by "|" and create N party_ubo rows
        UboRecord ubo = new UboRecord();
        ubo.setName(uboString); // wrong — loses N-1 UBOs
        save(ubo);
    }

    private void save(UboRecord u) {}
}

// touch for KAN-61
