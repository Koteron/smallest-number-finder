package koteron.number_finder.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Find Nth smallest number")
                        .version("1.0.0")
                        .description("Simple one method controller for finding " +
                                "Nth smallest numbers in a given Excel file")
                );
    }
}

