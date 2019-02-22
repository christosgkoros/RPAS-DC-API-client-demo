package org.cgoro.rpas.dc.demo.simulation.configuration;

import org.apache.camel.CamelContext;
import org.apache.camel.spring.boot.CamelContextConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CamelConfiguration {
    @Bean
    CamelContextConfiguration contextConfiguration() {
        return new CamelContextConfiguration() {

            public void beforeApplicationStart(CamelContext camelContext) {

            }

            @Override
            public void afterApplicationStart(CamelContext camelContext) {

            }

        };
    }
}
