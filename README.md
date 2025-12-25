# Spring MVC: Pure Java-Based Configuration (Zero-XML)

## Project Overview
This repository demonstrates a modern **Spring MVC 6.x** implementation using **100% Java Configuration**. By eliminating `web.xml` and other XML descriptors, this project showcases a type-safe, maintainable approach to building Java web applications compatible with **Jakarta EE 10+** and **Tomcat 10/11**.

---

## Technical Specifications & Concepts

### 1. Zero-XML Bootstrapping
The project replaces the traditional `web.xml` file with a Java class that implements the Servlet 3.0+ SPI (Service Provider Interface).

* **`AbstractAnnotationConfigDispatcherServletInitializer`**: A base class that simplifies the registration of the `DispatcherServlet`. It handles the creation of the Spring root context and the servlet context automatically.
* **Servlet Mapping**: By returning `"/"` in `getServletMappings()`, we designate the DispatcherServlet as the "Front Controller" for all incoming requests.



### 2. Java-Based MVC Configuration
* **`@Configuration`**: Marks the class as a source of bean definitions.
* **`@EnableWebMvc`**: Enables default Spring MVC configurations (e.g., interceptors, formatters, and path matching). It is the Java equivalent of `<mvc:annotation-driven />`.
* **`@ComponentScan`**: Instructs Spring to search for classes annotated with `@Controller`, `@Service`, or `@Component`.

### 3. View Resolution Logic
* **`InternalResourceViewResolver`**: This bean maps "logical" view names returned by controllers to physical JSP files.
    * **Prefix (`/WEB-INF/views/`)**: A security best practice. Files inside `WEB-INF` cannot be accessed directly by a browser URL; they must be served by the Controller.
    * **Suffix (`.jsp`)**: Appends the file extension to the view name.



---

## File & Class Reference

### `WebInitializer.java`
**Purpose:** Replaces `web.xml`.
* **`getServletConfigClasses()`**: Links the web-related configuration class (`MVCconfig.class`).
* **`getServletMappings()`**: Defines the URL pattern `/` to handle all traffic.

### `MVCconfig.java`
**Purpose:** Replaces `spring-servlet.xml`.
* Defines the `viewResolver` bean.
* Defines the base package for component scanning.

### `GreetController.java`
**Purpose:** The Request Handler.
* **`ModelAndView`**: A key Spring MVC class that holds both the model data (a Map) and the view information (String name).
* **`addObject(key, value)`**: Adds data to the model which will be accessible in the JSP via Expression Language (EL).
* **`setViewName("result")`**: Tells Spring to use `result.jsp`.

### `index.jsp` & `result.jsp`
**Purpose:** The Presentation Layer.
* **`isELIgnored="false"`**: This directive is critical in modern Jakarta EE environments to ensure `${result}` is processed by the server and not printed as a literal string.
* **JSTL**: The project includes JSTL (Jakarta Standard Tag Library) dependencies to support advanced logic in JSPs if needed.

---

## Execution Lifecycle

1.  **Web Container Startup**: Tomcat identifies the `WebInitializer` class.
2.  **Spring Context Initialization**: The `MVCconfig` class is scanned, and beans (like the ViewResolver) are created.
3.  **Client Request**: User hits the root URL and sees `index.jsp`.
4.  **Form Submission**: User clicks the button, sending a GET request to `/greet`.
5.  **DispatcherServlet**: Intercepts `/greet` and routes it to `GreetController.showView()`.
6.  **ModelAndView Return**: The controller returns the data and the view name "result".
7.  **Rendering**: The ViewResolver finds `/WEB-INF/views/result.jsp`, injects the data, and displays the final page.



---

## Dependencies (pom.xml)

* **`spring-webmvc`**: The core framework for web support.
* **`jakarta.servlet-api` (6.1.0)**: The modern API for Tomcat 10.1+.
* **`jakarta.servlet.jsp.jstl`**: Enables standard tags for JSPs in a Jakarta-compliant environment.
* **`glassfish.web`**: The implementation of JSTL needed to make tags work at runtime.

---

## Folder Structure
```text
controller-model-viewResolver-java-based-configuration/
├── src/main/java/com/spring/web/
│   ├── WebInitializer.java
│   ├── MVCconfig.java
│   └── GreetController.java
├── src/main/webapp/
│   ├── index.jsp
│   └── WEB-INF/views/
│       └── result.jsp
└── pom.xml