package com.davidepinna.marketops.config;
import io.swagger.v3.oas.models.*;import io.swagger.v3.oas.models.info.Info;import org.springframework.context.annotation.*;
@Configuration public class OpenApiConfig{@Bean OpenAPI openAPI(){return new OpenAPI().info(new Info().title("MarketOps API").version("1.0.0").description("Supermarket sales and inventory"));}
}
