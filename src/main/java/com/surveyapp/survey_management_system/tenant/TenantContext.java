package com.surveyapp.survey_management_system.tenant;

/**
 * Holds the current tenant ID for the active request thread. Must be cleared
 * after each request to avoid leaking tenant context across reused threads in
 * the thread pool.
 */
public final class TenantContext {

    private static final ThreadLocal<String> CURRENT_TENANT = new ThreadLocal<>();

    private TenantContext() {}

    public static void setTenant(String tenantId) {
        CURRENT_TENANT.set(tenantId);
    }

    public static String getTenant() {
        return CURRENT_TENANT.get();
    }

    public static void clear() {
        CURRENT_TENANT.remove();
    }
}
