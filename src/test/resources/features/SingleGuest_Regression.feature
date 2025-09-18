@Regression
Feature: Regression flow on Online booking

  Background: Launch the browser and hit the CR site
    Given Hit the Canyon Ranch staging URL
    When User hit the service listing of fort worth location
    And User lands on service listing page

  Scenario Outline: Book the appointment with single service
    When User hit the service listing of fort worth location
    And User lands on service listing page
    When user select any service from any category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    When user navigates to cart page
    And user lands on cart page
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
      |mobileno | vcode|
      |+2111111114   |111114|

  Scenario Outline: Book the appointment with multi service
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

  Scenario Outline: Book the appointment with multi service with Service provider
    When user select the service from one category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    Then user selects the any gender preference
    Then user selects the confirm preference CTA
    When user navigate to cart page
    Then user clicks Add more CTA
    When user select the service from another category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    And user selects any service provider from any genders
    Then user selects the confirm preference CTA
    When user navigate to cart page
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

  Scenario Outline: Add multi services and do editing, updating and deletion functionality
    When user select the service from Body Treatment category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    When user navigate to cart page
    Then user clicks Add more CTA
    When user select the one category from any pillar
    Then user select the service from selected category
    Then user select the duration and clicks Add to Cart CTA
    Then user selects the any gender preference
    Then user selects the confirm preference CTA
    When user navigate to cart page
    Then user clicks Add more CTA
    When user select the service from another category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
    And user selects any service provider from any genders
    Then user selects the confirm preference CTA
    When user navigate to cart page
    Then user can click Edit CTA
    And user can click Edit icon for the gender selected service
    And user redirect to service details page with Save changes CTA
    And user clicks the Save changes CTA
    Then user change the gender preference
    Then user selects the confirm preference CTA
    Then user redirects to cart page with success updated message
    When user checks the cart count after update the service
    Then user can click Edit CTA
    And user can delete one of the added service from cart
    And validate the selected service is deleted
    Then user checks the cart count after delete the service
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
      |mobileno|vcode|
      |2111111114|111114|

  Scenario Outline: Add same service to the cart twice and book the service
    When user select the one category from any pillar
    Then user select the service from selected category
    Then user select the duration and clicks Add to Cart CTA
    Then user selects the any gender preference
    Then user selects the confirm preference CTA
    When user navigate to cart page
    Then user clicks Add more CTA
    When user select the one category from any pillar
    Then user select the service from selected category
    Then user select the duration and clicks Add to Cart CTA
    Then user selects the any gender preference
    Then user selects the confirm preference CTA
    When user navigate to cart page
    Then user checks the cart count after delete the service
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
    And validate the booking failure
    Examples:
      |mobileno|vcode|
      |2111111119|111119|