package vehicle.causeway.domain.model.vehicledoc;

import static org.apache.causeway.applib.annotation.SemanticsOf.IDEMPOTENT;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.apache.causeway.applib.annotation.Action;
import org.apache.causeway.applib.annotation.ActionLayout;
import org.apache.causeway.applib.annotation.MemberSupport;
import org.apache.causeway.applib.annotation.Optionality;
import org.apache.causeway.applib.annotation.Property;
import org.apache.causeway.applib.annotation.PropertyLayout;
import org.apache.causeway.applib.annotation.Publishing;
import org.apache.causeway.applib.value.Blob;
import org.apache.causeway.extensions.pdfjs.applib.annotations.PdfJsViewer;
import org.apache.causeway.persistence.jpa.applib.types.BlobJpaEmbeddable;
import org.springframework.lang.Nullable;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import vehicle.causeway.domain.enums.VDocumentKindDefn;
import vehicle.causeway.domain.enums.ComplianceStatusKindDefn.ComplianceStatusKind;
import vehicle.causeway.domain.enums.VDocumentKindDefn.VDocumentKind;
import vehicle.causeway.domain.model.authority.Authority;
import vehicle.causeway.domain.model.vehicle.Vehicle;

@MappedSuperclass
public abstract class BaseVDocument {
    @Column(nullable = false, unique = true)
    private String documentNumber;

    @Column(name = "document_kind", length = VDocumentKindDefn.COLUMN_LENGTH, nullable = false)
    private VDocumentKind documentKind;

    @Column(nullable = false)
    private LocalDate issueDate;

    @Column(nullable = false)
    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceStatusKind status; // ACTIVE, EXPIRED, REVOKED, PENDING

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issuing_authority_id", nullable = false)
    private Authority issuingAuthority;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(nullable = false)
    private boolean isCurrent = true; // Marks the active record vs. historical renewals

    private String attachmentUrl; // Link to scanned PDF/image in S3/Blob storage

    @AttributeOverrides({
            @AttributeOverride(name="name",    column=@Column(name="attachment_name")),
            @AttributeOverride(name="mimeType",column=@Column(name="attachment_mimeType")),
            @AttributeOverride(name="bytes",   column=@Column(name="attachment_bytes"))
    })
    @Embedded
    private BlobJpaEmbeddable attachment;

    @PdfJsViewer
    @Property(optionality = Optionality.OPTIONAL)
    @PropertyLayout(fieldSetId = "content", sequence = "1")
    public Blob getAttachment() {
        return BlobJpaEmbeddable.toBlob(attachment);
    }
    public void setAttachment(final Blob attachment) {
        this.attachment = BlobJpaEmbeddable.fromBlob(attachment);
    }

    @Action(semantics = IDEMPOTENT, commandPublishing = Publishing.ENABLED, executionPublishing = Publishing.ENABLED)
    @ActionLayout(associateWith = "attachment", position = ActionLayout.Position.PANEL)
    public BaseVDocument updateAttachment(
            @Nullable final Blob attachment) {
        setAttachment(attachment);
        return this;
    }
    @MemberSupport public Blob default0UpdateAttachment() {
        return getAttachment();
    }

    public boolean isValidOn(LocalDate date) {
        return status == ComplianceStatusKind.VALID 
            && !date.isBefore(issueDate) 
            && !date.isAfter(expiryDate);
    }

    @Transient
    public ComplianceStatusKind getStatus(int warningThresholdDays) {
        LocalDate today = LocalDate.now();
        if (today.isAfter(expiryDate)) {
            return ComplianceStatusKind.EXPIRED;
        }
        long daysRemaining = ChronoUnit.DAYS.between(today, expiryDate);
        if (daysRemaining <= warningThresholdDays) {
            return ComplianceStatusKind.EXPIRING_SOON;
        }
        return ComplianceStatusKind.VALID;
    }
}
