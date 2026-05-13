**Test Plan for Migrated Java Project**

**Unit Test Inventory:**

1. `ProjectApplication`:
	* `main` method: assert that application starts successfully
2. `AttendanceController`:
	* `buildSummary` method: assert that summary string is correctly formatted
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that email is sent successfully

**Automated Test Plan:**

1. Integration tests:
	* Test attendance API endpoints (e.g. `GET /api/attendance`, `POST /api/attendance`)
	* Test SOAP client integration
2. API checks:
	* Test attendance report generation
	* Test email sending functionality
3. Regression suite:
	* Test attendance report generation with different input parameters
	* Test email sending functionality with different input parameters

**Manual Test Cases:**

1. Top user flows:
	* Test attendance report generation
		+ Steps: Log in, navigate to attendance report page, select date range, generate report
		+ Expected result: Report is generated successfully
	* Test email sending functionality
		+ Steps: Log in, navigate to attendance report page, select date range, send email
		+ Expected result: Email is sent successfully
	* Test attendance API endpoints
		+ Steps: Log in, navigate to attendance API page, test GET and POST endpoints
		+ Expected result: API endpoints return correct data

**Version-Migration Focus:**

1. Tests likely to break due to dependency/runtime version changes:
	* Tests that use deprecated APIs or methods
	* Tests that rely on specific dependency versions
	* Tests that use outdated libraries or frameworks

**Test Data:**

1. Test data for attendance report generation:
	* Test data for email sending functionality:
		+ Test email address
		+ Test email subject
		+ Test email body
2. Test data for attendance API endpoints:
	* Test attendance data (e.g. employee ID, attendance date, attendance status)

**Test Environment:**

1. Test environment for automated tests:
	* Test environment for manual tests:
		+ Test database
		+ Test email server
		+ Test API endpoints

**Test Schedule:**

1. Test schedule for automated tests:
	* Test schedule for manual tests:
		+ Test schedule for top user flows:
			- Test attendance report generation
			- Test email sending functionality
			- Test attendance API endpoints

**Test Resources:**

1. Test resources for automated tests:
	* Test resources for manual tests:
		+ Test database
		+ Test email server
		+ Test API endpoints

**Test Deliverables:**

1. Test deliverables for automated tests:
	* Test deliverables for manual tests:
		+ Test report for top user flows
		+ Test report for attendance report generation
		+ Test report for email sending functionality
		+ Test report for attendance API endpoints