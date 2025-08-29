package dev.bruenker.assignservice.adapters.driving.teslamate.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.annotation.Nonnull;

import javax.sql.DataSource;

import static java.util.Objects.requireNonNull;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "dev.bruenker.assignservice.adapters.driving.teslamate.repository",
        entityManagerFactoryRef = "teslamateEntityManagerFactory",
        transactionManagerRef = "teslamateTransactionManager"
)
public class TeslamateJpaConfiguration {

    @Bean
    public LocalContainerEntityManagerFactoryBean teslamateEntityManagerFactory(
            @Qualifier("teslamateDataSource") @Nonnull final DataSource dataSource
    ) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan("dev.bruenker.assignservice.adapters.driving.teslamate");

        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setGenerateDdl(false);
        em.setJpaVendorAdapter(vendorAdapter);

        return em;
    }

    @Bean
    public PlatformTransactionManager teslamateTransactionManager(
            @Qualifier("teslamateEntityManagerFactory") @Nonnull final LocalContainerEntityManagerFactoryBean teslamateEntityManagerFactory
    ) {
        return new JpaTransactionManager(requireNonNull(teslamateEntityManagerFactory.getObject()));
    }

}
