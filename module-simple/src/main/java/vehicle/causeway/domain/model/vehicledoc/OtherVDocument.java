package vehicle.causeway.domain.model.vehicledoc;

import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Table(name = "vehicle_compliance_documents", indexes = {
    @Index(name = "idx_doc_expiry", columnList = "expiryDate"),
    @Index(name = "idx_vehicle_doc_type", columnList = "vehicle_id, documentType")
})
public class OtherVDocument extends BaseVDocument {
	
}
