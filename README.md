# E-Commerce Test Automation

An automated UI test suite for a live online store, written in Java with Selenium WebDriver and JUnit 5 and built with Maven. The suite walks the customer journey of the site: login, the product catalogue, the product page, the cart, checkout and payment.

**Application under test:** [Automation Exercise](https://www.automationexercise.com)  
**Suite size:** 24 automated tests in 6 test classes

## Site under test

Automation Exercise is a public demo store made for practising test automation. It has real accounts, sessions, a cart and a card payment form, but nothing is charged, so it is safe to drive from a test suite.

| Page | URL | Covered by |
| --- | --- | --- |
| Login | `/login` | `LoginTest` |
| Products | `/products` | `ProductsTest` |
| Product details | `/product_details/{id}` | `ProductsTest`, `ProductDetailsTest` |
| Cart | `/view_cart` | `CartTest`, `CheckoutTest`, `PaymentTest` |
| Checkout | `/checkout` | `CheckoutTest` |
| Payment | `/payment` | `PaymentTest` |

The site answers on both `automationexercise.com` and `www.automationexercise.com`, and a session created on one host is not valid on the other. Every URL in the suite is built from the single `BASE_URL` constant in `BaseTest`, which uses the `www` host.

## Tech stack

| Layer | Tool | Notes |
| --- | --- | --- |
| Language | Java 17 | maven.compiler.release 17 |
| Browser automation | Selenium WebDriver 4.54.0 | selenium-java, Chrome, driver resolved by Selenium Manager |
| Test framework | JUnit 5 (Jupiter) 5.14.5 | @Test, @BeforeEach, @AfterEach, assertions |
| Build and run | Apache Maven + Surefire 3.2.5 | mvn test |
| Version control | Git and GitHub | feature branches merged into main |

Selenium 4 resolves the matching ChromeDriver itself, so no driver binary is committed. The repository also carries Eclipse project metadata (`.project`, `.classpath`), so the project imports into Eclipse as it is.

## Project structure

```
ecommerce-test-automation/
├── pom.xml
└── src/test/java/com/ecommerce/
    ├── tests/
    │   ├── LoginTest.java             authentication and logout
    │   ├── ProductsTest.java          catalogue, search and product page
    │   ├── CheckoutTest.java          checkout page and Place Order
    │   ├── PaymentTest.java           card form and order confirmation
    │   ├── CartTest.java              cart contents and removal
    │   └── ProductDetailsTest.java    product page, add to cart, modal
    └── utils/
        └── BaseTest.java              driver lifecycle, BASE_URL, login()
```

`BaseTest` opens a new Chrome window before each test, maximises it, sets a 10 second implicit wait, navigates to the site, and quits the browser after the test. Every test class extends it.

## How to run

### Requirements

- JDK 17 or newer (the build targets Java 17)
- Maven 3.6 or newer
- Google Chrome installed

### Credentials

The login and checkout tests do not contain an account. They read two environment variables:

| Variable | Used for |
| --- | --- |
| `TEST_EMAIL` | the registered email the tests log in with |
| `TEST_PASSWORD` | the password for that account |

Set them in the run configuration of the IDE (Run > Run Configurations > Environment), or in the shell before running Maven. A missing variable makes the login step fail, which is the first thing that happens in those tests.

| Test class | Needs `TEST_EMAIL` / `TEST_PASSWORD` |
| --- | --- |
| `LoginTest` | yes, except `loginWithInvalidCredentials` and `loginWithEmptyFields` |
| `CheckoutTest` | yes, all four tests log in first |
| `PaymentTest` | no, it logs in with its own test account |
| `ProductsTest` | no |

### Commands

```bash
# the whole suite
mvn test

# a single class
mvn test -Dtest=LoginTest
```

From the IDE, right-click a test class and choose Run, or run the class from its run configuration with the two environment variables defined.

## Test coverage

### LoginTest (6 tests)

Authentication: the happy path, the logout cycle and the three ways a login can fail.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `loginWithValidCredentials` | Log in with a registered email and its correct password | Positive | The user is logged in and the header shows the Logout link |
| `loginWithInvalidCredentials` | Log in with an unregistered email and a wrong password | Negative | The error message “Your email or password is incorrect!” is shown |
| `logoutAfterLogin` | Log in, then click Logout | Positive | The session ends and the browser returns to the login page |
| `loginWithWrongEmail` | Registered password used with an email that is not registered | Negative | The error message “Your email or password is incorrect!” is shown |
| `loginWithWrongPassword` | Registered email with a wrong password | Negative | The error message “Your email or password is incorrect!” is shown |
| `loginWithEmptyFields` | Submit the login form with both fields empty | Negative | The user stays on the login page and no session is created |

### ProductsTest (4 tests)

The catalogue: listing, search with a valid and an invalid term, and opening a product.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `testProductsPageOpens` | Open the products page | Positive | The page title reads “All Products” and product cards are listed |
| `testSearchExistingProduct` | Search for “Blue Top”, a product that exists | Positive | The title reads “Searched Products” and the first result is Blue Top |
| `testSearchNonExistingProduct` | Search for “xyzabc123”, a term with no matches | Negative | “Searched Products” is shown with zero product cards |
| `testViewFirstProductDetails` | Click the first product card | Positive | The URL is /product_details/1 and the product name is not empty |

### CheckoutTest (4 tests)

The checkout page: address block, order summary and the hand-off to payment.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `checkoutPageOpens` | Add a product, then open the checkout page | Positive | The URL contains /checkout |
| `deliveryAddressIsShown` | Open checkout with one item in the cart | Positive | The delivery address block (#address_delivery) is displayed |
| `orderSummaryIsShown` | Open checkout with one item in the cart | Positive | The order summary table (#cart_info) is displayed |
| `placeOrderGoesToPayment` | Click Place Order on the checkout page | Positive | The browser moves to the payment page |

### PaymentTest (3 tests)

Payment form: a complete order, plus the two required-field failures.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `testPaymentWithValidData` | Pay with a valid test card: name, number, CVC and expiry | Positive | The order confirmation “Order Placed” is displayed |
| `testPaymentWithEmptyFields` | Submit the payment form with every field empty | Negative | The user stays on the payment page and no order is placed |
| `testPaymentWithoutCvc` | Pay with card number and expiry but no CVC | Negative | The user stays on the payment page and no order is placed |

### CartTest (3 tests)

The cart page: the product that was added, the hand-off to checkout and removing an item.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `cartShowsTheAddedProduct` | Add a product, then open the cart | Positive | The cart table shows exactly one row |
| `proceedToCheckoutGoesToCheckoutPage` | Add a product, open the cart and click Proceed To Checkout | Positive | The browser lands on the checkout page |
| `removingProductEmptiesTheCart` | Add a product, open the cart and click the delete link | Positive | The row is removed and the cart table has zero rows |

### ProductDetailsTest (4 tests)

The product page: the page itself, price and quantity, adding to the cart and the confirmation modal.

| Test method | Scenario | Type | Expected result |
| --- | --- | --- | --- |
| `productDetailsPageOpens` | Open /product_details/1 | Positive | The page opens and the product name is “Blue Top” |
| `productShowsPriceAndQuantity` | Open the product page | Positive | The price is shown in Rs. and the quantity field defaults to 1 |
| `addToCartShowsConfirmation` | Click Add to cart on the product page | Positive | The confirmation modal appears with “Added!” |
| `viewCartFromModalOpensCartPage` | Click View Cart inside the confirmation modal | Positive | The browser opens /view_cart |

Every class in the repository holds tests. Together the six classes cover the journey in order: login, the catalogue, the product page, the cart, checkout and payment.

### Summary

| Test class | Tests | Positive | Negative |
| --- | --- | --- | --- |
| `LoginTest` | 6 | 2 | 4 |
| `ProductsTest` | 4 | 3 | 1 |
| `CheckoutTest` | 4 | 4 | 0 |
| `PaymentTest` | 3 | 1 | 2 |
| `CartTest` | 3 | 3 | 0 |
| `ProductDetailsTest` | 4 | 4 | 0 |
| **Total** | **24** | **17** | **7** |

## Test design notes

These are the decisions that keep the suite stable on a live site:

- **Explicit waits over sleeps.** Anything asynchronous (login, add to cart, the confirmation modal) is waited for by condition with `WebDriverWait`, not with `Thread.sleep`.
- **JavaScript clicks for covered elements.** The sticky header and the add-to-cart modal cover parts of the page, so clicks on covered buttons are dispatched through `JavascriptExecutor`.
- **Wait for the cart, then navigate.** Adding a product is an AJAX call. The tests wait for the confirmation modal and click View Cart inside it, so navigation only happens once the item is really in the cart.
- **A fresh browser per test.** No test inherits cookies or cart contents from the one before it.
- **Credentials outside the code.** `TEST_EMAIL` and `TEST_PASSWORD` come from the environment, so the repository holds no account.

## Team

| Member | Area |
| --- | --- |
| Saad Fakry Saad | Login and Checkout |
| Ryad Mohamed | Products and Payment |
| Eyad Mohamed | Cart and Product details |

Course project for **Software Testing**, Faculty of Artificial Intelligence and Data Management, Badr University in Asyut.






























