package gateway.rest;

import commons.mvc.WebResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ServiceController {
    @Autowired
    private DiscoveryClient discoveryClient;
    public ServerResponse findClient(ServerRequest serverRequest) {
        Map<String, List<ServiceInstance>> serviceMap = new HashMap<>();
        List<String> services = discoveryClient.getServices();
        services.forEach(service -> {
            List<ServiceInstance> instances = this.discoveryClient.getInstances(service);
            serviceMap.put(service, instances);
        });
        WebResult body = WebResult.createSuccessWebResult(serviceMap);
        return ServerResponse.ok().contentType(MediaType.APPLICATION_JSON).body(body);
    }
}
