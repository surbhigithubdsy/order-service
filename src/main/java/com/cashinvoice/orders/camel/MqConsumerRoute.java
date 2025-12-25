package com.cashinvoice.orders.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

import com.cashinvoice.orders.entity.Order;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class MqConsumerRoute extends RouteBuilder {

	@Override
	public void configure() {

		from("activemq:queue:ORDER.CREATED.QUEUE").routeId("mq-consumer-route").unmarshal("orderJacksonDataFormat")
				.process(exchange -> {
					Order order = exchange.getIn().getBody(Order.class);

					log.info("Order processed | OrderId={} | CustomerId={} | Amount={}", order.getOrderId(),
							order.getCustomerId(), order.getAmount());
				});
	}
}
