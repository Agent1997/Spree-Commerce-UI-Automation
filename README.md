# 🧪 Spree Commerce UI Automation

**Playwright · Java · TestNG · Maven**

---

## 📌 Overview

This project is a **UI automation framework and test suite** built using **Playwright (Java)** to validate an end-to-end checkout flow on the **Spree Commerce demo store**:

👉 [https://demo.spreecommerce.org/](https://demo.spreecommerce.org/)

The primary objective of this project is **not just test automation**, but to demonstrate how I design automation frameworks that are:

* scalable
* reusable
* readable
* easy to understand and extend
* approachable for **non-programmer QA engineers**

This implementation was created as part of a **Quality Engineering case study**.

---

## ✅ Pre-requisites

* **Java** (JDK 17 recommended, but any compatible JDK based on your Maven setup should work)
* **Maven** 3.8+
* Internet access to reach the demo site: [https://demo.spreecommerce.org/](https://demo.spreecommerce.org/)
* (Optional) IDE: IntelliJ / VS Code

> Playwright browser binaries are handled automatically via Maven dependencies (no separate Playwright CLI install required for this demo setup).

---

## ⚠️ Disclaimer

This project is **not intended to be a full production-grade automation framework**.

It was intentionally kept **lean and focused** to demonstrate:

* how UI automation can be designed in a **scalable and reusable** way
* how core concepts (actions, assertions, locators, orchestration) can be **cleanly abstracted**
* how an automation framework can be **easy to understand and use**, even for **non-programmer QA engineers** who are expected to maintain and benefit from it

Many production-level concerns were **intentionally omitted** because this is a **demo project**, including (but not limited to):

* advanced logging strategies
* rich test reporting
* CI/CD integrations
* environment orchestration
* external test data services
* third-party integrations (Slack, Jira, dashboards, etc.)

Because this is **not a production-grade framework**, a certain level of **test flakiness is expected**, although it should not be frequent.
Basic stability handling (timeouts, waits, retries, and browser context reset on retry) has been implemented, but more advanced flakiness mitigation strategies were intentionally left out.

Additionally, the application under test is a **public demo environment**, which may occasionally experience **performance degradation, instability, or slow responses**.
These factors can contribute to intermittent test failures and are outside the control of the automation framework.

In a real-world setup, **configuration files are typically not committed** to source control and are managed via environment-specific mechanisms or secret stores.
For the purpose of this demo and to keep the project **self-contained and easy to review**, the configuration files were intentionally committed.

The emphasis of this project is on **architecture and design thinking**, not feature completeness.

### AI-Assisted Development

AI tools were used selectively for **code generation, refactoring, and documentation polishing**.

All generated code and documentation were **reviewed, validated, and approved by me**, and all design decisions reflected in this project were made intentionally and with full understanding of the implementation.

---

## 🎯 Scope & Test Coverage

The automated test covers the following **end-to-end UI flow**:

1. Navigate to the Spree Commerce demo store
2. Register a new user
3. Log in with the newly created credentials
4. Browse products and open a product details page
5. Add a product to the cart
6. Proceed through checkout:

   * enter shipping address
   * select shipping method
   * select payment method
7. Place the order
8. Verify successful order placement on the confirmation page

### Assertion Strategy

Due to **time constraints**, assertions are **primarily performed after the order is placed**.

The final assertions validate:

* successful order confirmation
* presence of confirmation messages
* checkout and order summary content

Although assertions are not applied at every intermediate step, the framework is fully capable of supporting **granular assertions anywhere in the flow** via the `Assertions` abstraction.

---

## ✨ Readable Test Example

One of the key goals of this project is to make automation **readable** and **maintainable**, even for QA engineers who are not full-time programmers.
Below is an example of the end-to-end test showing how the product facade (`SpreeWeb`) and page objects keep the flow expressive:

```java
package com.agent199.qa.automation.spree.web;

import com.agent199.qa.automation.platform.core.utils.RandomEmailGenerator;
import com.agent199.qa.automation.platform.core.utils.RandomPasswordGenerator;
import com.agent199.qa.automation.spree.web.dto.AddressDetails;
import com.agent199.qa.automation.spree.web.dto.CardDetails;
import com.agent199.qa.automation.spree.web.dto.CustomerDetails;
import com.agent199.qa.automation.spree.web.dto.ProductDetails;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Slf4j
public class SpreeWebTest {

    @Test
    void verifyPlacingAnOrder() {
        String testEmail = RandomEmailGenerator.generate();
        String password = RandomPasswordGenerator.generate(8);
        String productName = "Ripped T-Shirt";

        CustomerDetails customerDetails = new CustomerDetails();
        customerDetails.setFirstName("Juan");
        customerDetails.setLastName("Dela Cruz");
        customerDetails.setPhoneNumber("09123456789");
        customerDetails.setEmail(testEmail);

        AddressDetails addressDetails = new AddressDetails();
        addressDetails.setCountry("Philippines");
        addressDetails.setStreetAndHouseNumber("25 Boni Street");
        addressDetails.setCity("Mandaluyong City");
        addressDetails.setPostalCode("1603");

        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardNumber("4242 4242 4242 4242");
        cardDetails.setExpiryDate("1230");
        cardDetails.setCvv("456");

        SpreeWeb.navigateTo().landingPage();
        SpreeWeb
                .menuBar()
                .openLoginDialog()
                .openSignUpForm()
                .signUpUsing(testEmail, password);

        SpreeWeb.menuBar().openMyAccountPage().logout();

        SpreeWeb.menuBar().openLoginDialog()
                .loginUsing(testEmail, password);

        SpreeWeb.menuBar().openProducts().selectProduct(productName).selectSize("M");

        ProductDetails productDetailsINProductDetailsScreen = SpreeWeb.productDetailsPage().getProductDetails();
        log.debug("productDetailsINProductDetailsScreen: {}", productDetailsINProductDetailsScreen);

        SpreeWeb.productDetailsPage()
                .addToCart()
                .checkout()
                .filloutShippingAddressDetails(addressDetails, customerDetails)
                .saveShippingAddressDetailsAndContinue()
                .saveDeliveryDetailsAndContinue()
                .selectCardPayment()
                .filloutCardDetails(cardDetails)
                .filloutCustomerDetails(customerDetails)
                .payNow();

        String confirmationScreenTexts = SpreeWeb.orderConfirmationPage()
                .getTextsInOrderConfirmationPage();
        log.debug("confirmationScreenTexts: {}", confirmationScreenTexts);
        String orderNumber = SpreeWeb.orderConfirmationPage().getOrderNumber();
        log.debug("orderNumber: {}", orderNumber);
        String checkoutSummaryTexts = SpreeWeb.checkoutSummary().getCheckoutSummaryTexts();
        log.debug("checkoutSummaryTexts: {}", checkoutSummaryTexts);

        //Verify order confirmation
        SpreeWeb.assertions().isTrue(!orderNumber.isEmpty(), "Order number is empty.");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(String.format("Thanks %s for your order!", customerDetails.getFirstName())), "Thank you text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("Your order is confirmed!"), "Order confirmation text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("When your order is ready, you will receive an email confirmation."), "Email confirmation text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("Status Paid"), "Status text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(customerDetails.getEmail()), "Email is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(
                "Shipping Address\n\n" + customerDetails.getFirstName() + " " + customerDetails.getLastName() + "\n" +
                        addressDetails.getStreetAndHouseNumber() + "\n" +
                        addressDetails.getCity() + ", " + addressDetails.getPostalCode() + "\n" +
                        addressDetails.getCountry() + "\n\n" + customerDetails.getPhoneNumber()
        ), "Shipping address is not correct in the order confirmation");

        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(
                "Billing Address\n\n" + customerDetails.getFirstName() + " " + customerDetails.getLastName() + "\n" +
                        addressDetails.getStreetAndHouseNumber() + "\n" +
                        addressDetails.getCity() + ", " + addressDetails.getPostalCode() + "\n" +
                        addressDetails.getCountry() + "\n\n" + customerDetails.getPhoneNumber()
        ), "Billing address is not correct in the order confirmation");

        //Verify checkout summary
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains(String.format("Subtotal:\n%s", productDetailsINProductDetailsScreen.getSalePrice())),
                "Subtotal is not displayed correctly in the checkout summary");
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains("Shipping:\nFree"),
                "Shipping method is not displayed correctly in the checkout summary");
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains(String.format("Total\nUSD %s", productDetailsINProductDetailsScreen.getSalePrice())),
                "Total is not displayed correctly in the checkout summary");
    }
}
```

---

## 🏗️ Project Structure

The project is organized as a **simple automation platform** with clear separation between:

* core framework
* product-specific automation
* test execution

```text
automation-platform
├── automation-core
│   └── src/main/java
│       └── com.agent199.qa.automation.platform.core
│           ├── config            # Config loading (JSON + CLI/env overrides)
│           ├── enums             # Browser, engine, execution mode
│           ├── testng            # TestNG listeners
│           ├── ui
│           │   ├── Actions       # Generic UI actions interface
│           │   ├── Assertions    # Generic assertions interface
│           │   ├── Locator       # Tool-agnostic locator abstraction
│           │   ├── UIAutomation
│           │   ├── UIAutomationManager
│           │   └── playwright    # Playwright implementation
│           └── utils             # Utilities (email/password generators, helpers)
│
├── spree-web-tests
│   └── src
│       ├── main/java
│       │   └── com.agent199.qa.automation.spree.web
│       │       ├── base
│       │       ├── dto
│       │       ├── navigation
│       │       └── ui/components
│       └── test/java
│           └── SpreeWebTest.java
│
├── src/test/resources
│   └── testng
│       └── testSuite.xml
│
├── pom.xml
└── README.md
```

---

## 🧠 Key Design Decisions

### 🔹 Tool Abstraction

Playwright APIs are **never referenced directly** in tests or page objects.

Instead:

* tests interact with `UIAutomation`
* page objects use `Actions` and `Assertions`
* Playwright logic is isolated in `ui.playwright`

This allows:

* future support for Selenium or Appium
* clean separation of concerns
* easier maintenance

---

### 🔹 Locator Strategy

A custom `Locator` abstraction is used to avoid direct dependency on Playwright locators.

Benefits:

* tool-agnostic design
* readable test code
* centralized locator resolution

Example:

```java
Locator checkoutSummary = Locator.css("#checkout-summary");
```

---

### 🔹 Page Objects & Components

The UI layer is composed of **page objects and UI components**, such as:

* `LandingPage`
* `ProductsPage`
* `ProductDetailsPage`
* `CheckoutSummary`
* `OrderConfirmationPage`
* dialogs (login, signup)

This keeps test code:

* expressive
* readable
* focused on user intent

---

### 🔹 Iframe Support

Iframe interactions (payment step) are handled via scoped automation contexts:

```java
ui.frame(paymentFrame)
  .actions()
  .type(cardNumber, "4242 4242 4242 4242");
```

Iframe handling is encapsulated within the framework and does not leak into tests.

---

### 🔹 Retry & Test Isolation

When a test fails and retries:

* the browser context is fully reset
* cookies, storage, and session data are cleared
* the retry starts from a clean state

This prevents false positives caused by leftover session data.

---

## ⚙️ Configuration

Configuration is handled internally via a JSON config file with optional CLI overrides.

The framework automatically searches for:

```text
.testAutoConfigs/config.json
```

Example:

```json
{
  "browser": "CHROME",
  "executionMode": "HEADLESS",
  "defaultTimeout": 30000,
  "navigationTimeout": 30000
}
```

---

## ▶️ Running the Tests

### Default execution

```bash
mvn clean test
```

### Specify TestNG suite

```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng/testSuite.xml
```

### Headed mode

```bash
mvn clean test -DexecutionMode=HEADED
```

---

## 🧩 Why This Design?

This project intentionally prioritizes:

* clarity over over-engineering
* abstraction over tool coupling
* stability over brittle DOM assertions

It demonstrates how a small test suite can still be built using enterprise-quality design principles.

---

## 👤 Author

**Rommel Malqued**
**-**
**Senior Software Quality Engineer**