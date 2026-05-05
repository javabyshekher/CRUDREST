package in.ashokit.app.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@OpenAPIDefinition(
        info = @Info(
                title = "Employee REST API endpoints",
                version = "1.1",
                description = "API for employee management",
                license = @License(name = "AshokIT", url="http://www.ashokit.in")
        )
)
public class ApiConfig {
}
