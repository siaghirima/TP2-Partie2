package com.example.esb_service.routes;

import com.example.esb_service.processors.ClientProcessor;
import com.example.esb_service.processors.OrderProcessor;
import com.example.esb_service.processors.ProductProcessor;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EsbRoutes extends RouteBuilder {

    private final ClientProcessor clientProcessor;
    private final ProductProcessor productProcessor;
    private final OrderProcessor orderProcessor;

    @Value("${services.client.url}")
    private String clientServiceUrl;

    @Value("${services.product.url}")
    private String productServiceUrl;

    @Value("${services.order.url}")
    private String orderServiceUrl;

    public EsbRoutes(
            ClientProcessor clientProcessor,
            ProductProcessor productProcessor,
            OrderProcessor orderProcessor) {
        this.clientProcessor = clientProcessor;
        this.productProcessor = productProcessor;
        this.orderProcessor = orderProcessor;
    }

    @Override
    public void configure() {
        onException(IllegalArgumentException.class)
                .handled(true)
                .setHeader(Exchange.HTTP_RESPONSE_CODE, constant(400))
                .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
                .setBody(simple("{\"error\":\"${exception.message}\"}"));

        from("platform-http:/api/clients?matchOnUriPrefix=true")
                .routeId("client-esb-route")
                .process(clientProcessor)
                .removeHeaders("CamelHttpUri")
                .removeHeaders("CamelHttpPath")
                .toD(clientServiceUrl + "${header.CamelHttpUri}?bridgeEndpoint=true&throwExceptionOnFailure=false");

        from("platform-http:/api/products?matchOnUriPrefix=true")
                .routeId("product-esb-route")
                .process(productProcessor)
                .removeHeaders("CamelHttpUri")
                .removeHeaders("CamelHttpPath")
                .toD(productServiceUrl + "${header.CamelHttpUri}?bridgeEndpoint=true&throwExceptionOnFailure=false");

        from("platform-http:/api/orders?matchOnUriPrefix=true")
                .routeId("order-esb-route")
                .process(orderProcessor)
                .removeHeaders("CamelHttpUri")
                .removeHeaders("CamelHttpPath")
                .toD(orderServiceUrl + "${header.CamelHttpUri}?bridgeEndpoint=true&throwExceptionOnFailure=false");
    }
}