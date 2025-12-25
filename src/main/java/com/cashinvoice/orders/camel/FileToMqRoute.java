package com.cashinvoice.orders.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

import com.cashinvoice.orders.entity.Order;

@Component
public class FileToMqRoute extends RouteBuilder {

	@Override
	public void configure() {

		onException(Exception.class).log("Error processing file: ${file:name} | Reason: ${exception.message}")
				.to("file:{{order.error.dir}}").handled(true);

		from("file:{{order.input.dir}}?noop=true&readLock=changed&readLockMinAge=1000").routeId("file-to-mq-route")

				.log("Processing file: ${file:name}")

				.unmarshal("orderJacksonDataFormat")

				.process(exchange -> {
					Order order = exchange.getIn().getBody(Order.class);

					if (order.getOrderId() == null || order.getCustomerId() == null || order.getAmount() <= 0) {
						throw new IllegalArgumentException("Order validation failed");
					}

					exchange.getIn().setHeader("orderId", order.getOrderId());
				})

				.log("Sending to MQ | OrderId=${header.orderId}")

				.marshal("orderJacksonDataFormat")

			    .to("activemq:queue:ORDER.CREATED.QUEUE")

				.log("Order successfully sent to MQ | OrderId=${header.orderId}");
	}

}
