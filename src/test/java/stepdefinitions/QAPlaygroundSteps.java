package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.QAPlaygroundPage;

import java.util.List;

import static org.junit.Assert.*;

public class QAPlaygroundSteps {

    private final QAPlaygroundPage page = new QAPlaygroundPage(Hooks.driver);

    // ---------------------------------------------------------------------
    // Background
    // ---------------------------------------------------------------------
    @Given("the QA Playground page is open")
    public void theQaPlaygroundPageIsOpen() {
        assertTrue(Hooks.driver.getTitle().contains("QA Playground"));
    }

    // ---------------------------------------------------------------------
    // Registration form
    // ---------------------------------------------------------------------
    @When("I enter {string} as the username")
    public void iEnterAsTheUsername(String value) {
        page.enterUsername(value);
    }

    @And("I enter {string} as the password")
    public void iEnterAsThePassword(String value) {
        page.enterPassword(value);
    }

    @And("I enter {string} as the email")
    public void iEnterAsTheEmail(String value) {
        page.enterEmail(value);
    }

    @And("I select {string} from the country dropdown")
    public void iSelectFromTheCountryDropdown(String country) {
        page.selectCountryByVisibleText(country);
    }

    @And("I check the \"agree to terms\" checkbox")
    public void iCheckTheAgreeToTermsCheckbox() {
        page.checkAgreeToTerms();
    }

    @And("I select {string} as the gender")
    public void iSelectAsTheGender(String gender) {
        page.selectGender(gender);
    }

    @And("I set the date of birth to {string}")
    public void iSetTheDateOfBirthTo(String isoDate) {
        page.setDateOfBirth(isoDate);
    }

    @And("I submit the form")
    public void iSubmitTheForm() {
        page.clickSubmit();
    }

    @Then("the collected form output should contain {string}")
    public void theCollectedFormOutputShouldContain(String expectedSubstring) {
        assertTrue(
                "Expected form output to contain: " + expectedSubstring,
                page.getFormOutputJson().contains(expectedSubstring)
        );
    }

    @Then("the collected form output should contain agree set to true")
    public void theCollectedFormOutputShouldContainAgreeSetToTrue() {
        assertTrue(page.getFormOutputJson().contains("\"agree\": true"));
    }

    @When("I select the following fruits:")
    public void iSelectTheFollowingFruits(List<String> fruits) {
        page.selectFruitsByVisibleText(fruits);
    }

    @Then("the collected form output should list {string} and {string} as selected fruits")
    public void theCollectedFormOutputShouldListAsSelectedFruits(String first, String second) {
        String output = page.getFormOutputJson();
        assertTrue(output.contains(first));
        assertTrue(output.contains(second));
    }

    @When("I choose {string} from the custom plan dropdown")
    public void iChooseFromTheCustomPlanDropdown(String option) {
        page.chooseCustomDropdownOption(option);
    }

    @Then("the custom dropdown should display {string}")
    public void theCustomDropdownShouldDisplay(String expected) {
        assertTrue(page.getCustomDropdownSelection().contains(expected));
    }

    // ---------------------------------------------------------------------
    // Native JS dialogs
    // ---------------------------------------------------------------------
    @When("I click the alert trigger button")
    public void iClickTheAlertTriggerButton() {
        page.clickAlertButton();
    }

    @Then("the alert should be accepted without error")
    public void theAlertShouldBeAcceptedWithoutError() {
        page.acceptAlert(); // throws NoAlertPresentException if this fails
    }

    @When("I click the confirm trigger button")
    public void iClickTheConfirmTriggerButton() {
        page.clickConfirmButton();
    }

    @And("I accept the confirm dialog")
    public void iAcceptTheConfirmDialog() {
        page.acceptConfirm();
    }

    @When("I click the prompt trigger button")
    public void iClickThePromptTriggerButton() {
        page.clickPromptButton();
    }

    @And("I answer the prompt with {string}")
    public void iAnswerThePromptWith(String text) {
        page.answerPrompt(text);
    }

    @Then("the dialog result text should contain {string}")
    public void theDialogResultTextShouldContain(String expected) {
        assertTrue(page.getDialogResultText().contains(expected));
    }

    // ---------------------------------------------------------------------
    // Iframes
    // ---------------------------------------------------------------------
    @When("I switch into the standalone iframe and click its button")
    public void iSwitchIntoTheStandaloneIframeAndClickItsButton() {
        page.switchIntoSingleFrame();
        page.clickInsideFrameButton();
    }

    @Then("the text inside that iframe should read {string}")
    public void theTextInsideThatIframeShouldRead(String expected) {
        assertEquals(expected, page.getInsideFrameResultText());
        page.switchToDefaultContent();
    }

    @When("I switch into the nested iframe")
    public void iSwitchIntoTheNestedIframe() {
        page.switchIntoNestedFrame();
    }

    @Then("the button inside the nested iframe should be visible")
    public void theButtonInsideTheNestedIframeShouldBeVisible() {
        assertTrue(page.isNestedFrameButtonVisible());
        page.switchToDefaultContent();
    }

    // ---------------------------------------------------------------------
    // Table
    // ---------------------------------------------------------------------
    @When("I delete table row {string}")
    public void iDeleteTableRow(String rowId) {
        page.deleteTableRow(rowId);
    }

    @Then("table row {string} should no longer be present")
    public void tableRowShouldNoLongerBePresent(String rowId) {
        assertFalse(page.isRowPresent(rowId));
    }

    // ---------------------------------------------------------------------
    // Dynamic content / waits
    // ---------------------------------------------------------------------
    @When("I click the button that loads a delayed element")
    public void iClickTheButtonThatLoadsADelayedElement() {
        page.clickLoadDelayed();
    }

    @Then("the delayed element should eventually become visible")
    public void theDelayedElementShouldEventuallyBecomeVisible() {
        assertTrue(page.waitForDelayedElementToAppear());
    }

    @When("I click the button that hides an element")
    public void iClickTheButtonThatHidesAnElement() {
        page.clickVanishButton();
    }

    @Then("the vanishing element should eventually disappear")
    public void theVanishingElementShouldEventuallyDisappear() {
        assertTrue(page.waitForVanishingElementToDisappear());
    }

    @When("I click the increment button {int} times")
    public void iClickTheIncrementButtonTimes(int times) {
        page.clickIncrementButton(times);
    }

    @Then("the counter value should be {string}")
    public void theCounterValueShouldBe(String expected) {
        assertEquals(expected, page.getCounterValue());
    }

    // ---------------------------------------------------------------------
    // Modal
    // ---------------------------------------------------------------------
    @When("I open the modal")
    public void iOpenTheModal() {
        page.openModal();
    }

    @Then("the modal should be open")
    public void theModalShouldBeOpen() {
        assertTrue(page.isModalOpen());
    }

    @When("I confirm the modal")
    public void iConfirmTheModal() {
        page.confirmModal();
    }

    @Then("the modal should be closed")
    public void theModalShouldBeClosed() {
        assertFalse(page.isModalOpen());
    }

    // ---------------------------------------------------------------------
    // Tabs
    // ---------------------------------------------------------------------
    @When("I select tab {string}")
    public void iSelectTab(String tabNumber) {
        page.selectTab(tabNumber);
    }

    @Then("tab panel {string} should be active")
    public void tabPanelShouldBeActive(String tabNumber) {
        assertTrue(page.isTabPanelActive(tabNumber));
    }

    // ---------------------------------------------------------------------
    // Drag & drop
    // ---------------------------------------------------------------------
    @When("I drag the draggable element into the dropzone")
    public void iDragTheDraggableElementIntoTheDropzone() {
        page.dragSourceToDropzone();
    }

    @Then("the dropzone should show {string}")
    public void theDropzoneShouldShow(String expected) {
        assertTrue(page.getDropzoneText().contains(expected));
    }

    // ---------------------------------------------------------------------
    // Slider
    // ---------------------------------------------------------------------
    @When("I increase the slider by {int} steps")
    public void iIncreaseTheSliderBySteps(int steps) {
        page.increaseSliderBySteps(steps);
    }

    @Then("the slider's displayed value should be {string}")
    public void theSlidersDisplayedValueShouldBe(String expected) {
        assertEquals(expected, page.getSliderDisplayedValue());
    }

    // ---------------------------------------------------------------------
    // Hidden element
    // ---------------------------------------------------------------------
    @When("I reveal the hidden element")
    public void iRevealTheHiddenElement() {
        page.revealHiddenElement();
    }

    @Then("the hidden element should become visible")
    public void theHiddenElementShouldBecomeVisible() {
        assertTrue(page.isHiddenElementVisible());
    }

    // ---------------------------------------------------------------------
    // Autocomplete
    // ---------------------------------------------------------------------
    @When("I type {string} into the autocomplete input")
    public void iTypeIntoTheAutocompleteInput(String text) {
        page.typeIntoAutocomplete(text);
    }

    @And("I select the autocomplete suggestion {string}")
    public void iSelectTheAutocompleteSuggestion(String suggestion) {
        page.selectAutocompleteSuggestion(suggestion);
    }

    @Then("the autocomplete input should contain {string}")
    public void theAutocompleteInputShouldContain(String expected) {
        assertTrue(page.getAutocompleteInputValue().contains(expected));
    }

    // ---------------------------------------------------------------------
    // Shadow DOM
    // ---------------------------------------------------------------------
    @When("I click the button inside the shadow DOM widget")
    public void iClickTheButtonInsideTheShadowDomWidget() {
        page.clickShadowDomButton();
    }

    @Then("the shadow DOM result text should contain {string}")
    public void theShadowDomResultTextShouldContain(String expected) {
        assertTrue(page.getShadowDomResultText().contains(expected));
    }

    // ---------------------------------------------------------------------
    // Links / window handles
    // ---------------------------------------------------------------------
    @When("I click the link that opens in a new tab")
    public void iClickTheLinkThatOpensInANewTab() {
        page.clickNewTabLink();
    }

    @And("I switch to the newly opened tab")
    public void iSwitchToTheNewlyOpenedTab() {
        page.switchToNewlyOpenedTab();
    }

    @Then("the current page URL should contain {string}")
    public void theCurrentPageUrlShouldContain(String expected) {
        assertTrue(page.getCurrentUrl().contains(expected));
    }
}
