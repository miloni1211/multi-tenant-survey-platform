package com.surveyapp.survey_management_system.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.util.Map;

/**
 * Builds one HikariCP-backed DataSource per schema (registry + each tenant)
 * and assembles them into a single routing DataSource that Spring uses
 * everywhere. Connection details are hardcoded for now; a future admin API
 * for dynamic tenant provisioning would build this map from the tenants table
 * instead.
 */
@Configuration
public class DataSourceConfig {

    private static final String URL_PREFIX = "jdbc:mysql://localhost:3306/";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root123";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    @Bean
    @Primary
    public DataSource routingDataSource() {
        HikariDataSource registryDs = buildRegistryDataSource();

        Map<Object, Object> targetDataSources = Map.of(
                "registry", registryDs,
                "org1",     buildOrg1DataSource(),
                "org2",     buildOrg2DataSource(),
                "org3",     buildOrg3DataSource()
        );

        TenantRoutingDataSource routingDataSource = new TenantRoutingDataSource();
        routingDataSource.setTargetDataSources(targetDataSources);
        routingDataSource.setDefaultTargetDataSource(registryDs);
        routingDataSource.afterPropertiesSet();
        return routingDataSource;
    }

    @Bean(name = "org1DataSource")
    public DataSource org1DataSource() {
        return buildOrg1DataSource();
    }

    @Bean(name = "org2DataSource")
    public DataSource org2DataSource() {
        return buildOrg2DataSource();
    }

    @Bean(name = "org3DataSource")
    public DataSource org3DataSource() {
        return buildOrg3DataSource();
    }

    private HikariDataSource buildRegistryDataSource() {
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .url(URL_PREFIX + "tenant_registry")
                .username(USERNAME)
                .password(PASSWORD)
                .driverClassName(DRIVER)
                .build();
    }

    private HikariDataSource buildOrg1DataSource() {
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .url(URL_PREFIX + "tenant_org1")
                .username(USERNAME)
                .password(PASSWORD)
                .driverClassName(DRIVER)
                .build();
    }

    private HikariDataSource buildOrg2DataSource() {
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .url(URL_PREFIX + "tenant_org2")
                .username(USERNAME)
                .password(PASSWORD)
                .driverClassName(DRIVER)
                .build();
    }

    private HikariDataSource buildOrg3DataSource() {
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .url(URL_PREFIX + "tenant_org3")
                .username(USERNAME)
                .password(PASSWORD)
                .driverClassName(DRIVER)
                .build();
    }
}
