package vehicle.causeway.domain.model.custodian;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import vehicle.causeway.domain.model.vehicle.VehicleCustodian;

public class Custodian {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true)
    private String driverLicenseNumber;

    private LocalDate dateOfBirth;

    @OneToMany(mappedBy = "individual", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<VehicleCustodian> vehicleAssignments = new HashSet<>();
}
