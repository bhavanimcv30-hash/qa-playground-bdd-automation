# QA Playground — BDD Automation (Cucumber + Selenium + Java)

Automated test suite for `qa-playground.html`, written as a BDD (Behavior
Driven Development) framework using **Cucumber**, **Selenium WebDriver**,
and **JUnit 4**.

A copy of the page is bundled at `src/test/resources/site/qa-playground.html`,
so the suite runs immediately with no extra setup — point it at a different
copy of the page later if you want (see "Pointing at a different page" below).

## Project layout

```
qa-playground-bdd-automation/
├── pom.xml
└── src/test/
    ├── java/
    │   ├── runner/            TestRunner.java        — Cucumber + JUnit entry point
    │   ├── hooks/              Hooks.java              — browser setup/teardown
    │   ├── pages/              QAPlaygroundPage.java   — all locators + actions (Page Object)
    │   └── stepdefinitions/    QAPlaygroundSteps.java  — Gherkin step implementations
    └── resources/
        ├── features/
        │   └── qa_playground.feature   — Gherkin scenarios, one per UI pattern
        └── site/
            └── qa-playground.html      — bundled copy of the page under test
```

## Prerequisites

- JDK 17 or later (`java -version`)
- Maven 3.8+ (`mvn -version`)
- Google Chrome installed locally (WebDriverManager downloads the matching
  chromedriver automatically — no manual driver setup needed)

## Running the suite

```bash
mvn test
```

Run headless (e.g. in CI):

```bash
mvn test -Dheadless=true
```

Run only a subset of scenarios by tag:

```bash
mvn test -Dcucumber.filter.tags="@forms or @dialogs"
```

Available tags: `@forms`, `@dialogs`, `@frames`, `@table`, `@dynamic`,
`@modal`, `@tabs`, `@dragdrop`, `@misc`, `@autocomplete`, `@shadow`, `@links`.

## Pointing at a different copy of the page

By default the suite opens the bundled `src/test/resources/site/qa-playground.html`
via a `file://` URL. To point it at a hosted copy instead (e.g. if you've
deployed the page somewhere), pass `-Dpage.url`:

```bash
mvn test -Dpage.url="https://your-host.example.com/qa-playground.html"
```

## Reports

After a run, open:

```
target/cucumber-reports/cucumber.html
```

for a readable HTML report, or check `target/cucumber-reports/cucumber.json`
for machine-readable output (CI dashboards, Allure, etc.).

## What each scenario covers

| Tag             | What it exercises                                              |
|-----------------|------------------------------------------------------------------|
| `@forms`        | Text inputs, single/multi-select dropdowns, custom dropdown, checkboxes, radios, date field, form JSON output |
| `@dialogs`      | Native `alert()`, `confirm()`, `prompt()`                       |
| `@frames`       | Standalone iframe, doubly-nested iframe (`switchTo().frame()`)  |
| `@table`        | Deleting a row and asserting it's gone                          |
| `@dynamic`      | Explicit waits for a delayed element, a disappearing element, a live counter |
| `@modal`        | Opening/confirming a non-native modal overlay                   |
| `@tabs`         | Tab switching and active-panel assertions                       |
| `@dragdrop`     | HTML5 drag-and-drop via `Actions`                                |
| `@misc`         | Keyboard-driven range slider, revealing a hidden element         |
| `@autocomplete` | Type-ahead suggestions                                          |
| `@shadow`       | Clicking inside a closed/open Shadow DOM widget                  |
| `@links`        | `target="_blank"` link + window-handle switching                |

## Notes on technique

- **Dates** are set via JS (`element.value = ...` + a dispatched `change`
  event) rather than `sendKeys`, since native typed-date formatting differs
  across OS/browser locale settings.
- **The range slider** is moved with `Keys.ARROW_RIGHT` rather than a
  coordinate-based drag, since arrow-key stepping is reliable across
  screen sizes and zoom levels.
- **Shadow DOM** access uses Selenium 4's built-in `WebElement.getShadowRoot()`
  rather than a JS-executor workaround.
- Each scenario gets a **fresh browser session** (`@Before`/`@After` in
  `Hooks.java`), so scenarios never leak state into one another.
