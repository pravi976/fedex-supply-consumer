package com.fedex.demo.supply.consumer.contracts;

import com.fedex.cdc.automation.annotations.ConsumerPactClient;
import com.fedex.cdc.automation.annotations.ConsumerPactInteraction;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.CreateShipmentRequestExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.CreateShipmentResponseExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.HoldRequestExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.QuoteRequestExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.QuoteResponseExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.ShipmentDetailsResponseExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.ShipmentSearchResponseExpectation;
import com.fedex.demo.supply.consumer.dto.SupplyChainExpectations.ShipmentStatusResponseExpectation;
import org.springframework.stereotype.Component;

@Component
@ConsumerPactClient(consumer = "fedex-supply-consumer", provider = "fedex-network-provider")
public class FedexNetworkProviderExpectations {
    @ConsumerPactInteraction(description = "consumer expects shipment details with timeline and customs documents", providerState = "shipment exists with multi-leg timeline and customs documents", method = "GET", path = "/api/supply/shipments/11111111-1111-1111-1111-111111111111", query = {"includeTimeline=true", "includeCustoms=true"}, responseBody = ShipmentDetailsResponseExpectation.class)
    public void fetchShipmentDetails() {}

    @ConsumerPactInteraction(description = "consumer expects enterprise shipment quote with surcharges", providerState = "pricing matrix exists for international priority lane", method = "POST", path = "/api/supply/shipments/quote", requestBody = QuoteRequestExpectation.class, responseBody = QuoteResponseExpectation.class)
    public void requestShipmentQuote() {}

    @ConsumerPactInteraction(description = "consumer expects shipment booking confirmation with documents", providerState = "shipment can be created for enterprise account", method = "POST", path = "/api/supply/shipments", responseStatus = 201, requestBody = CreateShipmentRequestExpectation.class, responseBody = CreateShipmentResponseExpectation.class)
    public void createShipmentBooking() {}

    @ConsumerPactInteraction(description = "consumer expects active shipment can be placed on hold", providerState = "active shipment can be placed on hold", method = "POST", path = "/api/supply/shipments/11111111-1111-1111-1111-111111111111/hold", requestBody = HoldRequestExpectation.class, responseBody = ShipmentStatusResponseExpectation.class)
    public void placeShipmentOnHold() {}

    @ConsumerPactInteraction(description = "consumer expects lane search returns paged shipment summaries", providerState = "shipments exist for lane and service search", method = "GET", path = "/api/supply/shipments/search", query = {"origin=MEM", "destination=LHR", "serviceType=INTERNATIONAL_PRIORITY", "page=0", "size=2"}, responseBody = ShipmentSearchResponseExpectation.class)
    public void searchShipmentsByLane() {}
}
