package stepdefinitions;

import ConstantVariables.Variables;
import DriverFactory.DriverFactory;
import io.cucumber.java.en.*;
import pages.CartPage;
import pages.ServiceListingPage;


public class CartStep {
    CartPage cart = new CartPage(DriverFactory.getDriver());
    ServiceListingPage service = new ServiceListingPage(DriverFactory.getDriver());


    @When("user navigate to cart page")
    public void user_navigate_to_cart_page() throws InterruptedException {
        cart.clickViewCart();
        Thread.sleep(2000);
    }

    @When("user close the popup window")
    public void user_close_the_popup_window(){
        cart.validatepopUp();
    }

    @When("user lands on cart page")
    public void user_lands_on_cart_page() throws InterruptedException {
        Thread.sleep(2000);
        cart.validateCart();
    }

    @Then("validate the count of the services in the cart")
    public void validate_the_count_of_the_services_in_the_cart() {
        System.out.println("Landing Cart page is success: "+ Variables.GREEN+cart.validateCart()+Variables.RESET);
    }

    @When("user navigates to cart page")
    public void user_navigates_to_cart_page() throws InterruptedException {
        cart.clickCartIcon();
        Thread.sleep(1000);
    }

    @When("user selects the available date")
    public void user_selects_the_available_date() throws InterruptedException {
        Thread.sleep(1000);
//        cart.selectDate("July 2025", 3);
        cart.selectDate(3);
        Thread.sleep(1500);
    }

    @Then("check the timeslots visible on the calendar section")
    public void check_the_timeslots_visible_on_the_calendar_section() throws InterruptedException {
        cart.validateTimeslot();
        Thread.sleep(1000);
    }

    @Then("user selects the available time slots")
    public void user_selects_the_available_time_slots() throws InterruptedException {
        cart.clickTimeslot("1");
        Thread.sleep(1500);
    }

    @When("user click the Continue Browsing CTA")
    public void user_click_the_continue_browsing_cta() throws InterruptedException {
        cart.clickBrowseCTA();
        Thread.sleep(2000);
    }

    @Then("user clicks the Continue to checkout CTA")
    public void user_clicks_the_continue_to_checkout_cta() throws InterruptedException {
        cart.clickCheckout();
        Thread.sleep(2000);
    }

    @Then("check the group timeslots visible on the calendar section")
    public void check_the_group_timeslots_visible_on_the_calendar_section() throws InterruptedException {
        cart.validateTimeslot();
        Thread.sleep(2000);
    }

    @Then("user selects the available group time slots")
    public void user_selects_the_available_group_time_slots() throws InterruptedException {
//        Thread.sleep(2000);
        cart.clickGroupTimeslot(1);
        Thread.sleep(1500);
    }

    @Then("user clicks Add more CTA")
    public void userClicksAddMoreCTA() throws InterruptedException {
        Thread.sleep(3000);
        cart.clickAddMore();

    }

    @When("user clicks cart icon")
    public void userClicksCartIcon() throws InterruptedException {
        cart.clickCartIcon();
    }

    @Then("user selects the any gender preference")
    public void userSelectsTheAnyGenderPreference() throws InterruptedException {
        service.selectGender("Female");
        Thread.sleep(1500);
    }

    @Then("user selects the confirm preference CTA")
    public void userSelectsTheConfirmPreferenceCTA() throws InterruptedException {
        service.clickConfirm();
        Thread.sleep(2000);
    }

    @And("user selects any service provider from any genders")
    public void userSelectsAnyServiceProviderFromAnyGenders() throws InterruptedException {
        service.selectGender("Male");
        Thread.sleep(2000);
        service.selectServiceProvider(1);
        Thread.sleep(2000);
    }

    @Then("user can click Edit CTA")
    public void userCanClickEditCTA() throws InterruptedException {
        Thread.sleep(2000);
        cart.clickEditCTA();
        Thread.sleep(1500);
    }

    @And("user can click Edit icon for the gender selected service")
    public void userCanClickEditIconForTheGenderSelectedService() throws InterruptedException {
        cart.clickPencilIcon();
        Thread.sleep(1500);

    }

    @Then("user redirects to cart page with success updated message")
    public void userRedirectsToCartPageWithSuccessUpdatedMessage() throws InterruptedException {
//        cart.validateUpdateMsg();
        System.out.println("Validate the updation: "+Variables.BLUE+cart.validateUpdateMsg()+Variables.RESET);
        Thread.sleep(2000);
    }

    @When("user checks the cart count after update the service")
    public void userChecksTheCartCountAfterUpdateTheService() {
        cart.cartCount();
    }

    @And("user can delete one of the added service from cart")
    public void userCanDeleteOneOfTheAddedServiceFromCart() throws InterruptedException {
        Thread.sleep(1000);
        cart.deleteService();
        Thread.sleep(1500);
    }

    @Then("user checks the cart count after delete the service")
    public void userChecksTheCartCountAfterDeleteTheService() {
        cart.cartCount();
    }

    @And("validate the selected service is deleted")
    public void validateTheSelectedServiceIsDeleted() throws InterruptedException {
        Thread.sleep(1000);
        cart.validateDeletedMsg();
    }

    @Then("user clicks the Add new guest CTA")
    public void userClicksTheAddNewGuestCTA() throws InterruptedException {
        cart.clickAddNewGuestCTA();
        Thread.sleep(2000);
    }

    @Then("validate the new guest cart")
    public void validateTheNewGuestCart() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("Created guest empty cart: " + Variables.BRIGHT_GREEN + cart.validateGuestEmptyCart() + Variables.RESET);
    }

    @And("click Add service CTA on the new guest")
    public void clickAddServiceCTAOnTheNewGuest() {
        cart.clickAddService();
    }

    @And("user selects the available date for two guests")
    public void userSelectsTheAvailableDateForTwoGuests() {
        cart.selectDate(2);
    }

    @Then("user click Edit option on any one of the guest")
    public void userClickEditOptionOnAnyOneOfTheGuest() {
        cart.clickEdit(2);
    }

    @And("user clicks pencil icon of editing guest")
    public void userClicksPencilIconOfEditingGuest() {
        cart.clickEditPencilIcon();
    }

    @And("user refresh the page")
    public void userRefreshThePage() throws InterruptedException {
        cart.refreshThePage();
    }

    @Then("validate the new guest cart for adding Multi guest")
    public void validateTheNewGuestCartForAddingMultiGuest() throws InterruptedException {
        cart.clickMoreNewGuest(2);
        Thread.sleep(2000);
    }

    @And("user clicks delete icon on the editing guest to delete service")
    public void userClicksDeleteIconOnTheEditingGuestToDeleteService() throws InterruptedException {
        cart.clickEdit(2);
        cart.clickEditDeleteIcon();
    }

    @And("validate the guest deleted message")
    public void validateTheGuestDeletedMessage() throws InterruptedException {
        cart.validateDeleteMessage();
        Thread.sleep(2000);
    }

    @Then("user validate the Continue to checkout CTA in the cart")
    public void userValidateTheContinueToCheckoutCTAInTheCart() {
        cart.validateCheckoutCTA();
    }
}
