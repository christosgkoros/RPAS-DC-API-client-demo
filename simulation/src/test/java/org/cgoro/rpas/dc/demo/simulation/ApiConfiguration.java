package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.api.ConfigApi;
import io.swagger.api.StatusApi;
import io.swagger.api.impl.ConfigApiServiceImpl;
import io.swagger.api.impl.StatusApiServiceImpl;
import org.apache.cxf.jaxrs.AbstractJAXRSFactoryBean;
import org.apache.cxf.jaxrs.client.JAXRSClientFactoryBean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ActiveProfiles;

@TestConfiguration
@ActiveProfiles("{test}")
public class ApiConfiguration {

    @Bean
    String apiToken() {
        return "";
    }

    @Bean
    ConfigApi configApi() {
        return new ConfigApiServiceImpl();
    }

    @Bean(value = "configEndpoint")
    public AbstractJAXRSFactoryBean configEndpoint() {
        return new JAXRSClientFactoryBean();
    }

    @Bean(value = "flightEndpoint")
    public AbstractJAXRSFactoryBean flightEndpoint() {
        return new JAXRSClientFactoryBean();
    }

    @Bean(value = "reportsEndpoint")
    public AbstractJAXRSFactoryBean reportsEndpoint() {
        return new JAXRSClientFactoryBean();
    }

    @Bean(value = "sensorsEndpoint")
    public AbstractJAXRSFactoryBean sensorsEndpoint() {
        return new JAXRSClientFactoryBean();
    }


    @Bean
    StatusApi statusApi() {
        return new StatusApiServiceImpl();
    }

    @Bean(value = "statusEndpoint")
    public AbstractJAXRSFactoryBean statusEndpoint() {
        return new JAXRSClientFactoryBean();
    }
}
