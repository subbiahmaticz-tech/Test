Feature: KYC Verification

Scenario: Successfully done a KYC verfication
 When a user launch individual verification page
 And a user enter the First and Last name
 And a user enter the DOB and Birth place
 And a user enter the personal identifier and code
 And a user enter the address
 And a user enter the Residence address
 And a user enter the financial information
 And a user accept the Trading condition
 Then user click the send form button.
 