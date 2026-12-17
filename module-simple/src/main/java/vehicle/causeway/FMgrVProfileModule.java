package vehicle.causeway;

import org.apache.causeway.persistence.jpa.applib.CausewayModulePersistenceJpaApplib;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import vehicle.causeway.domain.DomainPackageClasses;

/**
 * Configuration module for managing motor vehicular information, such as government licensing, registration, and motor vehicular insurance.
 * 
 * Provides:
 * - motor vehicular information, such as government licensing, registration, and motor vehicular insurance.
 * 
 * @author Denton East
 * @since fmgr-vprofile-core:1.0.0
 */
@Configuration
@Import({
    CausewayModulePersistenceJpaApplib.class,
})
@ComponentScan
@EnableJpaRepositories(
    basePackageClasses = {DomainPackageClasses.class}
)
@EntityScan(
    basePackageClasses = {DomainPackageClasses.class}
)
public class FMgrVProfileModule {
    public static final String NAMESPACE = "fmgr.vprofile.causeway.core";
    public static final String SCHEMA = "fmgrVprofile";
    //
    public static final String TABLE_PREFIX = "fmgr_";
    
    /**
     * Module description
     */
    public static final String DESCRIPTION = "Management of motor vehicular information, such as government licensing, registration, and motor vehicular insurance Module";
}
