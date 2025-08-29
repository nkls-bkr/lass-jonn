package dev.bruenker.assignservice.adapters.driving.teslamate.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.Nonnull;

import javax.sql.DataSource;

@Configuration
public class TeslamateDatabaseConfiguration {

    @Bean
    @ConfigurationProperties("spring.datasource.teslamate")
    @Nonnull
    public DataSourceProperties teslamateDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource teslamateDataSource() {
        return teslamateDataSourceProperties()
                .initializeDataSourceBuilder()
                .build();
    }
}
