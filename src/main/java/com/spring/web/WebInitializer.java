package com.spring.web;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * This class replaces the traditional web.xml file.
 * It tells Spring how to start the web application.
 * AbstractAnnotationConfigDispatcherServletInitializer is a helper class
 * that automatically sets up the DispatcherServlet (the front controller in Spring MVC).
 */
public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    /**
     * Root configuration classes.
     * These are usually for backend services like database, security, etc.
     * Returning null means we don’t have any root-level configuration here.
     */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    /**
     * Servlet configuration classes.
     * In our case, we point to MVCconfig.class (defined separately).
     */

    /**
     * Servlet configuration classes.
     * This is where we tell Spring which configuration class to use for MVC setup.
     * This is where we tell Spring which configuration class to use for MVC setup.
     * Notice the return type: Class<?>[]
     * - Class<?> means "a Class object of any type" (the ? is a wildcard).
     * - Class<?>[] means "an array of Class objects of any type".
     * Here we tell Spring which configuration class to use for MVC setup.
     * In our case, we point to MVCconfig.class (defined separately).
     */

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { MVCconfig.class };
    }

    /**
     * Servlet mappings.
     * This defines which URL patterns are handled by the DispatcherServlet.
     * "/" means all requests coming to the application will be handled by Spring MVC.
     */
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
}