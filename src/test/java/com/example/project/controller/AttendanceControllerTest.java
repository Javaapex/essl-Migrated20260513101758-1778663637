```java
package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    void setup() {
        attendanceController = new AttendanceController(attendanceService, soapClient, emailService, weeklyReportService, reportLogService);
    }

    @Test
    void testBuildSummary() {
        String result = attendanceController.buildSummary(1, "Manual");
        assertEquals("1 Employee (Manual)", result);

        result = attendanceController.buildSummary(2, "Manual");
        assertEquals("2 Employees (Manual)", result);

        result = attendanceController.buildSummary(1, "Cron");
        assertEquals("1 Employee", result);
    }

    @Test
    void testFetchAttendance() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(Collections.emptyList());
        when(attendanceService.processSoapData(any())).thenReturn(Collections.emptyList());

        List<AttendanceRecord> result = attendanceController.fetchAttendance("2022-01-01");
        assertEquals(Collections.emptyList(), result);

        verify(soapClient, times(1)).callSoap("2022-01-01", "2022-01-01");
        verify(SoapParser.parse(any()), times(1));
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    void testFetchAttendanceNullDate() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(Collections.emptyList());
        when(attendanceService.processSoapData(any())).thenReturn(Collections.emptyList());

        List<AttendanceRecord> result = attendanceController.fetchAttendance(null);
        assertEquals(Collections.emptyList(), result);

        verify(soapClient, times(1)).callSoap(LocalDate.now().toString(), LocalDate.now().toString());
        verify(SoapParser.parse(any()), times(1));
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    void testGetAttendanceDaily() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(Collections.emptyList());
        when(attendanceService.processSoapData(any())).thenReturn(Collections.emptyList());

        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance("2022-01-01", "daily");
        assertEquals(HttpStatus.OK, result.getStatusCode());

        verify(soapClient, times(1)).callSoap("2022-01-01", "2022-01-01");
        verify(SoapParser.parse(any()), times(1));
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    void testGetAttendanceWeekly() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(Collections.emptyList());
        when(attendanceService.processSoapData(any())).thenReturn(Collections.emptyList());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.of(2022, 1, 3));

        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance("2022-01-01", "weekly");
        assertEquals(HttpStatus.OK, result.getStatusCode());

        verify(soapClient, times(7)).callSoap(any(), any());
        verify(SoapParser.parse(any()), times(7));
        verify(attendanceService, times(7)).processSoapData(any());
    }

    @Test
    void testGetAttendanceInvalidDate() {
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance("invalid-date", "daily");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, result.getStatusCode());
    }

    @Test
    void testSendEmail() {
        AttendanceController.EmailRequest request = new AttendanceController.EmailRequest();
        request.to = Collections.singletonList("test@example.com");
        request.subject = "Test Email";
        request.htmlBody = "<html><body>Hello World!</body></html>";

        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(request);
        assertEquals(HttpStatus.OK, result.getStatusCode());

        verify(emailService, times(1)).sendHtmlEmail(any(), any(), any(), any(), any());
    }

    @Test
    void testSendEmailInvalidRequest() {
        AttendanceController.EmailRequest request = new AttendanceController.EmailRequest();
        request.to = Collections.emptyList();

        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(request);
        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
    }

    @Test
    void testGetHistory() {
        when(reportLogService.findAll()).thenReturn(Collections.emptyList());

        ResponseEntity<List<AttendanceController.HistoryEntry>> result = attendanceController.getHistory();
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(Collections.emptyList(), result.getBody());

        verify(reportLogService, times(1)).findAll();
    }

    @Test
    void testGetHistoryWithLogs() {
        AttendanceReportLog log = new AttendanceReportLog();
        log.setReportDate(LocalDate.of(2022, 1, 1));
        log.setType("daily");
        log.setSummary("Test Summary");
        log.setStatus("success");

        when(reportLogService.findAll()).thenReturn(Collections.singletonList(log));

        ResponseEntity<List<AttendanceController.HistoryEntry>> result = attendanceController.getHistory();
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(1, result.getBody().size());
        assertEquals("2022-01-01", result.getBody().get(0).date);
        assertEquals("daily", result.getBody().get(0).type);
        assertEquals("Test Summary", result.getBody().get(0).summary);
        assertEquals("success", result.getBody().get(0).status);

        verify(reportLogService, times(1)).findAll();
    }
}
```