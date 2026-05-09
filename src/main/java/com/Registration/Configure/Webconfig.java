package com.Registration.Configure;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.Registration")
public class Webconfig {

    @Bean
    public InternalResourceViewResolver viewResolver(){

        InternalResourceViewResolver view = new InternalResourceViewResolver();

        view.setPrefix("/WEB-INF/Views/"); // kon sa folder ko return krna hai uska name
        view.setSuffix(".jsp");

        return view;
    }
}
