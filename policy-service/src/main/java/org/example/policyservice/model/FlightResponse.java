package org.example.policyservice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "checkFlightResponse", namespace = "http://soapmock.example.org/")
public class FlightResponse {

    @XmlElement(name = "return")
    protected FlightResponseReturn response;

    public boolean isExists() {
        return response != null && response.exists;
    }

    public String getDetails() {
        return response != null ? response.details : null;
    }

    public void setReturn(FlightResponseReturn response) {
        this.response = response;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class FlightResponseReturn {
        protected boolean exists;
        protected String details;

        public boolean isExists() {
            return exists;
        }

        public void setExists(boolean exists) {
            this.exists = exists;
        }

        public String getDetails() {
            return details;
        }

        public void setDetails(String details) {
            this.details = details;
        }
    }
}
