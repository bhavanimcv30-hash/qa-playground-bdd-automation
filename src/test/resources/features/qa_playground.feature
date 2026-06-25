Feature: QA Playground element coverage
  As a test engineer
  I want to automate every common UI pattern on the QA Playground page
  So that my Selenium + Cucumber framework is proven against forms, dialogs,
  frames, dynamic content, and other tricky automation cases

  Background:
    Given the QA Playground page is open

  # ---------- Text inputs, dropdowns, checkboxes, radios, dates ----------

  @forms
  Scenario: Fill the registration form and verify the collected values
    When I enter "alex.morgan" as the username
    And I enter "S3cret!2026" as the password
    And I enter "alex.morgan@example.com" as the email
    And I select "India" from the country dropdown
    And I check the "agree to terms" checkbox
    And I select "male" as the gender
    And I set the date of birth to "1995-06-15"
    And I submit the form
    Then the collected form output should contain "alex.morgan"
    And the collected form output should contain "alex.morgan@example.com"
    And the collected form output should contain agree set to true

  @forms
  Scenario: Select multiple fruits from the multi-select dropdown
    When I select the following fruits:
      | Apple |
      | Mango |
    And I submit the form
    Then the collected form output should list "apple" and "mango" as selected fruits

  @forms
  Scenario: Choose a plan from the custom (non-native) dropdown
    When I choose "Pro" from the custom plan dropdown
    Then the custom dropdown should display "Pro"

  # ---------- Native JS dialogs ----------

  @dialogs
  Scenario: Accept the native alert dialog
    When I click the alert trigger button
    Then the alert should be accepted without error

  @dialogs
  Scenario: Accept the native confirm dialog
    When I click the confirm trigger button
    And I accept the confirm dialog
    Then the dialog result text should contain "true"

  @dialogs
  Scenario: Provide input to the native prompt dialog
    When I click the prompt trigger button
    And I answer the prompt with "automation rocks"
    Then the dialog result text should contain "automation rocks"

  # ---------- Iframes ----------

  @frames
  Scenario: Click a button inside a standalone iframe
    When I switch into the standalone iframe and click its button
    Then the text inside that iframe should read "clicked inside frame"

  @frames
  Scenario: Reach a button inside a nested iframe
    When I switch into the nested iframe
    Then the button inside the nested iframe should be visible

  # ---------- Table ----------

  @table
  Scenario: Delete a row from the data table
    When I delete table row "row-2"
    Then table row "row-2" should no longer be present

  # ---------- Dynamic content / explicit waits ----------

  @dynamic
  Scenario: Wait for a delayed element instead of using a hard sleep
    When I click the button that loads a delayed element
    Then the delayed element should eventually become visible

  @dynamic
  Scenario: Click a button that hides an element
    When I click the button that hides an element
    Then the vanishing element should eventually disappear

  @dynamic
  Scenario: Increment the live counter
    When I click the increment button 5 times
    Then the counter value should be "5"

  # ---------- Modal ----------

  @modal
  Scenario: Open and confirm the modal dialog
    When I open the modal
    Then the modal should be open
    When I confirm the modal
    Then the modal should be closed

  # ---------- Tabs ----------

  @tabs
  Scenario: Switch between tabs
    When I select tab "2"
    Then tab panel "2" should be active

  # ---------- Drag and drop ----------

  @dragdrop
  Scenario: Drag the draggable element into the dropzone
    When I drag the draggable element into the dropzone
    Then the dropzone should show "Dropped"

  # ---------- Slider, tooltip, hidden element ----------

  @misc
  Scenario: Move the range slider using the keyboard
    When I increase the slider by 20 steps
    Then the slider's displayed value should be "50"

  @misc
  Scenario: Reveal a hidden element
    When I reveal the hidden element
    Then the hidden element should become visible

  # ---------- Autocomplete ----------

  @autocomplete
  Scenario: Use the autocomplete suggestions
    When I type "Lo" into the autocomplete input
    And I select the autocomplete suggestion "London"
    Then the autocomplete input should contain "London"

  # ---------- Shadow DOM ----------

  @shadow
  Scenario: Click a button inside the Shadow DOM
    When I click the button inside the shadow DOM widget
    Then the shadow DOM result text should contain "clicked"

  # ---------- Links / new tab handling ----------

  @links
  Scenario: Open a link in a new tab and switch to it
    When I click the link that opens in a new tab
    And I switch to the newly opened tab
    Then the current page URL should contain "example.com"
