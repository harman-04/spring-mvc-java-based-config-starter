package com.spring.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

/**
 * This class is the main Spring MVC configuration.
 * It tells Spring how to find controllers, views, and how to render responses.
 */
@Configuration              // Marks this class as a configuration class (like XML but in Java)
@EnableWebMvc               // Enables Spring MVC features (like @Controller, @RequestMapping)
@ComponentScan("com.spring.web") // Tells Spring to look for components (controllers, services) in this package
public class MVCconfig {

    /**
     * Bean definition for the ViewResolver.
     * A ViewResolver helps Spring decide which view (JSP file) to show when a controller returns a view name.
     */
    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();

        // Location of JSP files inside the project
        resolver.setPrefix("/WEB-INF/views/");

        // File extension of the view files
        resolver.setSuffix(".jsp");

        // Example: if a controller returns "home",
        // Spring will look for "/WEB-INF/views/home.jsp"
        return resolver;
    }
}