```java
package com.example.project.soap;

import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
public class SoapClientTest {

    private static final String SOAP_URL = "http://192.168.0.100:90/iclock/WebAPIService.asmx";
    private static final String SOAP_ACTION = "http://tempuri.org/GetTransactionsLog";
    private static final String USERNAME = "dummy";
    private static final String PASSWORD = "Dummy@123";
    private static final String SERIAL_NUMBER = "JJA1251900136";

    @Test
    public void testCallSoapValidDates() throws Exception {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        response.writeTo(System.out);
        System.out.println("\n==========================\n");
        String soapResponse = outContent.toString();
        Assertions.assertTrue(soapResponse.contains("GetTransactionsLogResponse"));
    }

    @Test
    public void testCallSoapNullFromDate() {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapEmptyFromDate() {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(IllegalArgumentException.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapValidDatesWithMock() throws Exception {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Mock SOAPConnectionFactory
        SOAPConnectionFactory soapConnectionFactory = Mockito.mock(SOAPConnectionFactory.class);
        when(soapConnectionFactory.newInstance()).thenReturn(Mockito.mock(SOAPConnection.class));

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        response.writeTo(System.out);
        System.out.println("\n==========================\n");
        String soapResponse = outContent.toString();
        Assertions.assertTrue(soapResponse.contains("GetTransactionsLogResponse"));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage message = soapClient.buildRequest(fromDate, toDate);

        // Assert
        SOAPBody body = message.getSOAPPart().getEnvelope().getBody();
        SOAPElement method = body.getChildElements().next();
        Assertions.assertEquals("GetTransactionsLog", method.getLocalName());
        Assertions.assertEquals("tem", method.getNamespaceURI());
        Assertions.assertEquals("2022-01-01 00:00:00", method.getChildElements().next().getTextContent());
        Assertions.assertEquals("2022-01-31 23:59:59", method.getChildElements().next().getTextContent());
        Assertions.assertEquals(SERIAL_NUMBER, method.getChildElements().next().getTextContent());
        Assertions.assertEquals(USERNAME, method.getChildElements().next().getTextContent());
        Assertions.assertEquals(PASSWORD, method.getChildElements().next().getTextContent());
        Assertions.assertEquals("", method.getChildElements().next().getTextContent());
    }

    @Test
    public void testBuildRequestNullFromDate() {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(NullPointerException.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestEmptyFromDate() {
        // Arrange
        SoapClient soapClient = new SoapClient();
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(IllegalArgumentException.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}
```