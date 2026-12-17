package vehicle.causeway.domain.model.vehicle;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import vehicle.causeway.domain.enums.CustodianRoleDefn.VehicleRole;
import vehicle.causeway.domain.model.custodian.Custodian;

@Table(
    name = "vehicle_role_assignments",
    uniqueConstraints = @UniqueConstraint(columnNames = {"vehicle_id", "individual_id", "role"})
)
public class VehicleCustodian {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "individual_id", nullable = false)
    private Custodian individual;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleRole role;

    private LocalDate effectiveDate;
    private LocalDate expirationDate;
}
