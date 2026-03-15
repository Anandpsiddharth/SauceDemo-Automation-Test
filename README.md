# SauceDemo Automation Test

This project automates the product purchase flow on the SauceDemo website using Selenium WebDriver and TestNG.

Website:
https://www.saucedemo.com/

Login Credentials:
Username: standard_user
Password: secret_sauce

Technologies Used:
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

Test Scenario:
1. Login to the website
2. Add products to cart
3. Open cart
4. Checkout
5. Complete order
6. Verify order confirmation message

How to Run the Test:

1. Clone the repository
2. Open the project in Eclipse or IntelliJ
3. Update Maven dependencies
4. Run PurchaseTest.java as TestNG Test

Expected Result:

Order should be completed successfully and the confirmation message should be:

Thank you for your order!