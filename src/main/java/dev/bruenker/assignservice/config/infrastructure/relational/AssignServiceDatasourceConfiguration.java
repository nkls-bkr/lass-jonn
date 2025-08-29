package dev.bruenker.assignservice.config.infrastructure.relational;

import jakarta.annotation.Nonnull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class AssignServiceDatasourceConfiguration {
    @Bean
    @ConfigurationProperties("spring.datasource.assign-service")
    @Nonnull
    public DataSourceProperties assignServiceDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource assignServiceDataSource() {
        return assignServiceDataSourceProperties()
                .initializeDataSourceBuilder()
                .build();
    }
}
