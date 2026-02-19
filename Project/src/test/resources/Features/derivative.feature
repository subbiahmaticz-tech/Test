Feature: Derivative trading

Scenario: Successfully placed a order
 When a user launch the login page
 And a user redirect to the derivative trading page
 And a user select the pair to trade
 And a user enter the quantity in the field
 And a user select the take profit option
 And a user select the stop loss option
 Then a user click the Buy button