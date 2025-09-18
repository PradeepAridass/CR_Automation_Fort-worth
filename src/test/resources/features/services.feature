@service
Feature: Service Listing and Navigation of Service details page

  Background: Launch the browser and hit the CR site
    Given Hit the Canyon Ranch staging URL

  Scenario: Landing on Service listing page
    When User hit the service listing of fort worth location
    And User lands on service listing page
    Then validate user can able to click all the pillar name

  Scenario: Select the service and navigate to service details page
    When User hit the service listing of fort worth location
    And User lands on service listing page
    When user select any service from any category
    And User navigate to service details page
@s1
  Scenario: Redirection to the service listing page from service details page
    When User hit the service listing of fort worth location
    And User lands on service listing page
    When user select any service from any category
    And User navigate to service details page
    When user clicks the category text and redirects to service listing page
    Then user select the service from any category
    And User navigate to service details page
    Then user select the duration and clicks Add to Cart CTA
#    Then validate the mini cart popup modal is displayed with success message
