package com.fedex.demo.supply.consumer.dto;

import com.fedex.cdc.automation.annotations.PactExample;
import com.fedex.cdc.automation.annotations.PactSecret;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class SupplyChainExpectations {
    private SupplyChainExpectations() {
    }

    public record AddressExpectation(
            @PactExample("3620 Hacks Cross Rd") String line1,
            @PactExample("Memphis") String city,
            @PactExample("TN") String state,
            @PactExample("38125") String postalCode,
            @PactExample("US") String country) {
    }

    public record PartyExpectation(
            @PactExample("Global Pharma Inc") String name,
            @PactSecret String accountNumber,
            @PactExample("Asha Nair") String contactName,
            AddressExpectation address) {
    }

    public record PackageLineExpectation(
            @PactExample("PKG-1001") String packageId,
            @PactExample("22.5") double weightKg,
            @PactExample("80") int lengthCm,
            @PactExample("40") int widthCm,
            @PactExample("35") int heightCm,
            @PactExample("12500") double declaredValueUsd,
            @PactExample("false") boolean hazardous) {
    }

    public record TimelineEventExpectation(
            @PactExample("PICKED_UP") String eventCode,
            @PactExample("Shipment picked up from origin") String eventDescription,
            @PactExample("MEMHUB") String facilityCode,
            Instant occurredAt,
            @PactExample("COMPLETED") String status) {
    }

    public record CustomsDocumentExpectation(
            @PactExample("COMMERCIAL_INVOICE") String documentType,
            @PactExample("INV-778899") String documentNumber,
            @PactExample("US") String issuerCountry,
            LocalDate issuedAt,
            Map<String, String> metadata) {
    }

    public record ShipmentDetailsResponseExpectation(
            @PactExample("11111111-1111-1111-1111-111111111111") UUID shipmentId,
            @PactExample("776655443322") String trackingNumber,
            @PactExample("INTERNATIONAL_PRIORITY") String serviceType,
            @PactExample("MEM") String origin,
            @PactExample("LHR") String destination,
            @PactExample("IN_TRANSIT") String status,
            PartyExpectation shipper,
            PartyExpectation recipient,
            List<PackageLineExpectation> packages,
            List<TimelineEventExpectation> timeline,
            List<CustomsDocumentExpectation> customsDocuments,
            Map<String, String> attributes,
            Instant estimatedDeliveryAt) {
    }

    public record QuoteRequestExpectation(
            @PactExample("MEM") String origin,
            @PactExample("LHR") String destination,
            @PactExample("INTERNATIONAL_PRIORITY") String serviceType,
            @PactExample("4") int pieces,
            @PactExample("91.0") double totalWeightKg,
            @PactExample("50000") double declaredValueUsd,
            LocalDate pickupDate,
            Map<String, Integer> dimensionsCm) {
    }

    public record QuoteResponseExpectation(
            @PactExample("Q-445566") String quoteId,
            @PactExample("2849.75") double estimatedPriceUsd,
            @PactExample("USD") String currency,
            LocalDate commitDate,
            Map<String, Double> surcharges,
            List<String> warnings) {
    }

    public record CreateShipmentRequestExpectation(
            @PactExample("776655443322") String trackingNumber,
            @PactExample("INTERNATIONAL_PRIORITY") String serviceType,
            LocalDate shipDate,
            PartyExpectation shipper,
            PartyExpectation recipient,
            List<PackageLineExpectation> packages,
            List<String> specialServices,
            Map<String, String> references) {
    }

    public record CreateShipmentResponseExpectation(
            @PactExample("11111111-1111-1111-1111-111111111111") UUID shipmentId,
            @PactExample("776655443322") String trackingNumber,
            @PactExample("BOOKED") String status,
            Instant createdAt,
            Map<String, String> documents) {
    }

    public record HoldRequestExpectation(
            @PactExample("CUSTOMS_REVIEW") String reason,
            @PactExample("supply-control-tower") String requestedBy,
            Instant holdUntil) {
    }

    public record ShipmentStatusResponseExpectation(
            @PactExample("11111111-1111-1111-1111-111111111111") UUID shipmentId,
            @PactExample("776655443322") String trackingNumber,
            @PactExample("ON_HOLD") String status,
            Instant lastUpdated,
            @PactExample("LHR-IMPORT") String currentFacility,
            List<String> flags) {
    }

    public record SearchResultItemExpectation(
            @PactExample("11111111-1111-1111-1111-111111111111") UUID shipmentId,
            @PactExample("776655443322") String trackingNumber,
            @PactExample("MEM") String origin,
            @PactExample("LHR") String destination,
            @PactExample("INTERNATIONAL_PRIORITY") String serviceType,
            @PactExample("IN_TRANSIT") String status,
            Instant lastUpdated) {
    }

    public record ShipmentSearchResponseExpectation(
            @PactExample("2") int total,
            @PactExample("0") int page,
            @PactExample("2") int size,
            List<SearchResultItemExpectation> results) {
    }
}
