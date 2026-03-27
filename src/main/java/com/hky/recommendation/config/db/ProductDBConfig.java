package com.hky.recommendation.config.db;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.hky.recommendation.product.repository",
        entityManagerFactoryRef = "productEntityManager",
        transactionManagerRef = "productTransactionManager"
)
public class ProductDBConfig {


    @ConfigurationProperties("spring.datasource.product")
    @Bean
    public DataSourceProperties productDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource productDataSource() {
        return productDataSourceProperties()
                .initializeDataSourceBuilder()
                .build();
    }


    @Bean
    public LocalContainerEntityManagerFactoryBean productEntityManager(
            @Qualifier("productDataSource") DataSource dataSource) {

        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPackagesToScan("com.hky.recommendation.entity");
        factory.setPersistenceUnitName("productPU");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        return factory;
    }




    @Bean
    public PlatformTransactionManager productTransactionManager(
            @Qualifier("productEntityManager")
            EntityManagerFactory emf) {

        return new JpaTransactionManager(emf);
    }

}