package se331.auctionback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.*;

@SpringBootApplication
public class AuctionBackApplication {
    public static void main(String[] args) { SpringApplication.run(AuctionBackApplication.class, args); }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        // dev: จะปลอดภัยกว่าให้เจาะจง 5174
                        .allowedOrigins("http://localhost:5174")
                        .allowedMethods("GET","POST","PUT","DELETE","OPTIONS")
                        .allowedHeaders("*")
                        .exposedHeaders("x-total-count");
            }
        };
    }

}
