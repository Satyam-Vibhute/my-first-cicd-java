package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return """
               <html>
                 <body style="font-family: Arial, sans-serif; text-align: center; margin-top: 80px;">
                   <h1>Hello! My Java CI/CD App is Live</h1>
                   <p>Version: 4.0</p>
                 </body>
               </html>
               """;
    }
}
