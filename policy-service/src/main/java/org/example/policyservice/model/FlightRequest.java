package org.example.policyservice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestData" })
@XmlRootElement(name = "checkFlight", namespace = "http://soapmock.example.org/")
public class FlightRequest {

    @XmlElement(name = "flightRequestData")
    protected FlightRequestArgs requestData;

    public FlightRequest() {
        this.requestData = new FlightRequestArgs();
    }

    public void setFlightNumber(String flightNumber) {
        this.requestData.flightNumber = flightNumber;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "flightRequest", namespace = "http://soapmock.example.org/")
    public static class FlightRequestArgs {
        protected String flightNumber;
    }
}
