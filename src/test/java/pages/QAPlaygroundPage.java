package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Encapsulates every locator on qa-playground.html so step definitions stay
 * free of By/WebElement details. One method per user-facing interaction.
 */
public class QAPlaygroundPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    public QAPlaygroundPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    // ---------------------------------------------------------------------
    // Locators
    // ---------------------------------------------------------------------
    private final By usernameInput = By.id("input-username");
    private final By passwordInput = By.id("input-password");
    private final By emailInput    = By.id("input-email");
    private final By bioTextarea   = By.id("input-textarea");

    private final By countrySelect = By.id("select-country");
    private final By fruitsSelect  = By.id("select-fruits");
    private final By customDropdownToggle = By.id("custom-dropdown-toggle");
    private final By customDropdownMenu   = By.id("custom-dropdown-menu");

    private final By agreeCheckbox = By.id("checkbox-agree");

    private final By dobInput = By.id("date-dob");

    private final By alertButton   = By.id("btn-alert");
    private final By confirmButton = By.id("btn-confirm");
    private final By promptButton  = By.id("btn-prompt");
    private final By dialogResult  = By.id("dialog-result");

    private final By singleFrame       = By.id("frame-single");
    private final By insideFrameButton = By.id("inside-frame-btn");
    private final By insideFrameResult = By.id("inside-frame-result");
    private final By parentFrame       = By.id("frame-parent");
    private final By nestedFrame       = By.id("frame-nested");
    private final By nestedFrameButton = By.id("nested-frame-btn");

    private final By loadDelayedButton = By.id("btn-load-delayed");
    private final By delayedElement    = By.id("delayed-element");
    private final By vanishButton      = By.id("btn-vanish");
    private final By vanishingElement  = By.id("vanishing-element");
    private final By incrementButton   = By.id("btn-increment");
    private final By counterValue      = By.id("counter-value");

    private final By openModalButton    = By.id("btn-open-modal");
    private final By modalConfirmButton = By.id("btn-modal-confirm");
    private final By modalCloseButton   = By.id("btn-modal-close");
    private final By modalOverlay       = By.id("my-modal");

    private final By draggable = By.id("draggable");
    private final By dropzone  = By.id("dropzone");

    private final By rangeSlider = By.id("range-slider");
    private final By rangeValue  = By.id("range-value");

    private final By showHiddenButton = By.id("btn-show-hidden");
    private final By hiddenElement    = By.id("hidden-element");

    private final By autocompleteInput       = By.id("autocomplete-input");
    private final By autocompleteSuggestions = By.id("autocomplete-suggestions");

    private final By shadowHost = By.id("shadow-host");

    private final By newTabLink = By.id("link-new-tab");

    private final By submitButton = By.id("btn-submit");
    private final By formOutput   = By.id("form-output");

    // ---------------------------------------------------------------------
    // Text fields
    // ---------------------------------------------------------------------
    public void enterUsername(String value) { type(usernameInput, value); }
    public void enterPassword(String value)  { type(passwordInput, value); }
    public void enterEmail(String value)     { type(emailInput, value); }
    public void enterBio(String value)       { type(bioTextarea, value); }

    private void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.clear();
        el.sendKeys(value);
    }

    // ---------------------------------------------------------------------
    // Dropdowns
    // ---------------------------------------------------------------------
    public void selectCountryByVisibleText(String country) {
        new Select(driver.findElement(countrySelect)).selectByVisibleText(country);
    }

    public void selectFruitsByVisibleText(List<String> fruits) {
        Select select = new Select(driver.findElement(fruitsSelect));
        fruits.forEach(select::selectByVisibleText);
    }

    public void chooseCustomDropdownOption(String optionText) {
        wait.until(ExpectedConditions.elementToBeClickable(customDropdownToggle)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(customDropdownMenu));
        driver.findElement(By.xpath(
                "//div[@id='custom-dropdown-menu']//div[normalize-space(text())='" + optionText + "']"
        )).click();
    }

    public String getCustomDropdownSelection() {
        return driver.findElement(customDropdownToggle).getText();
    }

    // ---------------------------------------------------------------------
    // Checkboxes & radios
    // ---------------------------------------------------------------------
    public void checkAgreeToTerms() {
        WebElement box = driver.findElement(agreeCheckbox);
        if (!box.isSelected()) box.click();
    }

    public void selectGender(String gender) {
        driver.findElement(By.id("radio-" + gender.toLowerCase())).click();
    }

    // ---------------------------------------------------------------------
    // Date fields
    // ---------------------------------------------------------------------
    public void setDateOfBirth(String isoDate) {
        // Native send_keys formatting for <input type="date"> varies by OS/locale,
        // so set the value directly and fire the change event the page listens for.
        WebElement el = driver.findElement(dobInput);
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));",
                el, isoDate
        );
    }

    // ---------------------------------------------------------------------
    // Native JS dialogs
    // ---------------------------------------------------------------------
    public void clickAlertButton()   { driver.findElement(alertButton).click(); }
    public void clickConfirmButton() { driver.findElement(confirmButton).click(); }
    public void clickPromptButton()  { driver.findElement(promptButton).click(); }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void acceptConfirm() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void answerPrompt(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    public String getDialogResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dialogResult)).getText();
    }

    // ---------------------------------------------------------------------
    // Iframes
    // ---------------------------------------------------------------------
    public void switchIntoSingleFrame() {
        driver.switchTo().frame(driver.findElement(singleFrame));
    }

    public void clickInsideFrameButton() {
        wait.until(ExpectedConditions.elementToBeClickable(insideFrameButton)).click();
    }

    public String getInsideFrameResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(insideFrameResult)).getText();
    }

    public void switchIntoNestedFrame() {
        driver.switchTo().frame(driver.findElement(parentFrame));
        driver.switchTo().frame(driver.findElement(nestedFrame));
    }

    public boolean isNestedFrameButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nestedFrameButton)).isDisplayed();
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // ---------------------------------------------------------------------
    // Table
    // ---------------------------------------------------------------------
    public void deleteTableRow(String rowId) {
        driver.findElement(By.cssSelector("#" + rowId + " .row-delete-btn")).click();
    }

    public boolean isRowPresent(String rowId) {
        return !driver.findElements(By.id(rowId)).isEmpty();
    }

    // ---------------------------------------------------------------------
    // Dynamic content / explicit waits
    // ---------------------------------------------------------------------
    public void clickLoadDelayed() { driver.findElement(loadDelayedButton).click(); }

    public boolean waitForDelayedElementToAppear() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(delayedElement)).isDisplayed();
    }

    public void clickVanishButton() { driver.findElement(vanishButton).click(); }

    public boolean waitForVanishingElementToDisappear() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(vanishingElement));
    }

    public void clickIncrementButton(int times) {
        WebElement button = driver.findElement(incrementButton);
        for (int i = 0; i < times; i++) {
            button.click();
        }
    }

    public String getCounterValue() {
        return driver.findElement(counterValue).getText().trim();
    }

    // ---------------------------------------------------------------------
    // Modal
    // ---------------------------------------------------------------------
    public void openModal() {
        driver.findElement(openModalButton).click();
        wait.until(ExpectedConditions.attributeContains(modalOverlay, "class", "open"));
    }

    public void confirmModal() { driver.findElement(modalConfirmButton).click(); }
    public void closeModal()   { driver.findElement(modalCloseButton).click(); }

    public boolean isModalOpen() {
        String cls = driver.findElement(modalOverlay).getAttribute("class");
        return cls != null && cls.contains("open");
    }

    // ---------------------------------------------------------------------
    // Tabs
    // ---------------------------------------------------------------------
    public void selectTab(String tabNumber) {
        driver.findElement(By.id("tab-btn-" + tabNumber)).click();
    }

    public boolean isTabPanelActive(String tabNumber) {
        String cls = driver.findElement(By.id("tab-panel-" + tabNumber)).getAttribute("class");
        return cls != null && cls.contains("active");
    }

    // ---------------------------------------------------------------------
    // Drag & drop
    // ---------------------------------------------------------------------
    public void dragSourceToDropzone() {
        WebElement source = driver.findElement(draggable);
        WebElement target = driver.findElement(dropzone);
        new Actions(driver)
                .clickAndHold(source)
                .moveToElement(target)
                .pause(Duration.ofMillis(200))
                .release(target)
                .perform();
    }

    public String getDropzoneText() {
        return driver.findElement(dropzone).getText();
    }

    // ---------------------------------------------------------------------
    // Slider
    // ---------------------------------------------------------------------
    public void increaseSliderBySteps(int steps) {
        WebElement slider = driver.findElement(rangeSlider);
        slider.click();
        for (int i = 0; i < steps; i++) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
    }

    public String getSliderDisplayedValue() {
        return driver.findElement(rangeValue).getText();
    }

    // ---------------------------------------------------------------------
    // Hidden element
    // ---------------------------------------------------------------------
    public void revealHiddenElement() { driver.findElement(showHiddenButton).click(); }

    public boolean isHiddenElementVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(hiddenElement)).isDisplayed();
    }

    // ---------------------------------------------------------------------
    // Autocomplete
    // ---------------------------------------------------------------------
    public void typeIntoAutocomplete(String text) {
        WebElement input = driver.findElement(autocompleteInput);
        input.clear();
        input.sendKeys(text);
        wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteSuggestions));
    }

    public void selectAutocompleteSuggestion(String suggestionText) {
        driver.findElement(By.xpath(
                "//div[@id='autocomplete-suggestions']//div[normalize-space(text())='" + suggestionText + "']"
        )).click();
    }

    public String getAutocompleteInputValue() {
        return driver.findElement(autocompleteInput).getAttribute("value");
    }

    // ---------------------------------------------------------------------
    // Shadow DOM
    // ---------------------------------------------------------------------
    public void clickShadowDomButton() {
        SearchContext shadowRoot = driver.findElement(shadowHost).getShadowRoot();
        wait.until(d -> shadowRoot.findElements(By.id("shadow-btn")).size() > 0);
        shadowRoot.findElement(By.id("shadow-btn")).click();
    }

    public String getShadowDomResultText() {
        SearchContext shadowRoot = driver.findElement(shadowHost).getShadowRoot();
        return shadowRoot.findElement(By.id("shadow-result")).getText();
    }

    // ---------------------------------------------------------------------
    // Links / window handles
    // ---------------------------------------------------------------------
    public void clickNewTabLink() { driver.findElement(newTabLink).click(); }

    public void switchToNewlyOpenedTab() {
        String originalWindow = driver.getWindowHandle();
        wait.until(d -> d.getWindowHandles().size() > 1);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public String getCurrentUrl() { return driver.getCurrentUrl(); }

    // ---------------------------------------------------------------------
    // Submit / output
    // ---------------------------------------------------------------------
    public void clickSubmit() { driver.findElement(submitButton).click(); }

    public String getFormOutputJson() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formOutput)).getText();
    }
}
