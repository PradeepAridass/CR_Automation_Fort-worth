@checkout
Feature: Validate the checkout page

  Background: Launch the browser and hit the CR site
    Given Hit the Canyon Ranch staging URL
    When User hit the service listing of fort worth location
    And User lands on service listing page

   Scenario Outline: Hit the checkout url and logged In
      When user navigates to cart page
#      Then user hits the checkout url and redirect back to cart page
      And user click the Continue Browsing CTA
      When user select the service from Body Treatment category
      And User navigate to service details page
      Then user select the duration and clicks Add to Cart CTA
#      And user close the popup window
      When user navigates to cart page
      And user selects the available date
      Then check the timeslots visible on the calendar section
      Then user selects the available time slots
      Then user clicks the Continue to checkout CTA
      Then user lands on signup checkout page
      And user toggle to the login page
      Then user enter the registered number "<mobileno>"
      And user clicks get verify code CTA
      And user enter the code "<vcode>"
      Then user clicks the Proceed to checkout CTA
      Then user lands on checkout page
    Examples:
      |mobileno | vcode|
      |+211111111   |111111|
  @Test
  Scenario Outline: Navigate to checkout page and book the Appointment with single service
    When user select the service from Body Treatment category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    When user navigate to cart page
    Then validate the count of the services in the cart
    And user selects the available date
    Then check the timeslots visible on the calendar section
    Then user selects the available time slots
    Then user clicks the Continue to checkout CTA
    Then user lands on signup checkout page
    And user toggle to the login page
    Then user enter the registered number "<mobileno>"
    And user clicks get verify code CTA
    And user enter the code "<vcode>"
    Then user clicks the Proceed to checkout CTA
    Then user lands on checkout page
    And user checks the payment card added
    Then user clicks book CTA
    Then user navigates to confirmation page
    And user validate the confirmation number generated
    Examples:
      | mobileno    | vcode  |
      | +2111111114 | 111114 |

  Scenario Outline: Navigate to checkout page and book the Appointment with multi service
    When user select any service from any category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    When user navigates to cart page
    Then user clicks Add more CTA
    When user select the service from Body Treatment category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    And user navigates to cart page
    Then validate the count of the services in the cart
    And user selects the available date
    Then check the group timeslots visible on the calendar section
    Then user selects the available group time slots
    Then user clicks the Continue to checkout CTA
    Then user lands on signup checkout page
    And user toggle to the login page
    Then user enter the registered number "<mobileno>"
    And user clicks get verify code CTA
    And user enter the code "<vcode>"
    Then user clicks the Proceed to checkout CTA
    Then user lands on checkout page
    And user checks the payment card added
    Then user clicks book CTA
    Then user navigates to confirmation page
    And user validate the confirmation number generated
    Examples:
      | mobileno    | vcode  |
      | +2111111114 | 111114 |

  Scenario Outline: Edit the date and time slot from checkout page
    When user select any service from any category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    When user navigates to cart page
    Then user clicks Add more CTA
    When user select the service from Body Treatment category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    And user navigates to cart page
    Then validate the count of the services in the cart
    And user selects the available date
    Then check the group timeslots visible on the calendar section
    Then user selects the available group time slots
    Then user clicks the Continue to checkout CTA
    Then user lands on signup checkout page
    And user toggle to the login page
    Then user enter the registered number "<mobileno>"
    And user clicks get verify code CTA
    And user enter the code "<vcode>"
    Then user clicks the Proceed to checkout CTA
    Then user lands on checkout page
    And user checks the payment card added
    And user can edit the date and time slot
    And user change the available date
    And user selects the available timeslots
    Then user clicks book CTA
    Then user navigates to confirmation page
    And user validate the confirmation number generated
    Examples:
      | mobileno    | vcode  |
      | +2111111114 | 111114 |