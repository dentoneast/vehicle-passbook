package vehicle.causeway.domain.model.authority;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import vehicle.causeway.domain.enums.AuthorityKindDefn.AuthorityType;

/**
 * Issuing authority for vehicle documents, e.g., Island Traffic Authority, Insurance Company, etc.
 */
public class Authority {
    @Column(nullable = false, unique = true)
    private String name; // e.g., "Island Traffic Authority", "Tax Administration Jamaica"

    @Column(nullable = false, unique = true)
    private String code; // e.g., "ITA", "TAJ"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthorityType type; // GOVERNMENT_AGENCY, INSURANCE_COMPANY, INSPECTION_DEPOT

    private String contactEmail;
    private String contactPhone;
    private String address;
}
