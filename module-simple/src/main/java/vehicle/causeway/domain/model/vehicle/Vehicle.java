package vehicle.causeway.domain.model.vehicle;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import vehicle.causeway.domain.model.vehicledoc.FitnessCertificate;
import vehicle.causeway.domain.model.vehicledoc.InsurancePolicy;
import vehicle.causeway.domain.model.vehicledoc.Registration;
import vehicle.causeway.domain.model.vehicledoc.OtherVDocument;

public class Vehicle {
    @Column(nullable = false, unique = true)
    private String registrationNumber; // e.g., License Plate

    @Column(nullable = false, unique = true)
    private String licensePlate;

    @Column(nullable = false, unique = true)
    private String chassisNumber; // VIN
    
    @Column(nullable = false, unique = true)
    private String engineNumber;

    private String make;
    private String model;
    private Integer manufactureYear;
    private String color;
    
    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<VehicleCustodian> associations = new HashSet<>();

    @OneToMany(mappedBy = "vehicle")
    private List<OtherVDocument> documents = new ArrayList<>();

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Registration> registrations = new ArrayList<>();

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FitnessCertificate> fitnessCertificates = new ArrayList<>();

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InsurancePolicy> insurancePolicies = new ArrayList<>();
}
