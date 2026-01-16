package org.example.policyservice.adapter;

import org.example.policyservice.model.FlightRequest;
import org.example.policyservice.model.FlightResponse;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.SoapFaultClientException;

public class FlightClient extends WebServiceGatewaySupport {

    public boolean checkFlight(String flightNumber) {

        FlightRequest request = new FlightRequest();
        request.setFlightNumber(flightNumber);

        System.out.println("Sending request to SOAP (Bottom-Up): " + flightNumber);

        try {
            FlightResponse response = (FlightResponse) getWebServiceTemplate()
                    .marshalSendAndReceive(request);

            return response.isExists();

        } catch (SoapFaultClientException e) {

            System.out.println("Otrzymano Fault: " + e.getFaultStringOrReason());
            return false;
        }
    }
}