package vehicle.causeway.domain.model.vehicledoc;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import vehicle.causeway.domain.enums.CoverageKindDefn.CoverageType;

public class InsurancePolicy extends BaseVDocument {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CoverageType coverageType; // THIRD_PARTY, COMPREHENSIVE

    @Column(nullable = false)
    private String policyHolderName;

    private String coverNoteNumber;
}
