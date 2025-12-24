package music.clients;

import document.api.IDocumentClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.web.client.RestClientBuilderConfigurer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import system.api.ISystemClient;

import java.text.MessageFormat;

@Configuration
@ComponentScan({
    "system.api",
    "document.api"
})
public class ClientsConfig {
    @Autowired
    private RestClientBuilderConfigurer configurer;
    @Value("${framework.system.serviceName}")
    private String systemServiceName;
    @Bean
    @Primary
    public RestClient.Builder getClientBuilder() {
        return configurer.configure(RestClient.builder().clone());
    }

    @Bean
    @LoadBalanced
    public RestClient.Builder getSystemClientBuilder() {
        String url= MessageFormat.format("lb://{0}",systemServiceName);
        return configurer.configure(RestClient.builder().clone().baseUrl(url));
    }

    @Bean
    public ISystemClient systemClient(){
        RestClient restClient = getSystemClientBuilder().build();
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        ISystemClient service = factory.createClient(ISystemClient.class);
        return service;
    }
    @Bean
    public IDocumentClient documentClient(){
        RestClient restClient = getSystemClientBuilder().build();
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        IDocumentClient service = factory.createClient(IDocumentClient.class);
        return service;
    }
}
