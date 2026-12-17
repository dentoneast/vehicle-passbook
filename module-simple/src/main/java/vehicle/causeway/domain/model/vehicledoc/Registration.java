package vehicle.causeway.domain.model.vehicledoc;

import jakarta.persistence.Column;

public class Registration extends BaseVDocument {

    @Column(nullable = false)
    private String registrationClass; // e.g., Private, Commercial, PPV

    private String feeReceiptNumber;
    private Integer validityMonths; // e.g., 6 or 12 months
}
