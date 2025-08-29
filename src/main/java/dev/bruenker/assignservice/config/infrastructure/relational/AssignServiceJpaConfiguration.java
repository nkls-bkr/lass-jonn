package dev.bruenker.assignservice.config.infrastructure.relational;

import jakarta.annotation.Nonnull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

import static java.util.Objects.requireNonNull;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "dev.bruenker.assignservice.adapters.driven.infrastructure.relational.repository",
        entityManagerFactoryRef = "assignServiceEntityManagerFactory",
        transactionManagerRef = "assignServiceTransactionManager"
)
public class AssignServiceJpaConfiguration {

    @Bean
    public LocalContainerEntityManagerFactoryBean assignServiceEntityManagerFactory(
            @Qualifier("assignServiceDataSource") @Nonnull final DataSource dataSource
    ) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan("dev.bruenker.assignservice.adapters.driven.infrastructure.relational.entity");

        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setGenerateDdl(false);
        em.setJpaVendorAdapter(vendorAdapter);

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "validate");
        em.setJpaPropertyMap(properties);

        return em;
    }

    @Bean
    @Primary
    public PlatformTransactionManager assignServiceTransactionManager(
            @Qualifier("assignServiceEntityManagerFactory") @Nonnull final LocalContainerEntityManagerFactoryBean assignServiceEntityManagerFactory
    ) {
        return new JpaTransactionManager(requireNonNull(assignServiceEntityManagerFactory.getObject()));
    }

}
