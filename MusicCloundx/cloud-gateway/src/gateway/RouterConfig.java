package gateway;

import gateway.rest.ServiceController;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
@ComponentScan({
    "gateway.rest"
})
public class RouterConfig {
    @Bean
    public RouterFunction<ServerResponse> routes(ServiceController serviceController) {
        return GatewayRouterFunctions.route()
                .GET("/services",serviceController::findClient)
                .build();
    }
}
