package vehicle.causeway.domain.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public interface VDocumentKindDefn {
    /** The maximum number of characters for the ID column. */
    static final int COLUMN_LENGTH = 5;

	enum VDocumentKind {
	    REGISTRATION("REGIS", "Registration", "Vehicle Registration Document"),
	    FITNESS("FITNS", "Fitness", "Vehicle Fitness Certificate"),
	    INSURANCE("INSUR", "Insurance", "Vehicle Insurance Policy"),
	    ROAD_LICENSE("ROADL", "Road License", "Vehicle Road License"),
	    INSPECTION("INSPC", "Inspection", "Vehicle Inspection Report");
        //
        /** The unique Id. */
        private final String id;
        /** The title. */
        private final String title;
        /** The description. */
        private final String description;

        private VDocumentKind(String id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }

        @SuppressWarnings(value = "unused")
        private VDocumentKind(String id, String title) {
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
         * Return the corresponding {@link VDocumentKind} given the supplied ID string
         * or {@code null} otherwise.
         * @param id
         *        The unique Id.
         * @return
         */
        public static VDocumentKind valueOfId(final String id) {
            if (null == id) {
                return null;
            }
            for (VDocumentKind item : values()) {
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
    public static class VDocumentKindConverter implements AttributeConverter<VDocumentKind, String> {

        @Override
        public String convertToDatabaseColumn(VDocumentKind kind) {
            if (null == kind) {
                return null;
            }
            return kind.getId();
        }

        @Override
        public VDocumentKind convertToEntityAttribute(String data) {
            if (null == data) {
                return null;
            }
            return VDocumentKind.valueOfId(data);
        }
    }
}
