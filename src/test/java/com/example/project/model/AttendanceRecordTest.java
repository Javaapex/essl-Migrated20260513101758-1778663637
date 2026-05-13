```java
package com.example.project.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class AttendanceRecordTest {

    @Test
    public void testGetSetUserId() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        String userId = "user123";
        attendanceRecord.setUserId(userId);
        assertEquals(userId, attendanceRecord.getUserId());
    }

    @Test
    public void testGetSetUserIdNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserId(null);
        assertNull(attendanceRecord.getUserId());
    }

    @Test
    public void testGetSetUserName() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        String userName = "John Doe";
        attendanceRecord.setUserName(userName);
        assertEquals(userName, attendanceRecord.getUserName());
    }

    @Test
    public void testGetSetUserNameNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setUserName(null);
        assertNull(attendanceRecord.getUserName());
    }

    @Test
    public void testGetSetDate() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertEquals(date, attendanceRecord.getDate());
    }

    @Test
    public void testGetSetDateNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setDate(null);
        assertNull(attendanceRecord.getDate());
    }

    @Test
    public void testGetSetInTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(inTime, attendanceRecord.getInTime());
    }

    @Test
    public void testGetSetInTimeNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(null);
        assertNull(attendanceRecord.getInTime());
    }

    @Test
    public void testGetSetOutTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(outTime, attendanceRecord.getOutTime());
    }

    @Test
    public void testGetSetOutTimeNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setOutTime(null);
        assertNull(attendanceRecord.getOutTime());
    }

    @Test
    public void testGetDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime inTime = LocalDateTime.of(2022, 1, 1, 8, 0);
        LocalDateTime outTime = LocalDateTime.of(2022, 1, 1, 14, 30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("6h 30m", attendanceRecord.getDuration());
    }

    @Test
    public void testGetDurationNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        attendanceRecord.setInTime(LocalDateTime.now());
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDuration() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime inTime = LocalDateTime.of(2022, 1, 1, 8, 0);
        LocalDateTime outTime = LocalDateTime.of(2022, 1, 1, 14, 30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertNotNull(attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDurationSameTime() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime inTime = LocalDateTime.of(2022, 1, 1, 8, 0);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(inTime);
        assertNotNull(attendanceRecord.getDuration());
        assertEquals("0h 0m", attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDurationInTimeNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime outTime = LocalDateTime.of(2022, 1, 1, 14, 30);
        attendanceRecord.setOutTime(outTime);
        assertNull(attendanceRecord.getDuration());
    }

    @Test
    public void testUpdateDurationOutTimeNull() {
        AttendanceRecord attendanceRecord = new AttendanceRecord();
        LocalDateTime inTime = LocalDateTime.of(2022, 1, 1, 8, 0);
        attendanceRecord.setInTime(inTime);
        assertNull(attendanceRecord.getDuration());
    }
}
```