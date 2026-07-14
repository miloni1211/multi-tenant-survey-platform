package com.surveyapp.survey_management_system.config;

import org.flywaydb.core.Flyway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

/**
 * Runs once at application startup, applying Flyway migrations from
 * db/migration/tenant to each provisioned tenant schema. This is a temporary
 * manual approach for local development; a future admin API for tenant
 * provisioning would trigger this same logic per-tenant instead of looping
 * over a hardcoded list at startup.
 */
@Component
public class TenantSchemaMigrator implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(TenantSchemaMigrator.class);

    private final DataSource org1DataSource;
    private final DataSource org2DataSource;
    private final DataSource org3DataSource;

    public TenantSchemaMigrator(
            @Qualifier("org1DataSource") DataSource org1DataSource,
            @Qualifier("org2DataSource") DataSource org2DataSource,
            @Qualifier("org3DataSource") DataSource org3DataSource) {
        this.org1DataSource = org1DataSource;
        this.org2DataSource = org2DataSource;
        this.org3DataSource = org3DataSource;
    }

    @Override
    public void run(String... args) {
        migrateSchema("org1", org1DataSource);
        migrateSchema("org2", org2DataSource);
        migrateSchema("org3", org3DataSource);
    }

    private void migrateSchema(String name, DataSource dataSource) {
        log.info("Applying tenant migrations to {}...", name);
        Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration/tenant")
                .load()
                .migrate();
        log.info("{} migration complete.", name);
    }
}
