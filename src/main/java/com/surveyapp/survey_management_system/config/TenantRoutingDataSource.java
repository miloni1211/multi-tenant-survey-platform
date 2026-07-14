package com.surveyapp.survey_management_system.config;

import com.surveyapp.survey_management_system.tenant.TenantContext;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

/**
 * A routing DataSource that does not connect to a single database. For every
 * operation requiring a connection, it calls TenantContext.getTenant() and
 * routes to the matching DataSource from the target map configured in
 * DataSourceConfig. When no tenant context is set (e.g. during startup or
 * admin operations), this defaults to the "registry" schema.
 */
public class TenantRoutingDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        String tenantId = TenantContext.getTenant();
        return tenantId != null ? tenantId : "registry";
    }
}
