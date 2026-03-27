package com.hky.recommendation.config.db;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;


@Configuration
@EnableJpaRepositories(
        basePackages = "com.hky.recommendation.UserInteraction.repository",
        entityManagerFactoryRef = "interactionEntityManager",
        transactionManagerRef = "interactionTransactionManager"
)
public class UserInteractionDBConfig {


    @ConfigurationProperties("spring.datasource.interaction")
    @Bean
    public DataSourceProperties interactionDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource interactionDataSource() {
        return interactionDataSourceProperties()
                .initializeDataSourceBuilder()
                .build();
    }

    @Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean interactionEntityManager() {

        LocalContainerEntityManagerFactoryBean factory =
                new LocalContainerEntityManagerFactoryBean();


        factory.setDataSource(interactionDataSource());
        factory.setPackagesToScan("com.hky.recommendation.entity");

        HibernateJpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
        factory.setJpaVendorAdapter(adapter);

        return factory;
    }

    @Bean
    @Primary
    public PlatformTransactionManager interactionTransactionManager(
            @Qualifier("interactionEntityManager")
            EntityManagerFactory emf) {

        return new JpaTransactionManager(emf);
    }

}