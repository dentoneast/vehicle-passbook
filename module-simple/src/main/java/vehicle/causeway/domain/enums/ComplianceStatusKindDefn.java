package vehicle.causeway.domain.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public interface ComplianceStatusKindDefn {
    /** The maximum number of characters for the ID column. */
    static final int COLUMN_LENGTH = 5;

	enum ComplianceStatusKind {
	    VALID("VALID", "Valid", "Document is valid and not expiring soon"),
	    EXPIRING_SOON("EXPSN", "Expiring Soon", "Document is valid but expiring soon"),
	    EXPIRED("EXPRD", "Expired", "Document has expired"),
	    SUSPENDED("SUSPD", "Suspended", "Document has been suspended"),
	    REVOKED("REVOK", "Revoked", "Document has been revoked");
        //
        /** The unique Id. */
        private final String id;
        /** The title. */
        private final String title;
        /** The description. */
        private final String description;

        private ComplianceStatusKind(String id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }

        @SuppressWarnings(value = "unused")
        private ComplianceStatusKind(String id, String title) {
            this(id, title, title);
        }

        /**
         * The unique Id.
         * @return the id
         */
        public String getId() {
            return id;
        }

        /**
         * The title.
         * @return the title
         */
        public String getTitle() {
            return title;
        }

        /**
         * The description.
         * @return the description
         */
        public String getDescription() {
            return description;
        }

        /**
         * Return the corresponding {@link ComplianceStatusKind} given the supplied ID string
         * or {@code null} otherwise.
         * @param id
         *        The unique Id.
         * @return
         */
        public static ComplianceStatusKind valueOfId(final String id) {
            if (null == id) {
                return null;
            }
            for (ComplianceStatusKind item : values()) {
                if (item.id.equalsIgnoreCase(id)) {
                    return item;
                }
            }
            return null;
        }
    }

    /**
     * @author Denton East
     */
    // https://thorben-janssen.com/jpa-21-type-converter-better-way-to/
    @Converter(autoApply = true)
    public static class ComplianceStatusKindConverter implements AttributeConverter<ComplianceStatusKind, String> {

        @Override
        public String convertToDatabaseColumn(ComplianceStatusKind kind) {
            if (null == kind) {
                return null;
            }
            return kind.getId();
        }

        @Override
        public ComplianceStatusKind convertToEntityAttribute(String data) {
            if (null == data) {
                return null;
            }
            return ComplianceStatusKind.valueOfId(data);
        }
    }
}
