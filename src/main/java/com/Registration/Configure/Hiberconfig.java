package com.Registration.Configure;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;
@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = "com.Registration")
public class Hiberconfig {

    @Bean
    public DriverManagerDataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();

        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/RegistrationDB");
        ds.setUsername("root");
        ds.setPassword("Bihar@8581");

        return ds;
    }


    @Bean
    public Properties hibernateProperties() {
        Properties prop = new Properties();

        prop.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        prop.put("hibernate.show_sql", "true");
        prop.put("hibernate.hbm2ddl.auto", "update");

        return prop;
    }


    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean factory = new LocalSessionFactoryBean();

        factory.setDataSource(dataSource());
        factory.setPackagesToScan("com.Registration.Entity");
        factory.setAnnotatedClasses(com.Registration.Entity.User.class);
        factory.setHibernateProperties(hibernateProperties());

        return factory;
    }

    @Bean
    public HibernateTemplate hibernateTemplate(SessionFactory sessionFactory) {
        return new HibernateTemplate(sessionFactory);

    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        System.out.println("🔥 Hibernate Config Loaded");
        return new HibernateTransactionManager(sessionFactory);


    }


}