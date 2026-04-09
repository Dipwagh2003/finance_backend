package com.example.finance_backe;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Finance Backend API",
                version = "v1",
                description = "Swagger API documentation for the finance backend"
        )
)
public class FinanceBackeApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceBackeApplication.class, args);
	}

}
