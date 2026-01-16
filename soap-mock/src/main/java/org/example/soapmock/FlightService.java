package org.example.soapmock;

import jakarta.jws.WebParam;
import org.example.soapmock.model.Fault;
import org.example.soapmock.model.FlightRequest;
import org.example.soapmock.model.FlightResponse;

@jakarta.jws.WebService(targetNamespace = "http://soapmock.example.org/")
@org.springframework.stereotype.Service
public class FlightService {

    public FlightResponse checkFlight(@WebParam(name = "flightRequestData") FlightRequest request) throws Fault {
        if (request != null) {
            if ("FLY123".equals(request.getFlightNumber()) == false) {
                Fault fault = new Fault();
                fault.setCode(400);
                fault.setText("Flight not found");
                throw fault;
            }
        }
        FlightResponse response = new FlightResponse();
        response.setExists(true);
        response.setDetails("Flight Warsaw - New York, Hour: 14:00");
        return response;
    }
}