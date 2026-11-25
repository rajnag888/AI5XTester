# Test Plan: Login Module

## 1. Test Plan ID and Title

- Test Plan ID: TP-LOGIN-02
- Title: Functional Test Plan for Login Module

## 2. Objective

The objective of this test plan is to confirm the login module behaves according to the approved requirements for the VWO application:

- Registered users can log in with valid credentials.
- Invalid credentials must not grant access.
- Email and password are mandatory.
- Successful login opens the authenticated dashboard.

## 3. In Scope and Out of Scope

### In Scope

- Login page behavior
- Valid login attempt using correct credentials
- Invalid login attempt using incorrect credentials
- Mandatory field validation for email and password
- Dashboard access after successful login

### Out of Scope

- Registration flow
- Password reset or forgot-password flow
- Password policy enforcement
- Session timeout behavior
- Role-based access beyond the approved requirements
- Any behavior not explicitly defined by the requirement set

> Requires clarification: Any behavior not specified in the approved requirements must be clarified before sign-off.

## 4. Test Approach

This will be a functional, requirement-based test plan using positive and negative scenarios. The test design is limited to the approved requirements and does not assume exact validation messages, password rules, or session timeout behavior.

## 5. Test Scenarios

| ID | Scenario | Type | Steps | Expected Result |
|---|---|---|---|---|
| TC-01 | Login with correct credentials | Positive | Open the login page, enter a valid registered email and correct password, then click Login | User is successfully authenticated and the authenticated dashboard is displayed |
| TC-02 | Login with incorrect credentials | Negative | Open the login page, enter a valid email with an incorrect password or an unregistered email, then click Login | Access is denied and the user is not granted access to the authenticated dashboard |

### Additional Review Checks (Recommended)

- Empty email and empty password should be rejected.
- Email with empty password should be rejected.
- Password with empty email should be rejected.
- Successful login should lead to the authenticated dashboard.

> Recommendation: These checks should be reviewed with stakeholders because the prompt limits the formal test case count to two but expects coverage of the broader login behavior.

## 6. Environment and Test Data

### Test Environment

- Application under test: https://app.vwo.com/
- Supported browser(s): Recommendation to use the project-supported browsers
- Test environment: Stable QA/test environment
- Network: Reliable connectivity for daily functional validation

### Test Data

| Data Type | Example |
|---|---|
| Valid registered email | valid.user@test.com |
| Valid password | correctPassword123 |
| Invalid email | invalid.user@test.com |
| Invalid password | wrongPassword123 |
| Empty email | "" |
| Empty password | "" |

> Recommendation: Use dedicated QA credentials instead of production user data where possible.

## 7. Entry and Exit Criteria

### Entry Criteria

- Login page is available and reachable.
- Test data is prepared.
- Application is stable for functional testing.
- Required login users are available.

### Exit Criteria

- Test cases are executed and results recorded.
- Positive and negative login outcomes are confirmed.
- Dashboard access after valid login is validated.
- Any defects are logged and triaged.

> Recommendation: Exit criteria should include stakeholder sign-off and defect review before final closure.

## 8. Deliverables

- Test plan document
- Test scenario table
- Test execution summary
- Defect log

## 9. Risks and Open Questions

### Risks

- Unclear validation messages may create inconsistent execution results.
- Missing requirements for session timeout may lead to confusion.
- Browser-specific differences could affect login behavior.

### Open Questions

- What are the expected error messages for invalid or empty input?
- What is the expected behavior after multiple failed attempts?
- What should happen when the user enters whitespace-only values in email or password?
- What is the session timeout behavior after login?

> Requires clarification: Any behavior not explicitly stated in the approved requirements should be clarified before final approval.

## 10. Recommendation Summary

The test plan above is based only on the approved requirements and deliberately avoids inventing unsupported rules. The following items are recommendations only:

- Confirm expected validation messages with stakeholders.
- Clarify behavior for blank and whitespace-only inputs.
- Define any lockout or throttle policy for repeated invalid attempts.
- Confirm dashboard verification after successful login in the target environment.
