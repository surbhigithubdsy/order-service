package com.cashinvoice.orders.camel;

import org.apache.camel.component.jackson.JacksonDataFormat;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cashinvoice.orders.entity.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Configuration
public class CamelJacksonConfig {

    @Bean
    public JacksonDataFormat orderJacksonDataFormat() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        JacksonDataFormat format = new JacksonDataFormat(Order.class);
        format.setObjectMapper(mapper);
        return format;
    }
}
