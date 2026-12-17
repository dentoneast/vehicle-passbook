package vehicle.causeway.domain.model.vehicledoc;

import jakarta.persistence.Column;

public class FitnessCertificate extends BaseVDocument {

    @Column(nullable = false)
    private String examinationDepot; // e.g., "Spanish Town Depot"

    private String inspectorId;
    private Integer odometerReading;
    private String remarks;
}
