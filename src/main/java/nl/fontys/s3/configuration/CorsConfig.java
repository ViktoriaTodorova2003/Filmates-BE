package nl.fontys.s3.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                //.allowedOrigins("*");
                .allowedOrigins("http://localhost:5173") // Adjust the origin to match your React app's URL
                .allowedMethods("GET", "POST", "PUT", "DELETE");

    }
}